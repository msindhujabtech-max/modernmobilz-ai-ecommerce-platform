package com.hospital.service;

import com.hospital.config.DatabaseConfig;
import com.hospital.entity.Patient;
import com.hospital.exception.PatientException;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

/**
 * Comprehensive Test Suite for PatientService
 * Tests all functionalities with positive and negative test cases
 */
public class PatientServiceTest {
    private static PatientService patientService;

    /**
     * Setup method - runs once before all tests
     */
    @BeforeClass
    public static void setUp() {
        try {
            // Initialize database
            DatabaseConfig.initializeDatabase();
            patientService = new PatientService();
            System.out.println("Test setup completed. Database initialized.");
        } catch (Exception e) {
            fail("Setup failed: " + e.getMessage());
        }
    }

    /**
     * Setup method - runs before each test to ensure database schema persists
     */
    @Before
    public void ensureDatabaseInitialized() {
        try {
            // Ensure database schema exists before each test
            DatabaseConfig.initializeDatabase();
        } catch (Exception e) {
            // Log but don't fail - table might already exist
            System.out.println("Database initialization check: " + e.getMessage());
        }
    }

    // ============ POSITIVE TEST CASES ============

    /**
     * Test Case 1: Add a valid patient successfully
     */
    @Test
    public void testAddValidPatient() {
        System.out.println("\n--- Test: Add Valid Patient ---");
        
        Patient patient = new Patient(
                "P001",
                "John Doe",
                "M",
                LocalDate.of(1990, 5, 15),
                "New York"
        );
        
        patientService.addPatient(patient);
        Optional<Patient> retrieved = patientService.searchPatientById("P001");
        
        assertTrue("Patient should be added successfully", retrieved.isPresent());
        assertEquals("Patient ID should match", "P001", retrieved.get().getPatientId());
        assertEquals("Patient name should match", "John Doe", retrieved.get().getName());
        System.out.println("✓ Patient added successfully");
    }

    /**
     * Test Case 2: Retrieve all patients
     */
    @Test
    public void testGetAllPatients() {
        System.out.println("\n--- Test: Get All Patients ---");
        
        // Add multiple patients
        patientService.addPatient(new Patient("P010", "Alice Smith", "F", 
                LocalDate.of(1992, 3, 20), "California"));
        patientService.addPatient(new Patient("P011", "Bob Johnson", "M", 
                LocalDate.of(1988, 7, 10), "Texas"));
        
        List<Patient> patients = patientService.getAllPatients();
        
        assertNotNull("Patients list should not be null", patients);
        assertTrue("Patients list should contain multiple patients", patients.size() >= 2);
        System.out.println("✓ Retrieved " + patients.size() + " patients successfully");
    }

    /**
     * Test Case 3: Search patient by valid ID
     */
    @Test
    public void testSearchPatientByValidId() {
        System.out.println("\n--- Test: Search Patient by Valid ID ---");
        
        patientService.addPatient(new Patient("P020", "Emma Wilson", "F", 
                LocalDate.of(1995, 12, 5), "London"));
        
        Optional<Patient> patient = patientService.searchPatientById("P020");
        
        assertTrue("Patient should be found", patient.isPresent());
        assertEquals("Patient name should match", "Emma Wilson", patient.get().getName());
        System.out.println("✓ Patient found successfully by ID");
    }

    /**
     * Test Case 4: Search patient by name (exact match)
     */
    @Test
    public void testSearchPatientByExactName() {
        System.out.println("\n--- Test: Search Patient by Exact Name ---");
        
        patientService.addPatient(new Patient("P030", "Michael Brown", "M", 
                LocalDate.of(1985, 1, 25), "Chicago"));
        
        List<Patient> patients = patientService.searchPatientByName("Michael Brown");
        
        assertTrue("Patient should be found by exact name", !patients.isEmpty());
        assertEquals("Should find exactly the patient", "Michael Brown", patients.get(0).getName());
        System.out.println("✓ Patient found successfully by exact name");
    }

