package com.university.system;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Represents a university course with enrollment management.
 * <p>
 * This class manages course information, enrollment capacity, and maintains a list of
 * enrolled students. It enforces business rules such as preventing duplicate enrollments
 * and respecting course capacity limits. This design demonstrates the Single Responsibility
 * Principle by focusing solely on course management logic.
 * </p>
 * 
 * <p><strong>Key Responsibilities:</strong></p>
 * <ul>
 *   <li>Manage course metadata (ID, name, instructor, capacity)</li>
 *   <li>Manage student enrollments</li>
 *   <li>Enforce enrollment constraints (no duplicates, capacity limits)</li>
 *   <li>Provide enrollment information and reports</li>
 * </ul>
 * 
 * <p><strong>Validation Rules:</strong></p>
 * <ul>
 *   <li>Course ID: Non-empty string (converted to uppercase)</li>
 *   <li>Course Name: Non-empty string</li>
 *   <li>Instructor: Non-empty string</li>
 *   <li>Capacity: Must be greater than 0</li>
 * </ul>
 * 
 * <p><strong>Thread Safety:</strong></p>
 * This class is not thread-safe. If concurrent access is needed, external synchronization
 * or use of thread-safe collections is recommended.
 * </p>
 * 
 * @author Software Engineering Student
 * @version 2.0
 * @since 1.0
 * @see Student
 * @see StudentManagementSystem
 */
public class Course {
    
    /**
     * The course's unique identifier (uppercase).
     */
    private String courseId;
    
    /**
     * The name of the course.
     */
    private String courseName;
    
    /**
     * The name of the instructor teaching the course.
     */
    private String instructor;
    
    /**
     * The maximum number of students that can enroll.
     */
    private int capacity;
    
    /**
     * List of students currently enrolled in this course.
     */
    private List<Student> enrolledStudents;
    
    /**
     * Constructs a {@code Course} with the specified information.
     * <p>
     * All parameters are validated before assignment. The course ID is automatically
     * converted to uppercase for consistency.
     * </p>
     * 
     * @param courseId the unique course identifier (converted to uppercase)
     * @param courseName the name of the course
     * @param instructor the instructor's name
     * @param capacity the maximum enrollment capacity (must be > 0)
     * @throws InvalidStudentException if any parameter fails validation
     */
    public Course(String courseId, String courseName, String instructor, int capacity) 
            throws InvalidStudentException {
        setCourseId(courseId);
        setCourseName(courseName);
        setInstructor(instructor);
        setCapacity(capacity);
        this.enrolledStudents = new ArrayList<>();
    }
    
    /**
     * Validates and sets the course ID.
     * <p>
     * The course ID is normalized to uppercase to ensure consistent identification.
     * </p>
     * 
     * @param courseId the course ID (cannot be null or empty)
     * @throws InvalidStudentException if courseId is null or empty
     */
    private void setCourseId(String courseId) throws InvalidStudentException {
        Validator.validateNotEmpty(courseId, "Course ID");
        this.courseId = courseId.toUpperCase().trim();
    }
    
    /**
     * Validates and sets the course name.
     * 
     * @param courseName the course name (cannot be null or empty)
     * @throws InvalidStudentException if courseName is null or empty
     */
    private void setCourseName(String courseName) throws InvalidStudentException {
        Validator.validateNotEmpty(courseName, "Course name");
        this.courseName = courseName.trim();
    }
    
    /**
     * Validates and sets the instructor name.
     * 
     * @param instructor the instructor's name (cannot be null or empty)
     * @throws InvalidStudentException if instructor is null or empty
     */
    private void setInstructor(String instructor) throws InvalidStudentException {
        Validator.validateNotEmpty(instructor, "Instructor name");
        this.instructor = instructor.trim();
    }
    
    /**
     * Validates and sets the course capacity.
     * 
     * @param capacity the maximum enrollment capacity (must be > 0)
     * @throws InvalidStudentException if capacity is not positive
     */
    private void setCapacity(int capacity) throws InvalidStudentException {
        Validator.validatePositive(capacity, "Course capacity");
        this.capacity = capacity;
    }
    
