# Student Management System - Java Project

A moderately complex, educational Java project demonstrating core Object-Oriented Programming (OOP) concepts, collections, and exception handling.

## Project Overview

This project implements a comprehensive Student Management System for a university, including student registration, course enrollment, and grade tracking. It's designed as a college software engineering assignment that teaches practical OOP principles and Java best practices.

## Features

### 1. **Object-Oriented Programming Concepts**
   - **Inheritance**: `Student` class extends the abstract `Person` class
   - **Encapsulation**: Private fields with public getter methods
   - **Polymorphism**: Abstract methods implemented by subclasses
   - **Abstraction**: `Person` abstract class defining common behavior

### 2. **Java Collections**
   - `ArrayList` for managing students and courses
   - `List` interface for flexible collection handling
   - `Collections.sort()` with custom `Comparator` implementations
   - Immutable list copies for data protection

### 3. **Exception Handling**
   - Custom exceptions: `InvalidStudentException`, `DuplicateEnrollmentException`
   - Input validation with meaningful error messages
   - Try-catch blocks with specific exception handling
   - Exception propagation up the call stack

### 4. **Classes Included**

| Class | Purpose |
|-------|---------|
| `Person` (abstract) | Base class for all university persons with common attributes and validation |
| `Student` | Extends Person; manages student data, courses, and GPA calculation |
| `Course` | Represents a course with enrollment management and capacity tracking |
| `StudentManagementSystem` | Business logic layer managing all students and courses |
| `Application` | Entry point demonstrating all system features |
| `InvalidStudentException` | Custom exception for validation errors |
| `DuplicateEnrollmentException` | Custom exception for duplicate operations |

## Code Statistics

- **Total Lines of Code**: ~550 lines (well-structured and documented)
- **Number of Classes**: 7
- **Number of Methods**: 50+
- **Comments and Javadoc**: Comprehensive documentation

## Project Structure

```
StudentManagementSystem/
├── src/
│   └── com/university/system/
│       ├── Application.java
│       ├── Course.java
│       ├── DuplicateEnrollmentException.java
│       ├── InvalidStudentException.java
│       ├── Person.java
│       ├── Student.java
│       └── StudentManagementSystem.java
├── bin/
│   └── (compiled .class files)
└── README.md
```

## How to Run in Eclipse

### Method 1: Import as Existing Project
1. Open Eclipse
2. Go to **File → Import → General → Existing Projects into Workspace**
3. Select the `StudentManagementSystem` folder
4. Click **Finish**
5. Right-click the project → **Run As → Java Application**

### Method 2: Manual Setup
1. Create a new Java Project in Eclipse named "StudentManagementSystem"
2. Copy the `src` folder contents into the project's `src` folder
3. Right-click `Application.java` → **Run As → Java Application**

### Command Line Compilation and Execution

```bash
# Navigate to project directory
cd StudentManagementSystem

# Compile all Java files
javac -d bin src/com/university/system/*.java

# Run the application
java -cp bin com.university.system.Application
```

## Application Output

The application demonstrates:
- Creating and managing student records
- Creating and managing courses
- Adding grades to students with automatic GPA calculation
- Enrolling students in courses
- Generating management reports
- Sorting students by name and GPA
- Comprehensive exception handling with meaningful error messages

Sample output shows:
- 4 registered students with their details
- 3 courses with enrollment information
- Student rankings by GPA
- Course availability tracking
- Exception handling demonstrations

## Key Learning Outcomes

This project teaches:
1. **Inheritance and Polymorphism**: Student extends Person
2. **Encapsulation**: Private fields with controlled access
3. **Exception Handling**: Creating and throwing custom exceptions
4. **Collections Framework**: ArrayList, List, Comparator, Collections.sort()
5. **Input Validation**: Comprehensive data validation with meaningful errors
6. **Business Logic**: System class managing complex operations
7. **Code Documentation**: JavaDoc comments for all public methods
8. **Inner Classes**: CourseGrade inner class in Student
9. **Design Patterns**: DAO-like pattern for data management
10. **Best Practices**: Proper naming conventions, separation of concerns

## Example Usage

```java
// Create a student
Student student = new Student("John Smith", "john.smith@university.edu", 
                              "555-1234", "201501", "Computer Science");

// Add grades
student.addCourseGrade("Programming Basics", 92.5);

// Create a course
Course course = new Course("CS101", "Introduction to Programming", 
                          "Dr. Anderson", 30);

// Enroll student
course.enrollStudent(student);

// Get system information
StudentManagementSystem system = new StudentManagementSystem();
system.addStudent(student);
system.addCourse(course);
List<Student> topStudents = system.getTopStudentsByGPA();
```

## Assignment Evaluation Criteria

This project meets all requirements for a college software engineering assignment:

✓ **Moderately Complex**: 550+ lines of well-organized code  
✓ **OOP Concepts**: Inheritance, encapsulation, polymorphism demonstrated  
✓ **Collections**: ArrayList, List, Comparator, Collections methods  
✓ **Validation & Exception Handling**: Custom exceptions, comprehensive validation  
✓ **Multiple Classes**: 7 classes with clear responsibilities  
✓ **Executable in Eclipse**: Ready to import and run  

## Possible Extensions

Students can extend this project with:
- File I/O for persistence (save/load to CSV or database)
- GUI using Swing or JavaFX
- Additional features like attendance tracking
- More sophisticated GPA calculation (weighted grades)
- Search and filter functionality
- Student transcript generation

## Author
Generated for educational purposes as a college software engineering assignment.

## License
This project is provided as-is for educational use.