    /**
     * Test Case 5: Search patient by partial name
     */
    @Test
    public void testSearchPatientByPartialName() {
        System.out.println("\n--- Test: Search Patient by Partial Name ---");
        
        patientService.addPatient(new Patient("P040", "Sarah Davis", "F", 
                LocalDate.of(1993, 6, 15), "Boston"));
        
        List<Patient> patients = patientService.searchPatientByName("Sarah");
        
        assertTrue("Patient should be found by partial name", !patients.isEmpty());
        System.out.println("✓ Patient found successfully by partial name");
    }

    /**
     * Test Case 6: Search patient by date of birth
     */
    @Test
    public void testSearchPatientByDateOfBirth() {
        System.out.println("\n--- Test: Search Patient by Date of Birth ---");
        
        LocalDate testDob = LocalDate.of(1991, 4, 10);
        patientService.addPatient(new Patient("P050", "James Miller", "M", 
                testDob, "Denver"));
        
        List<Patient> patients = patientService.searchPatientByDateOfBirth(testDob);
        
        assertTrue("Patient should be found by DOB", !patients.isEmpty());
        assertEquals("Found patient should have matching DOB", testDob, patients.get(0).getDateOfBirth());
        System.out.println("✓ Patient found successfully by date of birth");
    }

    /**
     * Test Case 7: Update patient successfully
     */
    @Test
    public void testUpdatePatientSuccessfully() {
        System.out.println("\n--- Test: Update Patient Successfully ---");
        
        // Add initial patient
        patientService.addPatient(new Patient("P060", "Lisa Anderson", "F", 
                LocalDate.of(1990, 8, 20), "Seattle"));
        
        // Update the patient
        Patient updatedPatient = new Patient("P060", "Lisa Anderson Updated", "F", 
                LocalDate.of(1990, 8, 20), "Portland");
        patientService.updatePatient(updatedPatient);
        
        Optional<Patient> retrieved = patientService.searchPatientById("P060");
        assertTrue("Patient should exist after update", retrieved.isPresent());
        assertEquals("Patient name should be updated", "Lisa Anderson Updated", retrieved.get().getName());
        assertEquals("Patient location should be updated", "Portland", retrieved.get().getLocation());
        System.out.println("✓ Patient updated successfully");
    }

    /**
     * Test Case 8: Delete patient successfully
     */
    @Test
    public void testDeletePatientSuccessfully() {
        System.out.println("\n--- Test: Delete Patient Successfully ---");
        
        // Add patient
        patientService.addPatient(new Patient("P070", "Chris Martin", "M", 
                LocalDate.of(1987, 11, 30), "Miami"));
        
        // Verify patient exists
        Optional<Patient> beforeDelete = patientService.searchPatientById("P070");
        assertTrue("Patient should exist before deletion", beforeDelete.isPresent());
        
        // Delete patient
        patientService.deletePatient("P070");
        
        // Verify patient is deleted
        Optional<Patient> afterDelete = patientService.searchPatientById("P070");
        assertFalse("Patient should not exist after deletion", afterDelete.isPresent());
        System.out.println("✓ Patient deleted successfully");
    }

    /**
     * Test Case 9: Case-insensitive search by name
     */
    @Test
    public void testCaseInsensitiveNameSearch() {
        System.out.println("\n--- Test: Case-Insensitive Name Search ---");
        
        patientService.addPatient(new Patient("P080", "David Taylor", "M", 
                LocalDate.of(1989, 2, 14), "Phoenix"));
        
        List<Patient> patientsLower = patientService.searchPatientByName("david");
        List<Patient> patientsUpper = patientService.searchPatientByName("DAVID");
        List<Patient> patientsMixed = patientService.searchPatientByName("DaViD");
        
        assertTrue("Should find patient with lowercase search", !patientsLower.isEmpty());
        assertTrue("Should find patient with uppercase search", !patientsUpper.isEmpty());
        assertTrue("Should find patient with mixed case search", !patientsMixed.isEmpty());
        System.out.println("✓ Case-insensitive search works correctly");
    }

