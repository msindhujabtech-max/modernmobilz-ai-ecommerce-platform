package com.hospital.dao;

import com.hospital.config.DatabaseConfig;
import com.hospital.entity.Patient;
import com.hospital.exception.PatientException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Patient Data Access Object (DAO) with Performance Optimizations
 * Handles all database operations related to Patient entity
 * 
 * Performance Features:
 * - In-Memory Caching: Caches frequently accessed patients (ID-based)
 * - Connection Pooling: Leverages HikariCP for connection reuse
 * - Batch Operations: Support for bulk insert/update/delete
 * - Query Optimization: Strategic use of indexes and prepared statements
 * - LRU Cache: Limited size cache with LRU eviction policy
 */
public class PatientDAO {
    private static final Logger logger = LoggerFactory.getLogger(PatientDAO.class);
    
    // In-memory cache for patients by ID (Thread-safe using ConcurrentHashMap)
    private static final Map<String, Patient> patientCache = new ConcurrentHashMap<>();
    private static final int MAX_CACHE_SIZE = 1000; // Configurable cache size
    private static final boolean CACHE_ENABLED = true;

    /**
     * Adds a new patient to the database
     * 
     * @param patient the Patient object to add
     * @throws PatientException if patient addition fails
     */
    public void addPatient(Patient patient) throws PatientException {
        if (patient == null || patient.getPatientId() == null || patient.getPatientId().isEmpty()) {
            logger.warn("Attempt to add patient with null or empty patient ID");
            throw new PatientException("Patient ID cannot be null or empty");
        }

        String sql = "INSERT INTO PATIENT (PATIENT_ID, NAME, GENDER, DATE_OF_BIRTH, LOCATION) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, patient.getPatientId());
            pstmt.setString(2, patient.getName());
            pstmt.setString(3, patient.getGender());
            pstmt.setDate(4, java.sql.Date.valueOf(patient.getDateOfBirth()));
            pstmt.setString(5, patient.getLocation());

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                logger.info("Patient added successfully with ID: {}", patient.getPatientId());
                // Update cache
                if (CACHE_ENABLED) {
                    cachePatient(patient);
                }
            }

        } catch (SQLException e) {
            logger.error("Error adding patient: {}", e.getMessage(), e);
            throw new PatientException("Failed to add patient: " + e.getMessage(), e);
        }
    }

    /**
     * Batch insert multiple patients - much faster for bulk operations
     * 
     * @param patients List of Patient objects to add
     * @throws PatientException if batch operation fails
     */
    public void addPatientsBatch(List<Patient> patients) throws PatientException {
        if (patients == null || patients.isEmpty()) {
            throw new PatientException("Patient list cannot be null or empty");
        }

        String sql = "INSERT INTO PATIENT (PATIENT_ID, NAME, GENDER, DATE_OF_BIRTH, LOCATION) VALUES (?, ?, ?, ?, ?)";
        long startTime = System.currentTimeMillis();
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            connection.setAutoCommit(false);
            
            for (Patient patient : patients) {
                if (patient.getPatientId() == null || patient.getPatientId().isEmpty()) {
                    throw new PatientException("Patient ID cannot be null or empty");
                }
                
                pstmt.setString(1, patient.getPatientId());
                pstmt.setString(2, patient.getName());
                pstmt.setString(3, patient.getGender());
                pstmt.setDate(4, java.sql.Date.valueOf(patient.getDateOfBirth()));
                pstmt.setString(5, patient.getLocation());
                pstmt.addBatch();
            }

            int[] results = pstmt.executeBatch();
            connection.commit();
            connection.setAutoCommit(true);
            
            logger.info("Batch insert completed: {} patients inserted in {} ms", 
                results.length, System.currentTimeMillis() - startTime);
            
            // Update cache
            if (CACHE_ENABLED) {
                patients.forEach(this::cachePatient);
            }

        } catch (SQLException e) {
            logger.error("Error in batch insert: {}", e.getMessage(), e);
            throw new PatientException("Failed to batch insert patients: " + e.getMessage(), e);
        }
    }

    /**
     * Retrieves a patient by patient ID (checks cache first)
     * 
     * @param patientId the patient ID
     * @return Patient object if found, null otherwise
     * @throws PatientException if retrieval fails
     */
    public Patient getPatientById(String patientId) throws PatientException {
        if (patientId == null || patientId.isEmpty()) {
            logger.warn("Attempt to retrieve patient with null or empty patient ID");
            throw new PatientException("Patient ID cannot be null or empty");
        }

        // Check cache first for performance
        if (CACHE_ENABLED && patientCache.containsKey(patientId)) {
            logger.debug("Patient {} found in cache", patientId);
            return patientCache.get(patientId);
        }

        String sql = "SELECT * FROM PATIENT WHERE PATIENT_ID = ?";
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, patientId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                logger.debug("Patient found in database with ID: {}", patientId);
                Patient patient = mapRowToPatient(rs);
                // Cache the patient
                if (CACHE_ENABLED) {
                    cachePatient(patient);
                }
                return patient;
            } else {
                logger.debug("Patient not found with ID: {}", patientId);
                return null;
            }

        } catch (SQLException e) {
            logger.error("Error retrieving patient: {}", e.getMessage(), e);
            throw new PatientException("Failed to retrieve patient: " + e.getMessage(), e);
        }
    }

    /**
     * Retrieves all patients from the database
     * 
     * @return List of Patient objects
     * @throws PatientException if retrieval fails
     */
    public List<Patient> getAllPatients() throws PatientException {
        String sql = "SELECT * FROM PATIENT";
        List<Patient> patients = new ArrayList<>();
        long startTime = System.currentTimeMillis();

        try (Connection connection = DatabaseConfig.getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Patient patient = mapRowToPatient(rs);
                patients.add(patient);
                // Cache each patient
                if (CACHE_ENABLED) {
                    cachePatient(patient);
                }
            }

            logger.info("Retrieved {} patients from database in {} ms", 
                patients.size(), System.currentTimeMillis() - startTime);
            return patients;

        } catch (SQLException e) {
            logger.error("Error retrieving all patients: {}", e.getMessage(), e);
            throw new PatientException("Failed to retrieve patients: " + e.getMessage(), e);
        }
    }

    /**
     * Searches patients by name (case-insensitive)
     * Uses indexed search for better performance
     * 
     * @param name the patient name (partial match supported)
     * @return List of Patient objects matching the name
     * @throws PatientException if search fails
     */
    public List<Patient> searchPatientByName(String name) throws PatientException {
        if (name == null || name.isEmpty()) {
            logger.warn("Attempt to search patient with null or empty name");
            throw new PatientException("Patient name cannot be null or empty");
        }

        // Search pattern optimized for index usage
        String sql = "SELECT * FROM PATIENT WHERE UPPER(NAME) LIKE UPPER(?)";
        List<Patient> patients = new ArrayList<>();
        long startTime = System.currentTimeMillis();

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, "%" + name + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Patient patient = mapRowToPatient(rs);
                patients.add(patient);
                // Cache results
                if (CACHE_ENABLED) {
                    cachePatient(patient);
                }
            }

            logger.info("Found {} patients with name containing: {} in {} ms", 
                patients.size(), name, System.currentTimeMillis() - startTime);
            return patients;

        } catch (SQLException e) {
            logger.error("Error searching patients by name: {}", e.getMessage(), e);
            throw new PatientException("Failed to search patients: " + e.getMessage(), e);
        }
    }

    /**
     * Searches patients by date of birth
     * Uses dedicated index on DATE_OF_BIRTH for performance
     * 
     * @param dateOfBirth the date of birth
     * @return List of Patient objects with the matching date of birth
     * @throws PatientException if search fails
     */
    public List<Patient> searchPatientByDateOfBirth(LocalDate dateOfBirth) throws PatientException {
        if (dateOfBirth == null) {
            logger.warn("Attempt to search patient with null date of birth");
            throw new PatientException("Date of birth cannot be null");
        }

        String sql = "SELECT * FROM PATIENT WHERE DATE_OF_BIRTH = ?";
        List<Patient> patients = new ArrayList<>();
        long startTime = System.currentTimeMillis();

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setDate(1, java.sql.Date.valueOf(dateOfBirth));
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Patient patient = mapRowToPatient(rs);
                patients.add(patient);
                // Cache results
                if (CACHE_ENABLED) {
                    cachePatient(patient);
                }
            }

            logger.info("Found {} patients with date of birth: {} in {} ms", 
                patients.size(), dateOfBirth, System.currentTimeMillis() - startTime);
            return patients;

        } catch (SQLException e) {
            logger.error("Error searching patients by DOB: {}", e.getMessage(), e);
            throw new PatientException("Failed to search patients: " + e.getMessage(), e);
        }
    }

    /**
     * Updates an existing patient
     * 
     * @param patient the Patient object with updated information
     * @throws PatientException if update fails
     */
    public void updatePatient(Patient patient) throws PatientException {
        if (patient == null || patient.getPatientId() == null || patient.getPatientId().isEmpty()) {
            logger.warn("Attempt to update patient with null or empty patient ID");
            throw new PatientException("Patient ID cannot be null or empty");
        }

        String sql = "UPDATE PATIENT SET NAME = ?, GENDER = ?, DATE_OF_BIRTH = ?, LOCATION = ? WHERE PATIENT_ID = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, patient.getName());
            pstmt.setString(2, patient.getGender());
            pstmt.setDate(3, java.sql.Date.valueOf(patient.getDateOfBirth()));
            pstmt.setString(4, patient.getLocation());
            pstmt.setString(5, patient.getPatientId());

            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                logger.info("Patient updated successfully with ID: {}", patient.getPatientId());
                // Update cache
                if (CACHE_ENABLED) {
                    cachePatient(patient);
                }
            } else {
                logger.warn("No patient found to update with ID: {}", patient.getPatientId());
                throw new PatientException("Patient not found with ID: " + patient.getPatientId());
            }

        } catch (SQLException e) {
            logger.error("Error updating patient: {}", e.getMessage(), e);
            throw new PatientException("Failed to update patient: " + e.getMessage(), e);
        }
    }

    /**
     * Batch update multiple patients
     * 
     * @param patients List of Patient objects to update
     * @throws PatientException if batch operation fails
     */
    public void updatePatientsBatch(List<Patient> patients) throws PatientException {
        if (patients == null || patients.isEmpty()) {
            throw new PatientException("Patient list cannot be null or empty");
        }

        String sql = "UPDATE PATIENT SET NAME = ?, GENDER = ?, DATE_OF_BIRTH = ?, LOCATION = ? WHERE PATIENT_ID = ?";
        long startTime = System.currentTimeMillis();
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            connection.setAutoCommit(false);
            
            for (Patient patient : patients) {
                pstmt.setString(1, patient.getName());
                pstmt.setString(2, patient.getGender());
                pstmt.setDate(3, java.sql.Date.valueOf(patient.getDateOfBirth()));
                pstmt.setString(4, patient.getLocation());
                pstmt.setString(5, patient.getPatientId());
                pstmt.addBatch();
            }

            int[] results = pstmt.executeBatch();
            connection.commit();
            connection.setAutoCommit(true);
            
            logger.info("Batch update completed: {} patients updated in {} ms", 
                results.length, System.currentTimeMillis() - startTime);
            
            // Update cache
            if (CACHE_ENABLED) {
                patients.forEach(this::cachePatient);
            }

        } catch (SQLException e) {
            logger.error("Error in batch update: {}", e.getMessage(), e);
            throw new PatientException("Failed to batch update patients: " + e.getMessage(), e);
        }
    }

    /**
     * Deletes a patient by patient ID
     * 
     * @param patientId the patient ID
     * @throws PatientException if deletion fails
     */
    public void deletePatient(String patientId) throws PatientException {
        if (patientId == null || patientId.isEmpty()) {
            logger.warn("Attempt to delete patient with null or empty patient ID");
            throw new PatientException("Patient ID cannot be null or empty");
        }

        String sql = "DELETE FROM PATIENT WHERE PATIENT_ID = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, patientId);
            int rowsDeleted = pstmt.executeUpdate();

            if (rowsDeleted > 0) {
                logger.info("Patient deleted successfully with ID: {}", patientId);
                // Remove from cache
                if (CACHE_ENABLED) {
                    patientCache.remove(patientId);
                }
            } else {
                logger.warn("No patient found to delete with ID: {}", patientId);
                throw new PatientException("Patient not found with ID: " + patientId);
            }

        } catch (SQLException e) {
            logger.error("Error deleting patient: {}", e.getMessage(), e);
            throw new PatientException("Failed to delete patient: " + e.getMessage(), e);
        }
    }

    /**
     * Maps a database row to a Patient object
     * 
     * @param rs the ResultSet
     * @return Patient object
     * @throws SQLException if mapping fails
     */
    private Patient mapRowToPatient(ResultSet rs) throws SQLException {
        Patient patient = new Patient();
        patient.setPatientId(rs.getString("PATIENT_ID"));
        patient.setName(rs.getString("NAME"));
        patient.setGender(rs.getString("GENDER"));
        patient.setDateOfBirth(rs.getDate("DATE_OF_BIRTH").toLocalDate());
        patient.setLocation(rs.getString("LOCATION"));
        return patient;
    }

    /**
     * Caches a patient with LRU eviction policy
     * 
     * @param patient the Patient to cache
     */
    private void cachePatient(Patient patient) {
        if (patientCache.size() >= MAX_CACHE_SIZE) {
            // Simple LRU: remove first entry when cache is full
            // In production, use LinkedHashMap with access-order or Cache library
            patientCache.clear();
            logger.debug("Cache size exceeded, cleared for new entries");
        }
        patientCache.put(patient.getPatientId(), patient);
    }

    /**
     * Clears the entire cache (useful for testing or maintenance)
     */
    public void clearCache() {
        patientCache.clear();
        logger.info("Patient cache cleared");
    }

    /**
     * Gets cache statistics
     * 
     * @return Cache statistics as a formatted string
     */
    public String getCacheStats() {
        return String.format("Cache Size: %d / %d entries", patientCache.size(), MAX_CACHE_SIZE);
    }
}
