package com.hospital.app;

import com.hospital.config.DatabaseConfig;
import com.hospital.entity.Patient;
import com.hospital.exception.GlobalExceptionHandler;
import com.hospital.service.PatientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Hospital Management System - Main Application
 * Provides an interactive menu-driven interface for managing patients
 */
public class HospitalManagementApp {
    private static final Logger logger = LoggerFactory.getLogger(HospitalManagementApp.class);

    private final PatientService patientService;
    private final Scanner scanner;
    private final DateTimeFormatter dateFormatter;

    public HospitalManagementApp(Scanner scanner) {
        this.patientService = new PatientService();
        this.scanner = scanner;
        this.dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    }

    public static void main(String[] args) {
        logger.info("Starting Hospital Management System");
        try (Scanner scanner = new Scanner(System.in)) {
            // Initialize database
            DatabaseConfig.initializeDatabase();
            logger.info("Database initialized successfully");

            HospitalManagementApp app = new HospitalManagementApp(scanner);
            app.run();

            logger.info("Hospital Management System shutdown");
            System.out.println("\nThank you for using Hospital Management System. Goodbye!");

        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
            logger.error("Application error: {}", e.getMessage(), e);
        } finally {
            DatabaseConfig.closePool();
        }
    }

    /**
     * Start interactive application loop
     */
    public void run() {
        displayWelcomeMessage();

        boolean running = true;
        while (running) {
            displayMenu();
            String choice = prompt("Please select an option (1-8): ");
            running = handleMenuChoice(choice);
        }
    }

    private void displayWelcomeMessage() {
        System.out.println("\n" + repeat('=', 60));
        System.out.println("     WELCOME TO HOSPITAL MANAGEMENT SYSTEM v1.0");
        System.out.println(repeat('=', 60));
        System.out.println("A comprehensive system for managing patient information");
        System.out.println(repeat('=', 60) + "\n");
    }

