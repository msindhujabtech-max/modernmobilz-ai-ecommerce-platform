package com.university.system;

/**
 * Checked exception thrown when student data is invalid or an invalid operation is attempted.
 * <p>
 * This exception is used throughout the application to indicate validation errors or
 * constraint violations related to student data or operations. Examples include:
 * </p>
 * <ul>
 *   <li>Null or empty values for required fields</li>
 *   <li>Invalid email or phone number formats</li>
 *   <li>Out-of-range values (e.g., grades not between 0-100)</li>
 *   <li>Capacity constraints (e.g., course at full capacity)</li>
 *   <li>Not found errors (e.g., student ID doesn't exist)</li>
 * </ul>
 * 
 * <p><strong>Usage Example:</strong></p>
 * <pre>
 * try {
 *     Student student = new Student("John", "invalid.email", "555-1234", "201501", "CS");
 * } catch (InvalidStudentException e) {
 *     System.err.println("Validation error: " + e.getMessage());
 * }
 * </pre>
 * 
 * @author Software Engineering Student
 * @version 2.0
 * @since 1.0
 * @see DuplicateEnrollmentException
 */
public class InvalidStudentException extends Exception {
    
    /**
     * Serial version UID for serialization compatibility.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Constructs an {@code InvalidStudentException} with the specified detail message.
     * 
     * @param message the detail message explaining what validation failed
     */
    public InvalidStudentException(String message) {
        super(message);
    }

    /**
     * Constructs an {@code InvalidStudentException} with the specified detail message
     * and cause (another exception).
     * 
     * @param message the detail message explaining what validation failed
     * @param cause the cause (another exception) that triggered this exception
     */
    public InvalidStudentException(String message, Throwable cause) {
        super(message, cause);
    }
}
