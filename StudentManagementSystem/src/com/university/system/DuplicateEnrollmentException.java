package com.university.system;

/**
 * Checked exception thrown when attempting to enroll a student in a course
 * they are already enrolled in.
 * <p>
 * This exception is specifically used to handle duplicate enrollment attempts,
 * which violate the business rule that each student can only be enrolled in
 * a given course once. This is a specialization of {@link InvalidStudentException}
 * to provide more granular exception handling.
 * </p>
 * 
 * <p><strong>Usage Example:</strong></p>
 * <pre>
 * try {
 *     course.enrollStudent(student);  // First enrollment - succeeds
 *     course.enrollStudent(student);  // Second enrollment - throws exception
 * } catch (DuplicateEnrollmentException e) {
 *     System.err.println("Student already enrolled: " + e.getMessage());
 * }
 * </pre>
 * 
 * <p><strong>Design Pattern:</strong></p>
 * This exception follows the specificity principle - by having a dedicated exception
 * for duplicate enrollments, calling code can handle this scenario differently from
 * other validation errors if needed.
 * </p>
 * 
 * @author Software Engineering Student
 * @version 2.0
 * @since 1.0
 * @see InvalidStudentException
 * @see Course#enrollStudent(Student)
 */
public class DuplicateEnrollmentException extends Exception {
    
    /**
     * Serial version UID for serialization compatibility.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Constructs a {@code DuplicateEnrollmentException} with the specified detail message.
     * 
     * @param message the detail message explaining which student/course combination
     *               caused the duplicate enrollment issue
     */
    public DuplicateEnrollmentException(String message) {
        super(message);
    }
}
