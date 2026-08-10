package com.university.system;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Concrete class representing a student in the university system.
 * <p>
 * {@code Student} extends {@link Person} and adds student-specific functionality including
 * major field of study, student ID tracking, course enrollment, and GPA management.
 * This class demonstrates inheritance, encapsulation, and practical OOP design.
 * </p>
 * 
 * <p><strong>Key Responsibilities:</strong></p>
 * <ul>
 *   <li>Maintain student identity (ID and major)</li>
 *   <li>Track course grades</li>
 *   <li>Calculate and maintain current GPA</li>
 *   <li>Provide access to academic records</li>
 * </ul>
 * 
 * <p><strong>GPA Calculation:</strong></p>
 * GPA is automatically recalculated whenever a new grade is added. It is computed as the
 * average of all course grades and rounded to 2 decimal places.
 * </p>
 * 
 * <p><strong>Validation Rules:</strong></p>
 * <ul>
 *   <li>Student ID: Must be exactly 6 digits</li>
 *   <li>Major: Non-empty string</li>
 *   <li>Course Name: Non-empty string</li>
 *   <li>Grade: Must be between 0 and 100 (inclusive)</li>
 * </ul>
 * 
 * @author Software Engineering Student
 * @version 2.0
 * @since 1.0
 * @see Person
 * @see CourseGrade
 */
public class Student extends Person {
    
    /**
     * Serial version UID for serialization compatibility.
     */
    private static final long serialVersionUID = 1L;
    
    /**
     * Regex pattern for validating student ID (exactly 6 digits).
     */
    private static final String STUDENT_ID_PATTERN = "\\d{6}";
    
    /**
     * The student's unique identifier.
     */
    private String studentId;
    
    /**
     * The student's major field of study.
     */
    private String major;
    
    /**
     * The student's current GPA (Grade Point Average).
     */
    private double gpa;
    
    /**
     * List of course grades for this student.
     */
    private List<CourseGrade> courseGrades;
    
    /**
     * Constructs a {@code Student} with the specified personal and academic information.
     * <p>
     * All parameters are validated before assignment. The student ID must be exactly 6 digits,
     * and the major must be non-empty. Initial GPA is set to 0.0.
     * </p>
     * 
     * @param name the student's full name
     * @param email the student's email address
     * @param phoneNumber the student's phone number
     * @param studentId the student's unique ID (must be 6 digits)
     * @param major the student's major field of study
     * @throws InvalidStudentException if any parameter fails validation
     */
    public Student(String name, String email, String phoneNumber, 
                   String studentId, String major) 
            throws InvalidStudentException {
        super(name, email, phoneNumber);
        setStudentId(studentId);
        setMajor(major);
        this.gpa = 0.0;
        this.courseGrades = new ArrayList<>();
    }
    
    /**
     * Validates and sets the student ID.
     * <p>
     * The student ID must be exactly 6 digits. Leading zeros are preserved.
     * </p>
     * 
     * @param studentId the student ID to set (must match pattern \\d{6})
     * @throws InvalidStudentException if studentId is null, empty, or doesn't match the pattern
     */
    private void setStudentId(String studentId) throws InvalidStudentException {
        Validator.validateNotEmpty(studentId, "Student ID");
        Validator.validatePattern(studentId, STUDENT_ID_PATTERN, "Student ID",
            "Student ID must be exactly 6 digits");
        this.studentId = studentId;
    }
    
    /**
     * Validates and sets the student's major.
     * 
     * @param major the major field of study (cannot be null or empty)
     * @throws InvalidStudentException if major is null or empty
     */
    private void setMajor(String major) throws InvalidStudentException {
        Validator.validateNotEmpty(major, "Major");
        this.major = major.trim();
    }
    
    /**
     * Adds a course grade for this student.
     * <p>
     * The course name and grade are validated, and the grade is added to the student's record.
     * The GPA is automatically recalculated after the grade is added.
     * </p>
     * 
     * @param courseName the name of the course
     * @param grade the grade received in the course (0-100 inclusive)
     * @throws InvalidStudentException if courseName is invalid or grade is out of range
     */
    public void addCourseGrade(String courseName, double grade) 
            throws InvalidStudentException {
        Validator.validateNotEmpty(courseName, "Course name");
        Validator.validateRange(grade, 0, 100, "Grade");
        courseGrades.add(new CourseGrade(courseName, grade));
        recalculateGPA();
    }
    
