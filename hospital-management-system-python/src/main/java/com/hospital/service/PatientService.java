package com.hospital.service;

import com.hospital.dao.PatientDAO;
import com.hospital.entity.Patient;
import com.hospital.exception.GlobalExceptionHandler;
import com.hospital.exception.PatientException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Patient Service Layer
 * Handles business logic for patient operations using Stream API
 */
public class PatientService {
    private static final Logger logger = LoggerFactory.getLogger(PatientService.class);
    private final PatientDAO patientDAO;

    // Constructor
    public PatientService() {
        this.patientDAO = new PatientDAO();
        logger.info("PatientService initialized");
    }

    /**
     * Adds a new patient with validation
     *
     * @param patient the Patient object to add
     */
    public void addPatient(Patient patient) {
        try {
            logger.info("Adding new patient: {}", patient.getName());
            
            // Validation
            if (!validatePatient(patient)) {
                GlobalExceptionHandler.handleValidationError("Invalid patient data");
                return;
            }

            patientDAO.addPatient(patient);
            logger.info("Patient added successfully");
            System.out.println("✓ Patient added successfully!");

        } catch (PatientException e) {
            GlobalExceptionHandler.handlePatientException(e);
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    /**
     * Retrieves all patients
     *
     * @return List of all patients
     */
    public List<Patient> getAllPatients() {
        try {
            logger.info("Retrieving all patients");
            return patientDAO.getAllPatients();
        } catch (PatientException e) {
            GlobalExceptionHandler.handlePatientException(e);
            return List.of();
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
            return List.of();
        }
    }

    /**
     * Retrieves a patient by ID
     *
     * @param patientId the patient ID
     * @return Optional containing the Patient if found
     */
    public Optional<Patient> getPatientById(String patientId) {
        try {
            logger.info("Retrieving patient with ID: {}", patientId);
            Patient patient = patientDAO.getPatientById(patientId);
            return Optional.ofNullable(patient);
        } catch (PatientException e) {
            GlobalExceptionHandler.handlePatientException(e);
            return Optional.empty();
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
            return Optional.empty();
        }
    }

    /**
     * Searches patients by name using Stream API
     * Performs case-insensitive search
     *
     * @param name the patient name to search for
     * @return List of patients matching the name
     */
    public List<Patient> searchPatientByName(String name) {
        try {
            logger.info("Searching patients by name: {}", name);
            List<Patient> allPatients = patientDAO.searchPatientByName(name);
            
            // Using Stream API for filtering and processing
            return allPatients.stream()
                    .filter(p -> p.getName() != null && !p.getName().isEmpty())
                    .collect(Collectors.toList());
                    
        } catch (PatientException e) {
            GlobalExceptionHandler.handlePatientException(e);
            return List.of();
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
            return List.of();
        }
    }

    /**
     * Searches patients by date of birth using Stream API
     *
     * @param dateOfBirth the date of birth to search for
     * @return List of patients with matching date of birth
     */
    public List<Patient> searchPatientByDateOfBirth(LocalDate dateOfBirth) {
        try {
            logger.info("Searching patients by date of birth: {}", dateOfBirth);
            List<Patient> allPatients = patientDAO.searchPatientByDateOfBirth(dateOfBirth);
            
            // Using Stream API for filtering
            return allPatients.stream()
                    .filter(p -> p.getDateOfBirth() != null && p.getDateOfBirth().equals(dateOfBirth))
                    .collect(Collectors.toList());
                    
        } catch (PatientException e) {
            GlobalExceptionHandler.handlePatientException(e);
            return List.of();
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
            return List.of();
        }
    }

    /**
     * Searches patients by patient ID using Stream API
     *
     * @param patientId the patient ID to search for
     * @return Optional containing the Patient if found
     */
    public Optional<Patient> searchPatientById(String patientId) {
        try {
            logger.info("Searching patient by ID: {}", patientId);
            Patient patient = patientDAO.getPatientById(patientId);
            
            return Optional.ofNullable(patient);
            
        } catch (PatientException e) {
            GlobalExceptionHandler.handlePatientException(e);
            return Optional.empty();
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
            return Optional.empty();
        }
    }

    /**
     * Updates an existing patient with validation
     *
     * @param patient the Patient object with updated information
     */
    public void updatePatient(Patient patient) {
        try {
            // Check for null first
            if (patient == null) {
                GlobalExceptionHandler.handleValidationError("Patient cannot be null");
                return;
            }
            
            logger.info("Updating patient with ID: {}", patient.getPatientId());
            
            // Validation
            if (!validatePatient(patient)) {
                GlobalExceptionHandler.handleValidationError("Invalid patient data");
                return;
            }

            patientDAO.updatePatient(patient);
            logger.info("Patient updated successfully");
            System.out.println("✓ Patient updated successfully!");

        } catch (PatientException e) {
            GlobalExceptionHandler.handlePatientException(e);
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    /**
     * Deletes a patient
     *
     * @param patientId the patient ID to delete
     */
    public void deletePatient(String patientId) {
        try {
            logger.info("Deleting patient with ID: {}", patientId);
            patientDAO.deletePatient(patientId);
            logger.info("Patient deleted successfully");
            System.out.println("✓ Patient deleted successfully!");

        } catch (PatientException e) {
            GlobalExceptionHandler.handlePatientException(e);
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    /**
     * Displays all patients in a formatted way using Stream API
     */
    public void displayAllPatients() {
        try {
            List<Patient> patients = getAllPatients();
            
            if (patients.isEmpty()) {
                System.out.println("No patients found in the system.");
                logger.info("No patients available to display");
                return;
            }

            System.out.println("\n=== ALL PATIENTS ===");
            System.out.println(String.format("%-15s %-25s %-10s %-15s %-30s", 
                    "Patient ID", "Name", "Gender", "DOB", "Location"));
            System.out.println(repeat('=', 95));
            
            patients.stream()
                    .forEach(p -> System.out.println(String.format("%-15s %-25s %-10s %-15s %-30s",
                            p.getPatientId(),
                            p.getName(),
                            p.getGender(),
                            p.getDateOfBirth(),
                            p.getLocation())));
            
            System.out.println(repeat('=', 95));
            System.out.println("Total Patients: " + patients.size() + "\n");

        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    /**
     * Validates a patient object
     *
     * @param patient the Patient object to validate
     * @return true if valid, false otherwise
     */
    private boolean validatePatient(Patient patient) {
        if (patient == null) {
            logger.warn("Patient is null");
            return false;
        }

        if (patient.getPatientId() == null || patient.getPatientId().trim().isEmpty()) {
            logger.warn("Patient ID is null or empty");
            return false;
        }

        if (patient.getName() == null || patient.getName().trim().isEmpty()) {
            logger.warn("Patient name is null or empty");
            return false;
        }

        if (patient.getGender() == null || patient.getGender().trim().isEmpty()) {
            logger.warn("Patient gender is null or empty");
            return false;
        }

        if (patient.getDateOfBirth() == null) {
            logger.warn("Patient date of birth is null");
            return false;
        }

        if (patient.getLocation() == null || patient.getLocation().trim().isEmpty()) {
            logger.warn("Patient location is null or empty");
            return false;
        }

        return true;
    }

    private String repeat(char ch, int count) {
        if (count <= 0) return "";
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) sb.append(ch);
        return sb.toString();
    }
}
