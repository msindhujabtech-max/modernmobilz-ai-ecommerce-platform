import java.io.*;
import java.util.*;

/**
 * EMPLOYEE MANAGEMENT SYSTEM - INTENTIONALLY PROBLEMATIC CODE
 * 
 * Purpose: Code Review and Static Analysis Practice
 * 
 * This application reads employee records from a CSV file with the following
 * intentional issues for demonstration and learning:
 * 
 * 1. ArrayIndexOutOfBoundsException
 * 2. Resource Leak (File handles not closed)
 * 3. No Input Validation
 * 4. No Error Handling
 * 5. No Null Checks
 * 
 * Sample CSV Format:
 * ==================
 * 101,John Doe,30
 * 102,Jane Smith,28
 * 103,Bob Johnson,35
 * 
 * WARNING: This code will crash on invalid input!
 */
public class EmployeeManagementSystem {
    
    private List<Employee> employees;
    
    /**
     * Constructor - Initialize employee list
     */
    public EmployeeManagementSystem() {
        this.employees = new ArrayList<>();
    }
    
    
    /**
     * PROBLEMATIC METHOD: Read employee records from CSV file
     * 
     * Contains all 5 intentional issues:
     * - ArrayIndexOutOfBoundsException: Direct array access without length check
     * - Resource Leak: File handles not closed
     * - No Input Validation: Assumes correct CSV format
     * - No Error Handling: No try-catch blocks
     * - No Null Checks: No validation before array access
     */
    public void readEmployeesFromCSV(String filename) {
        
        // ⚠️ ISSUE #2: RESOURCE LEAK
        // FileReader and BufferedReader are opened but NEVER closed
        // If method is called multiple times or with large files, 
        // file handles will be exhausted
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);
        
        String line;
        int lineNumber = 0;
        
        // ⚠️ ISSUE #4: NO ERROR HANDLING
        // No try-catch block for IOException, if file doesn't exist or is unreadable,
        // IOException will crash the application
        while ((line = br.readLine()) != null) {
            lineNumber++;
            
            // Skip empty lines (no validation)
            if (line.trim().isEmpty()) {
                continue;
            }
            
            // ⚠️ ISSUE #5: NO NULL CHECKS
            // No check whether 'line' is null before calling split()
            // Although readLine() rarely returns null in this context,
            // this is a common anti-pattern
            
            // Parse CSV: "EmpID,Name,Age"
            String[] fields = line.split(",");
            
            // ⚠️ ISSUE #3: NO INPUT VALIDATION
            // No validation that the line contains exactly 3 fields
            // If CSV is malformed and has fewer fields, will crash on array access
            
            // ⚠️ ISSUE #1: ARRAY INDEX OUT OF BOUNDS
            // Direct access to array indices without checking array length
            // If line has fewer than 3 fields:
            //   - fields[0] might exist but fields[1] or fields[2] might not
            //   - Will throw ArrayIndexOutOfBoundsException at runtime
            
            String empIdStr = fields[0].trim();      // Could crash if fields.length < 1
            String name = fields[1].trim();          // Could crash if fields.length < 2
            String ageStr = fields[2].trim();        // Could crash if fields.length < 3
            
            // ⚠️ ISSUE #4: NO ERROR HANDLING
            // No try-catch for NumberFormatException
            // If ageStr is not a valid integer, this will crash
            int age = Integer.parseInt(ageStr);
            
            // ⚠️ ISSUE #4: NO ERROR HANDLING
            // No try-catch for NumberFormatException
            // If empIdStr is not a valid integer, this will crash
            int empId = Integer.parseInt(empIdStr);
            
            // ⚠️ ISSUE #3: NO INPUT VALIDATION
            // No validation that age or empId are in valid ranges
            // Negative ages, invalid IDs are accepted without question
            
            // ⚠️ ISSUE #5: NO NULL CHECKS
            // No check if name is null or empty before creating Employee
            Employee employee = new Employee(empId, name, age);
            employees.add(employee);
            
            System.out.println("Loaded: " + employee);
        }
        
        // ⚠️ ISSUE #2: RESOURCE LEAK - CONFIRMED
        // FileReader 'fr' is NEVER closed
        // BufferedReader 'br' is NEVER closed
        // Even if we reach this line, resources remain open
        // In production, this causes file handle exhaustion after ~1000 calls
        
        System.out.println("Processed " + lineNumber + " lines");
    }
    
    
    /**
     * Display all loaded employee records
     */
    public void displayEmployees() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("EMPLOYEE RECORDS");
        System.out.println("=".repeat(60));
        
        if (employees.isEmpty()) {
            System.out.println("No employees loaded.");
            return;
        }
        
        System.out.printf("%-10s %-20s %-10s\n", "EMP ID", "NAME", "AGE");
        System.out.println("-".repeat(60));
        
        for (Employee emp : employees) {
            System.out.printf("%-10d %-20s %-10d\n", emp.empId, emp.name, emp.age);
        }
        
        System.out.println("=".repeat(60));
        System.out.println("Total Employees: " + employees.size());
    }
    
    
    /**
     * Simple Employee class
     */
    static class Employee {
        int empId;
        String name;
        int age;
        
        public Employee(int empId, String name, int age) {
            this.empId = empId;
            this.name = name;
            this.age = age;
        }
        
        @Override
        public String toString() {
            return "Employee{" +
                    "empId=" + empId +
                    ", name='" + name + '\'' +
                    ", age=" + age +
                    '}';
        }
    }
    
    
    /**
     * Main method - Entry point
     * 
     * Usage: java EmployeeManagementSystem employees.csv
     */
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║    EMPLOYEE MANAGEMENT SYSTEM - PROBLEMATIC CODE               ║");
        System.out.println("║    (For Code Review and Static Analysis Practice)             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
        
        // Create sample CSV file for testing
        String csvFilename = "employees.csv";
        createSampleCSV(csvFilename);
        
        // Initialize system
        EmployeeManagementSystem system = new EmployeeManagementSystem();
        
        try {
            // Load employees from CSV
            System.out.println("Reading employees from: " + csvFilename);
            system.readEmployeesFromCSV(csvFilename);
            
            // Display employees
            system.displayEmployees();
            
        } catch (Exception e) {
            // ⚠️ ISSUE #4: INADEQUATE ERROR HANDLING
            // Only catching generic Exception, specific errors not handled properly
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    
    /**
     * Helper method to create sample CSV file with test data
     */
    private static void createSampleCSV(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Valid records
            writer.println("101,John Doe,30");
            writer.println("102,Jane Smith,28");
            writer.println("103,Bob Johnson,35");
            
            // ⚠️ Malformed records (will cause issues at runtime):
            // Uncomment to test error handling (but it won't work!):
            
            // writer.println("104,Charlie Brown");          // Missing age → ArrayIndexOutOfBoundsException
            // writer.println("105,David Lee,invalid");      // Invalid age → NumberFormatException
            // writer.println("abc,Eve Wilson,25");          // Invalid ID → NumberFormatException
            
            System.out.println("✓ Sample CSV created: " + filename + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