    /**
     * Recalculates the student's GPA based on all course grades.
     * <p>
     * GPA is computed as the average of all grades, rounded to 2 decimal places.
     * If no grades exist, GPA is set to 0.0.
     * </p>
     * <p>
     * <strong>Performance Note:</strong> This method is called after each grade addition.
     * For students with thousands of grades, consider implementing a running average approach.
     * </p>
     */
    private void recalculateGPA() {
        if (courseGrades.isEmpty()) {
            gpa = 0.0;
        } else {
            double totalGrades = 0;
            for (CourseGrade cg : courseGrades) {
                totalGrades += cg.getGrade();
            }
            // Round to 2 decimal places
            gpa = Math.round((totalGrades / courseGrades.size()) * 100.0) / 100.0;
        }
    }
    
    /**
     * Gets the student's unique identifier.
     * 
     * @return the student ID (6 digits)
     */
    public String getStudentId() {
        return studentId;
    }
    
    /**
     * Gets the student's major field of study.
     * 
     * @return the major
     */
    public String getMajor() {
        return major;
    }
    
    /**
     * Gets the student's current GPA.
     * 
     * @return the GPA (rounded to 2 decimal places), or 0.0 if no grades exist
     */
    public double getGPA() {
        return gpa;
    }
    
    /**
     * Gets a list of all course grades for this student.
     * <p>
     * The returned list is read-only (unmodifiable) to protect the internal state.
     * </p>
     * 
     * @return an unmodifiable list of course grades
     */
    public List<String> getCourseList() {
        List<String> courses = new ArrayList<>();
        for (CourseGrade cg : courseGrades) {
            courses.add(cg.getCourseName() + " (" + cg.getGrade() + ")");
        }
        return Collections.unmodifiableList(courses);
    }
    
    /**
     * Gets the total number of courses the student has grades in.
     * 
     * @return the number of courses with recorded grades
     */
    public int getCourseCount() {
        return courseGrades.size();
    }
    
    /**
     * Returns a detailed string representation of this student.
     * <p>
     * Format: Student [ID=201501, Name=John Smith, Major=Computer Science, GPA=90.25, Courses=2]
     * </p>
     * 
     * @return a formatted string with student details
     */
    @Override
    public String getDetails() {
        return "Student [ID=" + studentId + ", Name=" + getName() + 
               ", Major=" + major + ", GPA=" + gpa + ", Courses=" + 
               courseGrades.size() + "]";
    }
    
    /**
     * Returns a string representation of the student.
     * 
     * @return a formatted string with person and student information
     */
    @Override
    public String toString() {
        return super.toString() + " | Student ID: " + studentId + 
               " | Major: " + major + " | GPA: " + gpa;
    }
    
    /**
     * Inner static class representing a single course grade.
     * <p>
     * This inner class encapsulates the relationship between a course and the grade
     * received in that course. It is made static to avoid holding a reference to
     * the outer Student object, improving memory efficiency.
     * </p>
     * 
     * <p><strong>Thread Safety:</strong> This class is immutable and thread-safe.</p>
     * 
     * @author Software Engineering Student
     * @version 2.0
     */
    private static class CourseGrade {
        
        /**
         * The name of the course.
         */
        private final String courseName;
        
        /**
         * The grade received (0-100).
         */
        private final double grade;
        
        /**
         * Constructs a {@code CourseGrade} with the specified course name and grade.
         * 
         * @param courseName the name of the course
         * @param grade the grade received (0-100)
         */
        CourseGrade(String courseName, double grade) {
            this.courseName = courseName;
            this.grade = grade;
        }
        
        /**
         * Gets the course name.
         * 
         * @return the course name
         */
        String getCourseName() {
            return courseName;
        }
        
        /**
         * Gets the grade.
         * 
         * @return the grade (0-100)
         */
        double getGrade() {
            return grade;
        }
    }
}