    private void displayMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Add New Patient");
        System.out.println("2. View All Patients");
        System.out.println("3. Search Patient by ID");
        System.out.println("4. Search Patient by Name");
        System.out.println("5. Search Patient by Date of Birth");
        System.out.println("6. Update Patient");
        System.out.println("7. Delete Patient");
        System.out.println("8. Exit");
    }

    private boolean handleMenuChoice(String choice) {
        try {
            if (choice == null) {
                return true;
            }
            logger.info("User selected menu option: {}", choice);

            MenuOption option = MenuOption.fromChoice(choice);
            switch (option) {
                case ADD:
                    addNewPatient();
                    return true;
                case VIEW_ALL:
                    viewAllPatients();
                    return true;
                case SEARCH_BY_ID:
                    searchPatientById();
                    return true;
                case SEARCH_BY_NAME:
                    searchPatientByName();
                    return true;
                case SEARCH_BY_DOB:
                    searchPatientByDOB();
                    return true;
                case UPDATE:
                    updatePatient();
                    return true;
                case DELETE:
                    deletePatient();
                    return true;
                case EXIT:
                    logger.info("User initiated exit");
                    return false;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 8.");
                    logger.warn("Invalid menu choice: {}", choice);
                    return true;
            }

        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
            return true;
        }
    }

    private void addNewPatient() {
        try {
            logger.info("Adding new patient - collecting input");
            System.out.println("\n=== ADD NEW PATIENT ===");

            String patientId = prompt("Enter Patient ID: ");
            String name = prompt("Enter Patient Name: ");
            String gender = prompt("Enter Gender (M/F/Other): ");
            String dobString = prompt("Enter Date of Birth (yyyy-MM-dd): ");
            LocalDate dob = parseDate(dobString);
            if (dob == null) return;
            String location = prompt("Enter Location: ");

            Patient patient = new Patient(patientId, name, gender, dob, location);
            patientService.addPatient(patient);
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    private void viewAllPatients() {
        try {
            logger.info("Retrieving all patients");
            patientService.displayAllPatients();
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    private void searchPatientById() {
        try {
            logger.info("Searching patient by ID");
            System.out.println("\n=== SEARCH PATIENT BY ID ===");
            String patientId = prompt("Enter Patient ID: ");

            Optional<Patient> patient = patientService.searchPatientById(patientId);
            if (patient.isPresent()) {
                System.out.println("\n✓ Patient Found:");
                System.out.println(formatPatientDetails(patient.get()));
            } else {
                System.out.println("✗ Patient not found with ID: " + patientId);
                logger.warn("Patient not found with ID: {}", patientId);
            }
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    private void searchPatientByName() {
        try {
            logger.info("Searching patient by name");
            System.out.println("\n=== SEARCH PATIENT BY NAME ===");
            String name = prompt("Enter Patient Name (or partial name): ");

            List<Patient> patients = patientService.searchPatientByName(name);
            if (patients.isEmpty()) {
                System.out.println("✗ No patients found with name containing: " + name);
                logger.info("No patients found with name: {}", name);
            } else {
                System.out.println("\n✓ " + patients.size() + " Patient(s) Found:");
                patients.forEach(p -> System.out.println(formatPatientDetails(p)));
            }
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    private void searchPatientByDOB() {
        try {
            logger.info("Searching patient by date of birth");
            System.out.println("\n=== SEARCH PATIENT BY DATE OF BIRTH ===");
            String dobString = prompt("Enter Date of Birth (yyyy-MM-dd): ");

            LocalDate dob = parseDate(dobString);
            if (dob == null) return;

            List<Patient> patients = patientService.searchPatientByDateOfBirth(dob);
            if (patients.isEmpty()) {
                System.out.println("✗ No patients found with DOB: " + dob);
                logger.info("No patients found with DOB: {}", dob);
            } else {
                System.out.println("\n✓ " + patients.size() + " Patient(s) Found:");
                patients.forEach(p -> System.out.println(formatPatientDetails(p)));
            }
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    private void updatePatient() {
        try {
            logger.info("Updating patient - collecting input");
            System.out.println("\n=== UPDATE PATIENT ===");

            String patientId = prompt("Enter Patient ID to update: ");

            Optional<Patient> existingPatient = patientService.searchPatientById(patientId);
            if (existingPatient.isEmpty()) {
                System.out.println("✗ Patient not found with ID: " + patientId);
                logger.warn("Patient not found for update with ID: {}", patientId);
                return;
            }

            System.out.println("Current Patient Details:");
            System.out.println(formatPatientDetails(existingPatient.get()));

            String name = prompt("\nEnter New Patient Name: ");
            String gender = prompt("Enter New Gender (M/F/Other): ");
            String dobString = prompt("Enter New Date of Birth (yyyy-MM-dd): ");
            LocalDate dob = parseDate(dobString);
            if (dob == null) return;
            String location = prompt("Enter New Location: ");

            Patient updatedPatient = new Patient(patientId, name, gender, dob, location);
            patientService.updatePatient(updatedPatient);
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    private void deletePatient() {
        try {
            logger.info("Deleting patient - collecting input");
            System.out.println("\n=== DELETE PATIENT ===");

            String patientId = prompt("Enter Patient ID to delete: ");
            boolean confirmed = confirm("Are you sure you want to delete this patient? (yes/no): ");

            if (confirmed) {
                patientService.deletePatient(patientId);
            } else {
                System.out.println("✗ Deletion cancelled.");
                logger.info("User cancelled patient deletion");
            }
        } catch (Exception e) {
            GlobalExceptionHandler.handleException(e);
        }
    }

    private LocalDate parseDate(String dateString) {
        try {
            return LocalDate.parse(dateString, dateFormatter);
        } catch (DateTimeParseException e) {
            System.out.println("✗ Invalid date format! Please use yyyy-MM-dd format.");
            logger.warn("Date parsing error: {}", e.getMessage());
            return null;
        }
    }

    private String formatPatientDetails(Patient patient) {
        return String.format(
                "  ID: %s | Name: %s | Gender: %s | DOB: %s | Location: %s",
                patient.getPatientId(),
                patient.getName(),
                patient.getGender(),
                patient.getDateOfBirth(),
                patient.getLocation()
        );
    }

    private String prompt(String message) {
        System.out.print(message);
        try {
            return scanner.nextLine().trim();
        } catch (Exception e) {
            logger.warn("Input read error: {}", e.getMessage());
            return null;
        }
    }

    private boolean confirm(String message) {
        String resp = prompt(message);
        if (resp == null) return false;
        resp = resp.trim().toLowerCase();
        return resp.equals("yes") || resp.equals("y");
    }

    private String repeat(char ch, int count) {
        if (count <= 0) return "";
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) sb.append(ch);
        return sb.toString();
    }

    private enum MenuOption {
        ADD("1"), VIEW_ALL("2"), SEARCH_BY_ID("3"), SEARCH_BY_NAME("4"), SEARCH_BY_DOB("5"), UPDATE("6"), DELETE("7"), EXIT("8"), UNKNOWN("");

        private final String key;

        MenuOption(String key) { this.key = key; }

        static MenuOption fromChoice(String choice) {
            if (choice == null) return UNKNOWN;
            for (MenuOption mo : values()) {
                if (mo.key.equals(choice.trim())) return mo;
            }
            return UNKNOWN;
        }
    }
}
