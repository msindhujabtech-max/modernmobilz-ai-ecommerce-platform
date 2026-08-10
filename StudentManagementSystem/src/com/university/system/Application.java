package com.university.system;

/**
 * Main entry point application demonstrating the Student Management System.
 * <p>
 * This class provides a comprehensive demonstration of all system features including:
 * </p>
 * <ul>
 *   <li>Student creation and management</li>
 *   <li>Course creation and management</li>
 *   <li>Grade tracking and GPA calculation</li>
 *   <li>Student-course enrollment</li>
 *   <li>Data validation and exception handling</li>
 *   <li>System reporting and statistics</li>
 * </ul>
 * 
 * <p><strong>Key Features Demonstrated:</strong></p>
 * <ul>
 *   <li>OOP: Inheritance, Encapsulation, Polymorphism, Abstraction</li>
 *   <li>Collections: ArrayList, List interface, Comparator, Stream API</li>
 *   <li>Exception Handling: Custom exceptions with specific error messages</li>
 *   <li>SOLID Principles: Single Responsibility, Open/Closed, Dependency Inversion</li>
 *   <li>Design Patterns: Façade, Strategy, Template Method</li>
 * </ul>
 * 
 * <p><strong>Execution Flow:</strong></p>
 * <ol>
 *   <li>Initialize system</li>
 *   <li>Create and add students</li>
 *   <li>Create and add courses</li>
 *   <li>Add grades to students</li>
 *   <li>Enroll students in courses</li>
 *   <li>Generate system reports</li>
 *   <li>Display query results</li>
 *   <li>Demonstrate exception handling</li>
 * </ol>
 * 
 * @author Software Engineering Student
 * @version 2.0
 * @since 1.0
 * @see StudentManagementSystem
 * @see Student
 * @see Course
 */
public class Application {
    
    /**
     * Main method serving as the application entry point.
     * <p>
     * Creates a student management system instance, populates it with sample data,
     * and demonstrates key system functionality.
     * </p>
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        displayHeader();
        
        StudentManagementSystem system = new StudentManagementSystem();
        
        try {
            // Step 1: Create and add students
            displayStep("STEP 1: Creating Students", 
                "Adding 4 students to the system with various majors");
            addStudentsToSystem(system);
            displaySuccess("Added 4 students successfully");
            
            // Step 2: Create and add courses
            displayStep("STEP 2: Creating Courses",
                "Adding 3 courses with different capacity limits");
            addCoursesToSystem(system);
            displaySuccess("Added 3 courses successfully");
            
            // Step 3: Add grades to students
            displayStep("STEP 3: Adding Course Grades",
                "Recording grades for students (automatic GPA calculation)");
            addGradesToStudents(system);
            displaySuccess("Added grades for all students");
            
            // Step 4: Enroll students in courses
            displayStep("STEP 4: Enrolling Students in Courses",
                "Coordinating student-course relationships");
            enrollStudents(system);
            displaySuccess("Successfully enrolled students in courses");
            
            // Step 5: Generate reports
            displayStep("STEP 5: Generating System Reports",
                "Creating comprehensive reports from collected data");
            System.out.println(system.generateStudentReport());
            System.out.println(system.generateCourseReport());
            System.out.println(system.generateSummaryReport());
            
            // Step 6: Advanced queries
            displayStep("STEP 6: Advanced Query Operations",
                "Demonstrating search, filtering, and sorting functionality");
            performAdvancedQueries(system);
            
            // Step 7: Exception handling demonstration
            displayStep("STEP 7: Exception Handling Demonstration",
                "Testing validation and constraint enforcement");
            demonstrateExceptionHandling(system);
            
            // Step 8: Data integrity check
            displayStep("STEP 8: Final System State",
                "Verifying data consistency after all operations");
            displayFinalSystemState(system);
            
            displayFooter(true);
            
        } catch (InvalidStudentException | DuplicateEnrollmentException e) {
            System.err.println("\nUnexpected error during execution: " + e.getMessage());
            e.printStackTrace();
            displayFooter(false);
        }
    }
    
    /**
     * Adds sample students to the system.
     * 
     * @param system the system to add students to
     * @throws InvalidStudentException if student creation fails
     */
    private static void addStudentsToSystem(StudentManagementSystem system)
            throws InvalidStudentException {
        Student student1 = new Student("John Smith", "john.smith@university.edu",
            "555-1234", "201501", "Computer Science");
        Student student2 = new Student("Sarah Johnson", "sarah.johnson@university.edu",
            "555-5678", "201502", "Mathematics");
        Student student3 = new Student("Michael Davis", "michael.davis@university.edu",
            "555-9012", "201503", "Computer Science");
        Student student4 = new Student("Emily Williams", "emily.williams@university.edu",
            "555-3456", "201504", "Physics");
        
        system.addStudent(student1);
        system.addStudent(student2);
        system.addStudent(student3);
        system.addStudent(student4);
    }
    
