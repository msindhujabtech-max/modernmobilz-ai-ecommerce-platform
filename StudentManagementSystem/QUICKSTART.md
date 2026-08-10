# Quick Start Guide - Student Management System

## 30-Second Setup

### Option 1: Eclipse (Recommended)
1. Open Eclipse
2. **File → Import → Existing Projects into Workspace**
3. Select: `C:\Users\Riaan\eclipse-workspace\StudentManagementSystem`
4. Right-click `Application.java` → **Run As → Java Application**

### Option 2: Command Line
```powershell
cd "C:\Users\Riaan\eclipse-workspace\StudentManagementSystem"
javac -d bin src/com/university/system/*.java
java -cp bin com.university.system.Application
```

### Option 3: Eclipse - Create & Copy
1. Create new Java Project in Eclipse: "StudentManagementSystem"
2. Copy `src` folder contents to project's `src` folder
3. Run Application.java

## What You'll See

The application will execute a complete demonstration:
- Creating 4 students with different majors
- Creating 3 courses
- Adding grades to students (automatic GPA calculation)
- Enrolling students in courses
- Generating reports
- Demonstrating exception handling

**Output includes:**
- Student rankings by GPA
- Course enrollment status
- Available seat tracking
- Exception handling demonstrations

## Project Contents

```
7 Java Classes:
├── Application.java ........................... Main executable (entry point)
├── StudentManagementSystem.java ............... Business logic (200+ lines)
├── Person.java ............................... Abstract base class
├── Student.java .............................. Extends Person
├── Course.java ............................... Course management
├── InvalidStudentException.java .............. Custom exception
└── DuplicateEnrollmentException.java ......... Custom exception

2 Configuration Files:
├── .project .................................. Eclipse project config
└── .classpath ................................ Eclipse classpath config

3 Documentation Files:
├── README.md ................................. Full documentation
├── ASSIGNMENT_SUMMARY.md ..................... Detailed summary
└── QUICKSTART.md ............................. This file
```

## Key Features Demonstrated

✓ **Inheritance**: Student extends Person  
✓ **Encapsulation**: Private fields with getters  
✓ **Polymorphism**: Abstract methods implemented  
✓ **Collections**: ArrayList, Comparator, Collections.sort()  
✓ **Exceptions**: Custom exceptions with validation  
✓ **500+ Lines**: Well-organized, professional code  

## Example Code Usage

```java
// Create a student
Student s = new Student("John Smith", "john@university.edu", 
                        "555-1234", "201501", "Computer Science");

// Add course grade
s.addCourseGrade("Programming", 92.5);  // GPA auto-calculates

// Create a course
Course c = new Course("CS101", "Intro to Programming", 
                      "Dr. Anderson", 30);

// Enroll student
c.enrollStudent(s);  // Validates and prevents duplicates
```

## System Features

### Student Management
- Create students with validation
- Track GPA automatically
- Add course grades (0-100)
- View student details

### Course Management
- Create courses with capacity
- Enroll students (prevents duplicates)
- Track available seats
- Remove students

### Reports
- Students sorted by GPA
- Students sorted by name
- Course enrollment statistics
- Available courses listing

### Validation & Exception Handling
- Email format validation
- Student ID format (6 digits)
- Grade range validation (0-100)
- Duplicate prevention
- Custom exception messages

## Expected Execution Time

**Less than 1 second** - Application completes quickly with full demonstration

## File Sizes

- Application.java: ~150 lines
- StudentManagementSystem.java: ~200 lines
- Student.java: ~120 lines
- Person.java: ~80 lines
- Course.java: ~100 lines
- Exceptions: ~15 lines each
- **Total: ~550 lines**

## Troubleshooting

### Problem: "Cannot find symbol"
**Solution**: Ensure all Java files are in the same package: `com.university.system`

### Problem: "Class not found"
**Solution**: Recompile all files using: `javac -d bin src/com/university/system/*.java`

### Problem: "Java not found in command line"
**Solution**: Add Java to PATH or use full path: `C:\Program Files\Java\jdk_version\bin\java`

### Problem: Eclipse won't recognize project
**Solution**: Delete Eclipse metadata and reimport:
```powershell
rm -Recurse .metadata
# Then File → Import → Existing Projects
```

## Next Steps

After understanding this project, you can:

1. **Extend It**:
   - Add file I/O for persistence
   - Create a GUI with Swing
   - Add more student attributes
   - Implement transcript generation

2. **Practice**:
   - Add unit tests with JUnit
   - Add more exception types
   - Implement search functionality
   - Add data export features

3. **Optimize**:
   - Add database connectivity
   - Improve search algorithms
   - Add multi-threading
   - Implement caching

## Support

**Documentation Files**:
- `README.md` - Complete project documentation
- `ASSIGNMENT_SUMMARY.md` - Detailed assignment review
- `QUICKSTART.md` - This file

**All files located in**: `C:\Users\Riaan\eclipse-workspace\StudentManagementSystem\`

---
**Status**: ✓ Ready to use  
**Tested**: ✓ Compiles and runs successfully  
**Eclipse Compatible**: ✓ Yes