    /**
     * Enrolls a student in this course.
     * <p>
     * This method validates the student, checks for duplicate enrollments, and ensures
     * the course has available capacity before enrollment. If any check fails, an
     * appropriate exception is thrown.
     * </p>
     * 
     * <p><strong>Enrollment Logic:</strong></p>
     * <ol>
     *   <li>Validate student is not null</li>
     *   <li>Check if student is already enrolled (duplicate prevention)</li>
     *   <li>Check if course has available capacity</li>
     *   <li>Add student to enrollment list</li>
     * </ol>
     * 
     * @param student the student to enroll (cannot be null)
     * @throws InvalidStudentException if student is null or course is full
     * @throws DuplicateEnrollmentException if student is already enrolled
     */
    public void enrollStudent(Student student) 
            throws InvalidStudentException, DuplicateEnrollmentException {
        Validator.validateNotNull(student, "Student");
        
        if (isStudentEnrolled(student)) {
            throw new DuplicateEnrollmentException(
                "Student " + student.getName() + " is already enrolled in " + courseName);
        }
        
        if (enrolledStudents.size() >= capacity) {
            throw new InvalidStudentException("Course " + courseName + " is at full capacity");
        }
        
        enrolledStudents.add(student);
    }
    
    /**
     * Checks if a specific student is enrolled in this course.
     * <p>
     * Uses a linear search which is O(n). For courses with many enrollments,
     * consider using a HashSet for O(1) lookup performance.
     * </p>
     * 
     * @param student the student to check
     * @return true if the student is enrolled, false otherwise
     */
    private boolean isStudentEnrolled(Student student) {
        return findStudentById(student.getStudentId()).isPresent();
    }
    
    /**
     * Finds a student by their ID in the enrolled students list.
     * <p>
     * Uses {@link Optional} to provide a null-safe approach to finding students.
     * </p>
     * 
     * @param studentId the ID of the student to find
     * @return an Optional containing the student if found, empty Optional otherwise
     */
    private Optional<Student> findStudentById(String studentId) {
        return enrolledStudents.stream()
            .filter(s -> s.getStudentId().equals(studentId))
            .findFirst();
    }
    
    /**
     * Removes a student from the course by their ID.
     * 
     * @param studentId the ID of the student to remove
     * @throws InvalidStudentException if student with given ID is not found in course
     */
    public void removeStudent(String studentId) throws InvalidStudentException {
        Optional<Student> student = findStudentById(studentId);
        if (!student.isPresent()) {
            throw new InvalidStudentException("Student with ID " + studentId + " not found in course");
        }
        enrolledStudents.remove(student.get());
    }
    
    /**
     * Gets the course ID.
     * 
     * @return the course ID (uppercase)
     */
    public String getCourseId() {
        return courseId;
    }
    
    /**
     * Gets the course name.
     * 
     * @return the course name
     */
    public String getCourseName() {
        return courseName;
    }
    
    /**
     * Gets the instructor's name.
     * 
     * @return the instructor name
     */
    public String getInstructor() {
        return instructor;
    }
    
    /**
     * Gets the maximum enrollment capacity.
     * 
     * @return the course capacity
     */
    public int getCapacity() {
        return capacity;
    }
    
    /**
     * Gets the current number of enrolled students.
     * 
     * @return the number of enrolled students
     */
    public int getEnrolledCount() {
        return enrolledStudents.size();
    }
    
    /**
     * Gets the number of available seats in the course.
     * 
     * @return the number of available enrollment slots
     */
    public int getAvailableSeats() {
        return capacity - enrolledStudents.size();
    }
    
    /**
     * Checks if the course is at full capacity.
     * 
     * @return true if all seats are taken, false otherwise
     */
    public boolean isFull() {
        return enrolledStudents.size() >= capacity;
    }
    
    /**
     * Gets an unmodifiable list of enrolled students.
     * <p>
     * The returned list is a defensive copy to protect the internal state from external modification.
     * </p>
     * 
     * @return an unmodifiable list of enrolled students
     */
    public List<Student> getEnrolledStudents() {
        return Collections.unmodifiableList(new ArrayList<>(enrolledStudents));
    }
    
    /**
     * Gets an unmodifiable list of student IDs.
     * 
     * @return a list of enrolled student IDs
     */
    public List<String> getEnrolledStudentIds() {
        List<String> ids = new ArrayList<>();
        for (Student s : enrolledStudents) {
            ids.add(s.getStudentId());
        }
        return Collections.unmodifiableList(ids);
    }
    
    /**
     * Returns a string representation of the course.
     * <p>
     * Format: Course [ID=CS101, Name=Introduction to Programming, 
     *         Instructor=Dr. Anderson, Enrolled=2/30]
     * </p>
     * 
     * @return a formatted string with course information
     */
    @Override
    public String toString() {
        return "Course [ID=" + courseId + ", Name=" + courseName + 
               ", Instructor=" + instructor + ", Enrolled=" + enrolledStudents.size() + 
               "/" + capacity + "]";
    }
}
