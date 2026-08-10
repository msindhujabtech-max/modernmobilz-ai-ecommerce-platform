package com.university.system;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Main business logic class managing the student and course data for the university system.
 * <p>
 * This class implements the core operations for the Student Management System, including
 * student and course management, enrollment coordination, and reporting. It acts as a
 * façade to simplify client interaction with the complex student and course objects.
 * </p>
 * 
 * <p><strong>Design Pattern:</strong> Façade Pattern</p>
 * <p>
 * This class simplifies the interaction between students, courses, and the system by
 * providing high-level operations while hiding implementation complexity.
 * </p>
 * 
 * <p><strong>Key Responsibilities:</strong></p>
 * <ul>
 *   <li>Manage student collection and provide search/query operations</li>
 *   <li>Manage course collection and provide search/query operations</li>
 *   <li>Coordinate student-course enrollments</li>
 *   <li>Enforce system-wide business rules and constraints</li>
 *   <li>Generate system reports and statistics</li>
 * </ul>
 * 
 * <p><strong>Thread Safety:</strong></p>
 * This class is not thread-safe. For concurrent access, use external synchronization
 * or create a thread-safe wrapper.
 * </p>
 * 
 * @author Software Engineering Student
 * @version 2.0
 * @since 1.0
 * @see Student
 * @see Course
 * @see Validator
 */
public class StudentManagementSystem {
    
    /**
     * Collection of all students in the system.
     */
    private List<Student> students;
    
    /**
     * Collection of all courses in the system.
     */
    private List<Course> courses;
    
    /**
     * Constructs a new {@code StudentManagementSystem} with empty collections.
     * <p>
     * Initializes the system ready to accept student and course additions.
     * </p>
     */
    public StudentManagementSystem() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    
    // ==================== Student Management ====================
    
    /**
     * Adds a new student to the system.
     * <p>
     * Validates that the student is not null and that the student ID is unique.
     * If a student with the same ID already exists, an exception is thrown.
     * </p>
     * 
     * @param student the student to add (cannot be null)
     * @throws InvalidStudentException if student is null or student ID already exists
     */
    public void addStudent(Student student) throws InvalidStudentException {
        Validator.validateNotNull(student, "Student");
        
        if (findStudentById(student.getStudentId()).isPresent()) {
            throw new InvalidStudentException(
                "Student with ID " + student.getStudentId() + " already exists");
        }
        
        students.add(student);
    }
    
    /**
     * Removes a student from the system by their ID.
     * 
     * @param studentId the ID of the student to remove
     * @throws InvalidStudentException if student not found
     */
    public void removeStudent(String studentId) throws InvalidStudentException {
        Optional<Student> student = findStudentById(studentId);
        if (!student.isPresent()) {
            throw new InvalidStudentException("Student with ID " + studentId + " not found");
        }
        students.remove(student.get());
    }
    
    /**
     * Finds a student by their ID.
     * <p>
     * Uses {@link Optional} for null-safe retrieval.
     * </p>
     * 
     * @param studentId the ID of the student to find
     * @return an Optional containing the student if found
     */
    public Optional<Student> findStudentById(String studentId) {
        return students.stream()
            .filter(s -> s.getStudentId().equals(studentId))
            .findFirst();
    }
    
