import java.util.*;
import java.io.*;

/**
 * SINGLE PROBLEMATIC CODE - REAL BUG (Not Performance Related)
 * 
 * Issue: Processing user data from a file
 * Problems:
 * 1. No null checking - will throw NullPointerException
 * 2. File handle leak - FileReader never closed
 * 3. Logic error - incorrect data parsing
 * 4. No error handling - exceptions not caught
 */
public class ProblemFixedCode {
    
    /**
     * FIXED METHOD: Read and process user data from file
     * 
     * Fixes Applied:
     * ✓ Uses try-with-resources to automatically close FileReader and BufferedReader
     * ✓ Validates that each line has 3 fields before accessing
     * ✓ Adds null checks and trims whitespace
     * ✓ Handles NumberFormatException for invalid age values
     * ✓ Skips invalid lines instead of crashing
     * ✓ Provides detailed error logging
     */
    public List<User> readAndProcessUsers(String filename) throws IOException {
        List<User> users = new ArrayList<>();
        
        // FIX 1: Use try-with-resources to automatically close resources
        // This ensures FileReader and BufferedReader are closed even if exception occurs
        try (FileReader fr = new FileReader(filename);
             BufferedReader br = new BufferedReader(fr)) {
            
            String line;
            int lineNumber = 0;
            
            while ((line = br.readLine()) != null) {
                lineNumber++;
                
                // FIX 2: Null check for line (redundant but defensive)
                if (line == null || line.trim().isEmpty()) {
                    System.out.println("⚠ Line " + lineNumber + ": Empty line skipped");
                    continue;
                }
                
                try {
                    // Parse line: "name,email,age"
                    String[] parts = line.split(",");
                    
                    // FIX 3: Validate that array has exactly 3 elements
                    if (parts.length != 3) {
                        System.out.println("⚠ Line " + lineNumber + ": Invalid format (expected 3 fields, got " + 
                                         parts.length + "). Skipping: " + line);
                        continue;
                    }
                    
                    // FIX 4: Trim whitespace from parsed values
                    String name = parts[0].trim();
                    String email = parts[1].trim();
                    String ageStr = parts[2].trim();
                    
                    // FIX 5: Validate that fields are not empty
                    if (name.isEmpty() || email.isEmpty() || ageStr.isEmpty()) {
                        System.out.println("⚠ Line " + lineNumber + ": Empty field found. Skipping: " + line);
                        continue;
                    }
                    
                    // FIX 6: Wrap parseInt in try-catch to handle NumberFormatException
                    int age;
                    try {
                        age = Integer.parseInt(ageStr);
                    } catch (NumberFormatException e) {
                        System.out.println("⚠ Line " + lineNumber + ": Invalid age value '" + ageStr + 
                                         "' is not a number. Skipping: " + line);
                        continue;
                    }
                    
                    // FIX 7: Validate age is reasonable
                    if (age < 0 || age > 150) {
                        System.out.println("⚠ Line " + lineNumber + ": Age " + age + 
                                         " is out of valid range (0-150). Skipping: " + line);
                        continue;
                    }
                    
                    // Create User and add to list
                    User user = new User(name, email, age);
                    users.add(user);
                    System.out.println("✓ Line " + lineNumber + ": User added - " + user);
                    
                } catch (Exception e) {
                    // FIX 8: Catch any unexpected exceptions and log them
                    System.out.println("❌ Line " + lineNumber + ": Unexpected error: " + e.getMessage() + 
                                     ". Skipping: " + line);
                }
            }
        }
        // FIX 1 COMPLETE: Resources automatically closed here
        
        System.out.println("\n✅ Successfully processed file. Total users loaded: " + users.size());
        return users;
    }
    
    
    // Helper class
    static class User {
        private String name;
        private String email;
        private int age;
        
        public User(String name, String email, int age) {
            this.name = name;
            this.email = email;
            this.age = age;
        }
        
        @Override
        public String toString() {
            return "User{" +
                    "name='" + name + '\'' +
                    ", email='" + email + '\'' +
                    ", age=" + age +
                    '}';
        }
    }
    
    
    // Main to demonstrate the bug
    public static void main(String[] args) {
        // Create test file with sample data
        String testFile = "users.txt";
        
        // Create test data
        try (PrintWriter pw = new PrintWriter(new FileWriter(testFile))) {
            pw.println("John Doe,john@example.com,30");
            pw.println("Jane Smith,jane@example.com,25");
            pw.println("Bob Johnson,bob@example.com,35");
            pw.println("Bob,bob@example.com");  // ❌ MISSING AGE FIELD
            pw.println("Alice,alice@example.com,invalid");  // ❌ INVALID AGE (not a number)
            pw.println("Charlie,charlie@example.com,999");  // ❌ AGE OUT OF RANGE
            pw.println("   ,dave@example.com,28");  // ❌ EMPTY NAME
            System.out.println("✓ Test file created: " + testFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        // Try to read the file
        ProblematicCode processor = new ProblematicCode();
        try {
            System.out.println("\nAttempting to read users...");
            List<User> users = processor.readAndProcessUsers(testFile);
            System.out.println("Users read: " + users.size());
            for (User user : users) {
                System.out.println("  " + user);
            }
        } catch (Exception e) {
            System.out.println("❌ ERROR: " + e.getClass().getSimpleName());
            System.out.println("   Message: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