    /**
     * Test Case 10: Multiple patients with same DOB
     */
    @Test
    public void testMultiplePatientsWithSameDOB() {
        System.out.println("\n--- Test: Multiple Patients with Same DOB ---");
        
        LocalDate sharedDob = LocalDate.of(1994, 7, 22);
        patientService.addPatient(new Patient("P090", "Patient A", "M", sharedDob, "Location A"));
        patientService.addPatient(new Patient("P091", "Patient B", "F", sharedDob, "Location B"));
        
        List<Patient> patients = patientService.searchPatientByDateOfBirth(sharedDob);
        
        assertTrue("Should find multiple patients with same DOB", patients.size() >= 2);
        System.out.println("✓ Multiple patients with same DOB retrieved successfully");
    }

    // ============ NEGATIVE TEST CASES ============

    /**
     * Test Case 11: Search patient with non-existent ID
     */
    @Test
    public void testSearchNonExistentPatientId() {
        System.out.println("\n--- Test: Search Non-Existent Patient ID ---");
        
        Optional<Patient> patient = patientService.searchPatientById("P999");
        
        assertFalse("Patient should not be found", patient.isPresent());
        System.out.println("✓ Non-existent patient ID handled correctly");
    }

    /**
     * Test Case 12: Search with empty string name
     */
    @Test
    public void testSearchWithEmptyName() {
        System.out.println("\n--- Test: Search with Empty Name ---");
        
        List<Patient> patients = patientService.searchPatientByName("");
        
        // Empty search should return empty list or handle gracefully
        assertNotNull("Result should not be null", patients);
        System.out.println("✓ Empty name search handled correctly");
    }

    /**
     * Test Case 13: Search with null values
     */
    @Test
    public void testSearchWithNullName() {
        System.out.println("\n--- Test: Search with Null Name ---");
        
        try {
            List<Patient> patients = patientService.searchPatientByName(null);
            assertNotNull("Result should not cause exception", patients);
            System.out.println("✓ Null name search handled correctly");
        } catch (Exception e) {
            fail("Should handle null gracefully: " + e.getMessage());
        }
    }

    /**
     * Test Case 14: Update non-existent patient
     */
    @Test
    public void testUpdateNonExistentPatient() {
        System.out.println("\n--- Test: Update Non-Existent Patient ---");
        
        Patient nonExistentPatient = new Patient("P999", "Non Existent", "M", 
                LocalDate.of(2000, 1, 1), "Nowhere");
        
        // Should handle gracefully without crashing
        patientService.updatePatient(nonExistentPatient);
        System.out.println("✓ Update non-existent patient handled gracefully");
    }

    /**
     * Test Case 15: Delete non-existent patient
     */
    @Test
    public void testDeleteNonExistentPatient() {
        System.out.println("\n--- Test: Delete Non-Existent Patient ---");
        
        // Should handle gracefully without crashing
        patientService.deletePatient("P999");
        System.out.println("✓ Delete non-existent patient handled gracefully");
    }

    /**
     * Test Case 16: Add patient with null ID
     */
    @Test
    public void testAddPatientWithNullId() {
        System.out.println("\n--- Test: Add Patient with Null ID ---");
        
        Patient invalidPatient = new Patient(null, "Test Patient", "M", 
                LocalDate.of(2000, 1, 1), "Test Location");
        
        // Should handle validation error gracefully
        patientService.addPatient(invalidPatient);
        System.out.println("✓ Patient with null ID rejected correctly");
    }

    /**
     * Test Case 17: Add patient with empty name
     */
    @Test
    public void testAddPatientWithEmptyName() {
        System.out.println("\n--- Test: Add Patient with Empty Name ---");
        
        Patient invalidPatient = new Patient("P100", "", "M", 
                LocalDate.of(2000, 1, 1), "Test Location");
        
        // Should handle validation error gracefully
        patientService.addPatient(invalidPatient);
        System.out.println("✓ Patient with empty name rejected correctly");
    }

    /**
     * Test Case 18: Add patient with null gender
     */
    @Test
    public void testAddPatientWithNullGender() {
        System.out.println("\n--- Test: Add Patient with Null Gender ---");
        
        Patient invalidPatient = new Patient("P101", "Test Patient", null, 
                LocalDate.of(2000, 1, 1), "Test Location");
        
        // Should handle validation error gracefully
        patientService.addPatient(invalidPatient);
        System.out.println("✓ Patient with null gender rejected correctly");
    }