    /**
     * Adds sample courses to the system.
     * 
     * @param system the system to add courses to
     * @throws InvalidStudentException if course creation fails
     */
    private static void addCoursesToSystem(StudentManagementSystem system)
            throws InvalidStudentException {
        Course course1 = new Course("CS101", "Introduction to Programming",
            "Dr. Anderson", 30);
        Course course2 = new Course("CS201", "Data Structures",
            "Prof. Martinez", 25);
        Course course3 = new Course("MATH101", "Calculus I",
            "Dr. Smith", 35);
        
        system.addCourse(course1);
        system.addCourse(course2);
        system.addCourse(course3);
    }
    
    /**
     * Adds sample grades to students for GPA calculation.
     * 
     * @param system the system containing students
     * @throws InvalidStudentException if grade addition fails
     */
    private static void addGradesToStudents(StudentManagementSystem system)
            throws InvalidStudentException {
        System.out.println("  Adding grades to Computer Science student (201501)...");
        system.findStudentById("201501").ifPresent(s -> {
            try {
                s.addCourseGrade("Programming Basics", 92.5);
                s.addCourseGrade("Web Development", 88.0);
            } catch (InvalidStudentException e) {
                System.err.println("Error adding grades: " + e.getMessage());
            }
        });
        
        System.out.println("  Adding grades to Mathematics student (201502)...");
        system.findStudentById("201502").ifPresent(s -> {
            try {
                s.addCourseGrade("Calculus I", 95.0);
                s.addCourseGrade("Linear Algebra", 90.5);
            } catch (InvalidStudentException e) {
                System.err.println("Error adding grades: " + e.getMessage());
            }
        });
        
        System.out.println("  Adding grades to Computer Science student (201503)...");
        system.findStudentById("201503").ifPresent(s -> {
            try {
                s.addCourseGrade("Programming Basics", 85.5);
                s.addCourseGrade("Data Structures", 87.0);
            } catch (InvalidStudentException e) {
                System.err.println("Error adding grades: " + e.getMessage());
            }
        });
        
        System.out.println("  Adding grades to Physics student (201504)...");
        system.findStudentById("201504").ifPresent(s -> {
            try {
                s.addCourseGrade("Physics I", 91.0);
                s.addCourseGrade("Calculus I", 89.5);
            } catch (InvalidStudentException e) {
                System.err.println("Error adding grades: " + e.getMessage());
            }
        });
    }
    
    /**
     * Enrolls students in courses.
     * 
     * @param system the system for enrollments
     * @throws InvalidStudentException if student or course not found
     * @throws DuplicateEnrollmentException if already enrolled
     */
    private static void enrollStudents(StudentManagementSystem system)
            throws InvalidStudentException, DuplicateEnrollmentException {
        System.out.println("  Enrolling John Smith (201501) in CS101...");
        system.enrollStudentInCourse("201501", "CS101");
        
        System.out.println("  Enrolling Sarah Johnson (201502) in MATH101...");
        system.enrollStudentInCourse("201502", "MATH101");
        
        System.out.println("  Enrolling Michael Davis (201503) in CS101...");
        system.enrollStudentInCourse("201503", "CS101");
        
        System.out.println("  Enrolling Michael Davis (201503) in CS201...");
        system.enrollStudentInCourse("201503", "CS201");
        
        System.out.println("  Enrolling Emily Williams (201504) in MATH101...");
        system.enrollStudentInCourse("201504", "MATH101");
    }
    
    /**
     * Performs advanced query operations on the system.
     * 
     * @param system the system to query
     * @throws InvalidStudentException if operation fails
     */
    private static void performAdvancedQueries(StudentManagementSystem system)
            throws InvalidStudentException {
        System.out.println("\n--- Students by Major (Computer Science) ---");
        for (Student s : system.findStudentsByMajor("Computer Science")) {
            System.out.println("  " + s.getName() + " (GPA: " + s.getGPA() + ")");
        }
        
        System.out.println("\n--- Students by Major (Mathematics) ---");
        for (Student s : system.findStudentsByMajor("Mathematics")) {
            System.out.println("  " + s.getName() + " (GPA: " + s.getGPA() + ")");
        }
        
        System.out.println("\n--- All Students Sorted by Name ---");
        for (Student s : system.getAllStudentsSortedByName()) {
            System.out.println("  " + s.getName() + " | ID: " + s.getStudentId() +
                " | Major: " + s.getMajor() + " | GPA: " + s.getGPA());
        }
        
        System.out.println("\n--- Courses with Available Seats ---");
        for (Course c : system.getCoursesWithAvailableSeats()) {
            System.out.println("  " + c.getCourseId() + ": " + c.getCourseName() +
                " | Available: " + c.getAvailableSeats());
        }
        
        System.out.println("\n--- Students with GPA >= 90.0 ---");
        for (Student s : system.getStudentsByMinGPA(90.0)) {
            System.out.println("  " + s.getName() + " (GPA: " + s.getGPA() + ")");
        }
    }
    