    /**
     * Finds all students with a specific major.
     * 
     * @param major the major to search for
     * @return a list of students with the specified major
     */
    public List<Student> findStudentsByMajor(String major) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getMajor().equalsIgnoreCase(major)) {
                result.add(s);
            }
        }
        return result;
    }
    
    /**
     * Gets the total number of students in the system.
     * 
     * @return the number of students
     */
    public int getTotalStudents() {
        return students.size();
    }
    
    /**
     * Gets an unmodifiable list of all students.
     * 
     * @return a defensive copy of the student list
     */
    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(new ArrayList<>(students));
    }
    
    // ==================== Course Management ====================
    
    /**
     * Adds a new course to the system.
     * <p>
     * Validates that the course is not null and that the course ID is unique.
     * If a course with the same ID already exists, an exception is thrown.
     * </p>
     * 
     * @param course the course to add (cannot be null)
     * @throws InvalidStudentException if course is null or course ID already exists
     */
    public void addCourse(Course course) throws InvalidStudentException {
        Validator.validateNotNull(course, "Course");
        
        if (findCourseById(course.getCourseId()).isPresent()) {
            throw new InvalidStudentException(
                "Course with ID " + course.getCourseId() + " already exists");
        }
        
        courses.add(course);
    }
    
    /**
     * Finds a course by its ID.
     * <p>
     * Uses {@link Optional} for null-safe retrieval.
     * </p>
     * 
     * @param courseId the ID of the course to find
     * @return an Optional containing the course if found
     */
    public Optional<Course> findCourseById(String courseId) {
        return courses.stream()
            .filter(c -> c.getCourseId().equals(courseId))
            .findFirst();
    }
    
    /**
     * Gets the total number of courses in the system.
     * 
     * @return the number of courses
     */
    public int getTotalCourses() {
        return courses.size();
    }
    
    /**
     * Gets an unmodifiable list of all courses.
     * 
     * @return a defensive copy of the course list
     */
    public List<Course> getAllCourses() {
        return Collections.unmodifiableList(new ArrayList<>(courses));
    }
    
    // ==================== Enrollment Management ====================
    
    /**
     * Enrolls a student in a course.
     * <p>
     * Finds the student and course by their IDs, validates both exist, and then
     * delegates enrollment to the course. This coordinating method improves code
     * clarity and error handling.
     * </p>
     * 
     * @param studentId the ID of the student to enroll
     * @param courseId the ID of the course
     * @throws InvalidStudentException if student or course not found, or enrollment fails
     * @throws DuplicateEnrollmentException if student is already enrolled
     */
    public void enrollStudentInCourse(String studentId, String courseId) 
            throws InvalidStudentException, DuplicateEnrollmentException {
        Optional<Student> student = findStudentById(studentId);
        if (!student.isPresent()) {
            throw new InvalidStudentException("Student with ID " + studentId + " not found");
        }
        
        Optional<Course> course = findCourseById(courseId);
        if (!course.isPresent()) {
            throw new InvalidStudentException("Course with ID " + courseId + " not found");
        }
        
        course.get().enrollStudent(student.get());
    }
    
    /**
     * Gets the number of students enrolled in a specific course.
     * 
     * @param courseId the ID of the course
     * @return the number of enrolled students
     * @throws InvalidStudentException if course not found
     */
    public int getCourseEnrollmentCount(String courseId) throws InvalidStudentException {
        Optional<Course> course = findCourseById(courseId);
        if (!course.isPresent()) {
            throw new InvalidStudentException("Course with ID " + courseId + " not found");
        }
        return course.get().getEnrolledCount();
    }
    
    // ==================== Query and Sorting ====================
    
    /**
     * Gets all students sorted by name in alphabetical order.
     * 
     * @return a sorted list of students (A-Z by name)
     */
    public List<Student> getAllStudentsSortedByName() {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparing(Student::getName));
        return sorted;
    }
    
    /**
     * Gets all students sorted by GPA in descending order (highest first).
     * <p>
     * Students with no grades (GPA = 0.0) appear at the end.
     * </p>
     * 
     * @return a sorted list of students (highest GPA first)
     */
    public List<Student> getTopStudentsByGPA() {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparingDouble(Student::getGPA).reversed());
        return sorted;
    }
    
    /**
     * Gets all courses with available enrollment seats.
     * <p>
     * Returns only courses that have not reached their capacity limit.
     * </p>
     * 
     * @return a list of courses with available seats
     */
    public List<Course> getCoursesWithAvailableSeats() {
        List<Course> available = new ArrayList<>();
        for (Course c : courses) {
            if (!c.isFull()) {
                available.add(c);
            }
        }
        return available;
    }
    
    /**
     * Gets all courses that are at full capacity.
     * 
     * @return a list of full courses
     */
    public List<Course> getFullCourses() {
        List<Course> full = new ArrayList<>();
        for (Course c : courses) {
            if (c.isFull()) {
                full.add(c);
            }
        }
        return full;
    }
    
    /**
     * Gets students with a GPA above a specified threshold.
     * 
     * @param minGPA the minimum GPA threshold
     * @return a list of students with GPA >= minGPA, sorted by GPA descending
     */
    public List<Student> getStudentsByMinGPA(double minGPA) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getGPA() >= minGPA) {
                result.add(s);
            }
        }
        result.sort(Comparator.comparingDouble(Student::getGPA).reversed());
        return result;
    }
    
    // ==================== Reporting ====================
    
    /**
     * Generates a comprehensive report of all students in the system.
     * <p>
     * The report includes student count and detailed information for each student
     * sorted by GPA in descending order.
     * </p>
     * 
     * @return a formatted report string
     */
    public String generateStudentReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n").append("=".repeat(60)).append("\n");
        report.append("STUDENT REPORT\n");
        report.append("=".repeat(60)).append("\n");
        report.append("Total Students: ").append(students.size()).append("\n\n");
        
        if (students.isEmpty()) {
            report.append("No students in system.\n");
        } else {
            for (Student s : getTopStudentsByGPA()) {
                report.append(s.getDetails()).append("\n");
            }
        }
        
        report.append("=".repeat(60)).append("\n");
        return report.toString();
    }
    
    /**
     * Generates a comprehensive report of all courses in the system.
     * <p>
     * The report includes course count and detailed information for each course
     * showing enrollment and available capacity.
     * </p>
     * 
     * @return a formatted report string
     */
    public String generateCourseReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n").append("=".repeat(60)).append("\n");
        report.append("COURSE REPORT\n");
        report.append("=".repeat(60)).append("\n");
        report.append("Total Courses: ").append(courses.size()).append("\n\n");
        
        if (courses.isEmpty()) {
            report.append("No courses in system.\n");
        } else {
            for (Course c : courses) {
                report.append(c.toString()).append("\n");
                report.append("  Enrollment: ").append(c.getEnrolledCount())
                      .append("/").append(c.getCapacity()).append(" | ")
                      .append("Available Seats: ").append(c.getAvailableSeats()).append("\n");
            }
        }
        
        report.append("=".repeat(60)).append("\n");
        return report.toString();
    }
    
    /**
     * Generates a summary statistics report for the system.
     * 
     * @return a formatted statistics report string
     */
    public String generateSummaryReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n").append("=".repeat(60)).append("\n");
        report.append("SYSTEM SUMMARY\n");
        report.append("=".repeat(60)).append("\n");
        
        report.append("Total Students: ").append(students.size()).append("\n");
        report.append("Total Courses: ").append(courses.size()).append("\n");
        
        if (!students.isEmpty()) {
            double avgGPA = students.stream()
                .mapToDouble(Student::getGPA)
                .average()
                .orElse(0.0);
            report.append("Average Student GPA: ").append(String.format("%.2f", avgGPA)).append("\n");
            
            Student topStudent = getTopStudentsByGPA().get(0);
            report.append("Top Student: ").append(topStudent.getName())
                  .append(" (GPA: ").append(topStudent.getGPA()).append(")\n");
        }
        
        if (!courses.isEmpty()) {
            int totalEnrolled = courses.stream()
                .mapToInt(Course::getEnrolledCount)
                .sum();
            report.append("Total Enrollments: ").append(totalEnrolled).append("\n");
            report.append("Courses at Capacity: ").append(getFullCourses().size()).append("\n");
        }
        
        report.append("=".repeat(60)).append("\n");
        return report.toString();
    }
}