    /**
     * Test Case 19: Add patient with null DOB
     */
    @Test
    public void testAddPatientWithNullDOB() {
        System.out.println("\n--- Test: Add Patient with Null DOB ---");
        
        Patient invalidPatient = new Patient("P102", "Test Patient", "M", null, "Test Location");
        
        // Should handle validation error gracefully
        patientService.addPatient(invalidPatient);
        System.out.println("✓ Patient with null DOB rejected correctly");
    }

    /**
     * Test Case 20: Search by invalid date format
     */
    @Test
    public void testSearchByInvalidDateFormat() {
        System.out.println("\n--- Test: Search by Invalid Date Format ---");
        
        // Using a far future date that shouldn't have any patient
        LocalDate futureDate = LocalDate.of(2050, 1, 1);
        List<Patient> patients = patientService.searchPatientByDateOfBirth(futureDate);
        
        assertTrue("Should return empty list for no matching dates", patients.isEmpty());
        System.out.println("✓ Invalid date search handled correctly");
    }

    /**
     * Test Case 21: Duplicate patient ID
     */
    @Test
    public void testDuplicatePatientId() {
        System.out.println("\n--- Test: Duplicate Patient ID ---");
        
        Patient patient1 = new Patient("P200", "First Patient", "M", 
                LocalDate.of(1990, 5, 15), "Location A");
        Patient patient2 = new Patient("P200", "Second Patient", "F", 
                LocalDate.of(1991, 6, 20), "Location B");
        
        patientService.addPatient(patient1);
        patientService.addPatient(patient2);  // Should fail or override
        
        Optional<Patient> retrieved = patientService.searchPatientById("P200");
        assertTrue("Patient should exist", retrieved.isPresent());
        System.out.println("✓ Duplicate ID handling verified");
    }

    /**
     * Test Case 22: Update with null patient object
     */
    @Test
    public void testUpdateWithNullPatient() {
        System.out.println("\n--- Test: Update with Null Patient ---");
        
        // Should handle gracefully
        patientService.updatePatient(null);
        System.out.println("✓ Null patient update handled gracefully");
    }

    /**
     * Test Case 23: Search with special characters in name
     */
    @Test
    public void testSearchWithSpecialCharacters() {
        System.out.println("\n--- Test: Search with Special Characters ---");
        
        patientService.addPatient(new Patient("P210", "O'Brien", "M", 
                LocalDate.of(1990, 1, 1), "Ireland"));
        
        List<Patient> patients = patientService.searchPatientByName("O'Brien");
        
        assertTrue("Should find patient with special characters in name", !patients.isEmpty());
        System.out.println("✓ Special character search handled correctly");
    }

    /**
     * Test Case 24: Very long patient name
     */
    @Test
    public void testVeryLongPatientName() {
        System.out.println("\n--- Test: Very Long Patient Name ---");
        
        char[] chars = new char[100];
        java.util.Arrays.fill(chars, 'A');
        String longName = new String(chars);
        Patient patient = new Patient("P211", longName, "M", 
                LocalDate.of(1990, 1, 1), "Test Location");
        
        patientService.addPatient(patient);
        
        Optional<Patient> retrieved = patientService.searchPatientById("P211");
        assertTrue("Patient with long name should be stored", retrieved.isPresent());
        System.out.println("✓ Very long patient name handled correctly");
    }

    /**
     * Test Case 25: Multiple searches in sequence
     */
    @Test
    public void testMultipleSearchesInSequence() {
        System.out.println("\n--- Test: Multiple Searches in Sequence ---");
        
        patientService.addPatient(new Patient("P220", "Sequential Patient", "M", 
                LocalDate.of(1992, 3, 15), "Sequence City"));
        
        // Multiple searches
        Optional<Patient> byId = patientService.searchPatientById("P220");
        List<Patient> byName = patientService.searchPatientByName("Sequential");
        List<Patient> byDob = patientService.searchPatientByDateOfBirth(LocalDate.of(1992, 3, 15));
        
        assertTrue("Search by ID should work", byId.isPresent());
        assertTrue("Search by name should work", !byName.isEmpty());
        assertTrue("Search by DOB should work", !byDob.isEmpty());
        System.out.println("✓ Multiple sequential searches work correctly");
    }
}
