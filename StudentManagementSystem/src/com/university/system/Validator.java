package com.university.system;

/**
 * Utility class for input validation and data verification.
 * <p>
 * This class encapsulates all validation logic following the Single Responsibility Principle.
 * It provides static validation methods to centralize validation rules and reduce code duplication
 * across the application. Each validation method throws {@link InvalidStudentException} with
 * descriptive error messages if validation fails.
 * </p>
 * 
 * <p><strong>Design Benefits:</strong></p>
 * <ul>
 *   <li>Centralized validation logic (DRY principle)</li>
 *   <li>Easier to maintain and update validation rules</li>
 *   <li>Reusable across multiple classes</li>
 *   <li>Consistent error messages</li>
 * </ul>
 * 
 * @author Software Engineering Student
 * @version 2.0
 * @since 1.0
 */
public final class Validator {
    
    // Private constructor to prevent instantiation
    private Validator() {
        throw new AssertionError("Cannot instantiate utility class");
    }
    
    /**
     * Validates that a string is not null or empty.
     * 
     * @param value the string to validate
     * @param fieldName the name of the field being validated (for error message)
     * @throws InvalidStudentException if the string is null or empty after trimming
     */
    public static void validateNotEmpty(String value, String fieldName) 
            throws InvalidStudentException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidStudentException(fieldName + " cannot be null or empty");
        }
    }
    
    /**
     * Validates that a string matches a specific regex pattern.
     * 
     * @param value the string to validate
     * @param pattern the regex pattern to match
     * @param fieldName the name of the field being validated (for error message)
     * @param errorMessage descriptive error message if validation fails
     * @throws InvalidStudentException if the string does not match the pattern
     */
    public static void validatePattern(String value, String pattern, String fieldName, String errorMessage) 
            throws InvalidStudentException {
        if (!value.matches(pattern)) {
            throw new InvalidStudentException(errorMessage);
        }
    }
    
    /**
     * Validates that a string contains an email-like format.
     * 
     * @param email the email string to validate
     * @throws InvalidStudentException if email is null or doesn't contain '@'
     */
    public static void validateEmail(String email) throws InvalidStudentException {
        validateNotEmpty(email, "Email");
        if (!email.contains("@")) {
            throw new InvalidStudentException("Email must be valid (contain @)");
        }
    }
    
    /**
     * Validates that a phone number contains only valid characters.
     * Valid characters include digits, spaces, dashes, plus signs, and parentheses.
     * 
     * @param phoneNumber the phone number string to validate
     * @throws InvalidStudentException if phone number contains invalid characters
     */
    public static void validatePhoneNumber(String phoneNumber) throws InvalidStudentException {
        validateNotEmpty(phoneNumber, "Phone number");
        String cleaned = phoneNumber.replaceAll("[\\d\\s\\-+()]", "");
        if (!cleaned.isEmpty()) {
            throw new InvalidStudentException("Phone number contains invalid characters");
        }
    }
    
    /**
     * Validates that a numeric value is within a specified range (inclusive).
     * 
     * @param value the numeric value to validate
     * @param min the minimum allowed value (inclusive)
     * @param max the maximum allowed value (inclusive)
     * @param fieldName the name of the field being validated (for error message)
     * @throws InvalidStudentException if value is outside the specified range
     */
    public static void validateRange(double value, double min, double max, String fieldName) 
            throws InvalidStudentException {
        if (value < min || value > max) {
            throw new InvalidStudentException(
                fieldName + " must be between " + min + " and " + max);
        }
    }
    
    /**
     * Validates that an integer value is positive (greater than 0).
     * 
     * @param value the integer value to validate
     * @param fieldName the name of the field being validated (for error message)
     * @throws InvalidStudentException if value is not positive
     */
    public static void validatePositive(int value, String fieldName) 
            throws InvalidStudentException {
        if (value <= 0) {
            throw new InvalidStudentException(fieldName + " must be greater than 0");
        }
    }
    
    /**
     * Validates that an object reference is not null.
     * 
     * @param object the object to validate
     * @param objectName the name of the object being validated (for error message)
     * @throws InvalidStudentException if object is null
     */
    public static void validateNotNull(Object object, String objectName) 
            throws InvalidStudentException {
        if (object == null) {
            throw new InvalidStudentException(objectName + " cannot be null");
        }
    }
}
