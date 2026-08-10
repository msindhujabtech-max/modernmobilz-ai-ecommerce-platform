package com.hospital.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Global Exception Handler for centralized exception handling
 * Handles all exceptions and logs them appropriately
 */
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handles PatientException
     *
     * @param exception the PatientException to handle
     */
    public static void handlePatientException(PatientException exception) {
        logger.error("Patient Exception occurred: {}", exception.getMessage(), exception);
        System.out.println("Error: " + exception.getMessage());
    }

    /**
     * Handles generic Exception
     *
     * @param exception the Exception to handle
     */
    public static void handleException(Exception exception) {
        logger.error("An unexpected exception occurred: {}", exception.getMessage(), exception);
        System.out.println("Error: An unexpected error occurred - " + exception.getMessage());
    }

    /**
     * Handles SQL exceptions
     *
     * @param exception the SQLException to handle
     */
    public static void handleDatabaseException(java.sql.SQLException exception) {
        logger.error("Database Exception occurred: {}", exception.getMessage(), exception);
        System.out.println("Database Error: " + exception.getMessage());
    }

    /**
     * Handles validation errors
     *
     * @param message validation error message
     */
    public static void handleValidationError(String message) {
        logger.warn("Validation Error: {}", message);
        System.out.println("Validation Error: " + message);
    }
}