    /**
     * Demonstrates exception handling for various error scenarios.
     * 
     * @param system the system to test with
     */
    private static void demonstrateExceptionHandling(StudentManagementSystem system) {
        System.out.println("\n--- Testing Exception: Duplicate Student ID ---");
        try {
            Student duplicate = new Student("John Duplicate", "john@test.edu",
                "555-0000", "201501", "Engineering");
            system.addStudent(duplicate);
            displayWarning("ERROR: Should have caught duplicate student ID exception!");
        } catch (InvalidStudentException e) {
            displaySuccess("Caught expected: " + e.getMessage());
        }
        
        System.out.println("\n--- Testing Exception: Duplicate Enrollment ---");
        try {
            system.enrollStudentInCourse("201501", "CS101");
            displayWarning("ERROR: Should have caught duplicate enrollment exception!");
        } catch (DuplicateEnrollmentException e) {
            displaySuccess("Caught expected: " + e.getMessage());
        } catch (InvalidStudentException e) {
            displayWarning("Unexpected error: " + e.getMessage());
        }
        
        System.out.println("\n--- Testing Exception: Invalid Email Format ---");
        try {
            Student invalid = new Student("Test Student", "invalid-email-no-at-sign",
                "555-1111", "201510", "Engineering");
            displayWarning("ERROR: Should have caught email validation exception!");
        } catch (InvalidStudentException e) {
            displaySuccess("Caught expected: " + e.getMessage());
        }
        
        System.out.println("\n--- Testing Exception: Invalid Student ID Format ---");
        try {
            Student invalid = new Student("Test Student", "test@university.edu",
                "555-2222", "12345", "Engineering");
            displayWarning("ERROR: Should have caught student ID format exception!");
        } catch (InvalidStudentException e) {
            displaySuccess("Caught expected: " + e.getMessage());
        }
        
        System.out.println("\n--- Testing Exception: Grade Out of Range ---");
        try {
            Student s = system.findStudentById("201501").get();
            s.addCourseGrade("Invalid Course", 150.0);
            displayWarning("ERROR: Should have caught grade range exception!");
        } catch (InvalidStudentException e) {
            displaySuccess("Caught expected: " + e.getMessage());
        }
        
        System.out.println("\n--- Testing Exception: Student Not Found ---");
        try {
            system.enrollStudentInCourse("999999", "CS101");
            displayWarning("ERROR: Should have caught student not found exception!");
        } catch (InvalidStudentException e) {
            displaySuccess("Caught expected: " + e.getMessage());
        } catch (DuplicateEnrollmentException e) {
            displayWarning("Unexpected error: " + e.getMessage());
        }
    }
    
    /**
     * Displays the final system state and statistics.
     * 
     * @param system the system to report on
     */
    private static void displayFinalSystemState(StudentManagementSystem system) {
        System.out.println("\n--- FINAL SYSTEM STATE ---");
        System.out.println("Total Students: " + system.getTotalStudents());
        System.out.println("Total Courses: " + system.getTotalCourses());
        System.out.println("Students with Grades: " + system.getAllStudents().stream()
            .filter(s -> s.getCourseCount() > 0).count());
        System.out.println("Full Courses: " + system.getFullCourses().size());
        System.out.println("Courses with Available Seats: "
            + system.getCoursesWithAvailableSeats().size());
    }
    
    // ==================== Display Utility Methods ====================
    
    /**
     * Displays the application header.
     */
    private static void displayHeader() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("  STUDENT MANAGEMENT SYSTEM v2.0 - Enhanced Edition");
        System.out.println("  Object-Oriented Programming & Design Patterns");
        System.out.println("=".repeat(70) + "\n");
    }
    
    /**
     * Displays the application footer.
     * 
     * @param success true if execution was successful, false otherwise
     */
    private static void displayFooter(boolean success) {
        System.out.println("\n" + "=".repeat(70));
        if (success) {
            System.out.println("  ✓ APPLICATION COMPLETED SUCCESSFULLY");
        } else {
            System.out.println("  ✗ APPLICATION TERMINATED WITH ERRORS");
        }
        System.out.println("=".repeat(70) + "\n");
    }
    
    /**
     * Displays a step header with description.
     * 
     * @param stepTitle the title of the step
     * @param description a description of what will be done
     */
    private static void displayStep(String stepTitle, String description) {
        System.out.println("\n[" + stepTitle + "]");
        System.out.println("  " + description);
    }
    
    /**
     * Displays a success message.
     * 
     * @param message the success message
     */
    private static void displaySuccess(String message) {
        System.out.println("  ✓ " + message);
    }
    
    /**
     * Displays a warning message.
     * 
     * @param message the warning message
     */
    private static void displayWarning(String message) {
        System.out.println("  ✗ " + message);
    }
}
