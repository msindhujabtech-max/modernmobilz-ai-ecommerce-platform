import java.util.*;
import java.io.*;
import java.sql.Connection;
import java.time.LocalDateTime;

/**
 * PROBLEMATIC REAL-WORLD JAVA APPLICATION
 * 
 * This demonstrates common issues found in production code:
 * 1. N+1 Query Problem (database anti-pattern)
 * 2. Inefficient string operations
 * 3. Poor memory management (resource leaks)
 * 4. Nested loops with expensive operations
 * 5. Excessive object creation
 * 6. Missing null checks
 * 7. Inefficient file I/O
 * 8. Blocking threads
 * 9. Unoptimized data structures
 * 10. Memory leaks in caching
 */
public class ProblematicJavaCode {

    // ==================== ISSUE #1: N+1 QUERY PROBLEM ====================
    
    /**
     * PROBLEM: Fetches users, then queries database for each user's orders
     * This causes: 1 query for users + n queries for orders = n+1 queries total!
     * For 1,000 users: 1,001 database queries instead of 1-2 JOIN queries
     * Impact: Database overload, network congestion, slow response time
     */
    public List<UserWithOrders> getUsersWithOrders() {
        List<UserWithOrders> result = new ArrayList<>();
        
        // Query 1: Get all users
        List<User> users = queryDatabase("SELECT * FROM users");
        
        // Queries 2-n: For each user, query their orders
        for (User user : users) {
            // PROBLEM: This query runs for EVERY user!
            // In reality this would query orders from database
            List<Order> orders = new ArrayList<>();  // Simulated orders
            
            result.add(new UserWithOrders(user, orders));
        }
        
        return result;
    }
    
    /**
     * BETTER: Use JOIN to get all data in one query
     * Instead of n+1 queries, use 1 smart query
     */
    public List<UserWithOrders> getUsersWithOrdersOptimized() {
        // Single query with JOIN
        List<UserWithOrders> result = queryDatabaseForJoin(
            "SELECT u.*, o.* FROM users u LEFT JOIN orders o ON u.id = o.user_id"
        );
        return result;
    }
    
    
    // ==================== ISSUE #2: INEFFICIENT FILE READING ====================
    
    /**
     * PROBLEM: Reading file line-by-line without buffering
     * Causes: Excessive disk I/O, poor performance
     * Impact: 10x slower than buffered reading
     */
    public List<String> readFileInefficientMethod(String filename) throws IOException {
        List<String> lines = new ArrayList<>();
        FileReader fr = new FileReader(filename);
        
        // PROBLEM: Reading character by character, very slow
        StringBuilder sb = new StringBuilder();
        int character;
        while ((character = fr.read()) != -1) {
            if (character == '\n') {
                lines.add(sb.toString());
                sb = new StringBuilder();  // Creates new object every line!
            } else {
                sb.append((char) character);
            }
        }
        
        // MEMORY LEAK: FileReader never closed!
        return lines;
    }
    
    /**
     * BETTER: Use BufferedReader
     * Impact: 10x faster, proper resource management
     */
    public List<String> readFileEfficientMethod(String filename) throws IOException {
        List<String> lines = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        }  // Auto-closes resources
        
        return lines;
    }
    
    
    // ==================== ISSUE #3: STRING CONCATENATION IN LOOP ====================
    
    /**
     * PROBLEM: Building large strings with += in loop
     * Creates: 10,000+ temporary String objects
     * Memory: 1000+ MB wasted
     * Time: 30+ seconds for 10,000 items
     */
    public String buildReportInefficientMethod(List<Item> items) {
        String report = "";
        
        // PROBLEM: Creates new String object for each concatenation!
        for (Item item : items) {
            report += "Item: " + item.getName() + 
                     ", Price: " + item.getPrice() + 
                     ", Stock: " + item.getStock() + "\n";
        }
        
        return report;
    }
    
    /**
     * BETTER: Use StringBuilder
     * Impact: 100x faster, minimal memory usage
     */
    public String buildReportEfficientMethod(List<Item> items) {
        StringBuilder report = new StringBuilder();
        
        for (Item item : items) {
            report.append("Item: ").append(item.getName())
                  .append(", Price: ").append(item.getPrice())
                  .append(", Stock: ").append(item.getStock())
                  .append("\n");
        }
        
        return report.toString();
    }
    
    
    // ==================== ISSUE #4: NESTED LOOPS WITH EXPENSIVE OPERATIONS ====================
    
    /**
     * PROBLEM: Triple nested loop with expensive Math.sqrt() calls
     * Iterations: 1,000,000 (100 * 100 * 100)
     * sqrt() calls: 1,000,000 times (very expensive!)
     * Time: 10+ seconds
     */
    public double calculateDistancesInefficientMethod(List<Point> points) {
        double totalDistance = 0;
        int size = points.size();
        
        // PROBLEM: O(n³) with expensive calculations
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                for (int k = 0; k < size; k++) {
                    Point p1 = points.get(i);
                    Point p2 = points.get(j);
                    
                    // EXPENSIVE: Math.sqrt() is slow!
                    double distance = Math.sqrt(
                        Math.pow(p1.x - p2.x, 2) + 
                        Math.pow(p1.y - p2.y, 2)
                    );
                    
                    totalDistance += distance * Math.sin(k);  // Extra calculation
                }
            }
        }
        
        return totalDistance;
    }
    
    /**
     * BETTER: Pre-calculate and reduce complexity
     * Impact: 1000x faster
     */
    public double calculateDistancesEfficientMethod(List<Point> points) {
        double totalDistance = 0;
        
        // Pre-calculate distances
        Map<String, Double> distanceCache = new HashMap<>();
        for (int i = 0; i < points.size(); i++) {
            for (int j = i + 1; j < points.size(); j++) {
                Point p1 = points.get(i);
                Point p2 = points.get(j);
                
                double dx = p1.x - p2.x;
                double dy = p1.y - p2.y;
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                distanceCache.put(i + "," + j, distance);
            }
        }
        
        // Use pre-calculated values
        for (Double distance : distanceCache.values()) {
            totalDistance += distance;
        }
        
        return totalDistance;
    }
    
    
    // ==================== ISSUE #5: EXCESSIVE OBJECT CREATION ====================
    
    /**
     * PROBLEM: Creating too many temporary objects
     * Each call: 10,000 String objects created, then discarded
     * Memory: Garbage collection pressure
     */
    public void processDataInefficientMethod(int[] data) {
        for (int value : data) {
            // PROBLEM: Creates String objects each iteration
            String s = String.valueOf(value);
            int i = value;
            boolean b = value > 0;
            
            // Use them
            System.out.println(s + ":" + i + ":" + b);
            
            // String objects discarded - creates garbage collection pressure
        }
    }
    
    /**
     * BETTER: Reuse objects, avoid boxing
     */
    public void processDataEfficientMethod(int[] data) {
        StringBuilder sb = new StringBuilder();
        
        for (int value : data) {
            // Reuse StringBuilder instead of creating Strings
            sb.setLength(0);  // Clear instead of creating new
            sb.append(value).append(":").append(value).append(":").append(value > 0);
            
            System.out.println(sb);
        }
    }
    
    
    // ==================== ISSUE #6: INFINITE LOOP / BLOCKING ====================
    
    /**
     * PROBLEM: Blocking operation that never times out
     * If server doesn't respond, thread hangs forever
     * Can cause: Thread pool exhaustion, application freeze
     */
    public String fetchDataBlockingMethod(String url) {
        try {
            // PROBLEM: No timeout! Could hang forever
            java.net.URL urlObj = new java.net.URL(url);
            java.net.URLConnection conn = urlObj.openConnection();
            
            // Waits indefinitely if server doesn't respond
            java.io.BufferedReader br = new java.io.BufferedReader(
                new java.io.InputStreamReader(conn.getInputStream())
            );
            
            String line;
            String result = "";
            while ((line = br.readLine()) != null) {
                result += line;  // Also inefficient string concat!
            }
            
            // MEMORY LEAK: br never closed
            return result;
            
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * BETTER: Add timeout and proper resource management
     */
    public String fetchDataWithTimeoutMethod(String url) {
        try {
            java.net.URL urlObj = new java.net.URL(url);
            java.net.URLConnection conn = urlObj.openConnection();
            
            // Set timeout (e.g., 5 seconds)
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            
            try (java.io.BufferedReader br = new java.io.BufferedReader(
                    new java.io.InputStreamReader(conn.getInputStream()))) {
                
                StringBuilder result = new StringBuilder();  // Use StringBuilder
                String line;
                while ((line = br.readLine()) != null) {
                    result.append(line);
                }
                
                return result.toString();
            }  // Auto-closes
            
        } catch (java.net.SocketTimeoutException e) {
            System.out.println("Request timeout!");
            return null;
        } catch (Exception e) {
            return null;
        }
    }
    
    
    // ==================== ISSUE #7: MEMORY LEAK IN CACHING ====================
    
    /**
     * PROBLEM: Unbounded cache that grows indefinitely
     * If users keep adding, memory grows forever
     * Can cause: OutOfMemoryError, application crash
     */
    static class BadCacheExample {
        private static Map<String, byte[]> cache = new HashMap<>();
        
        public static void addToCache(String key, byte[] data) {
            // PROBLEM: Cache never clears! Unbounded growth
            cache.put(key, data);  // 1MB object added
        }
        
        // If called 10,000 times with 1MB data: 10GB memory leak!
    }
    
    /**
     * BETTER: Use bounded cache with eviction policy
     */
    static class GoodCacheExample {
        private static final int MAX_CACHE_SIZE = 1000;
        private static Map<String, byte[]> cache = new LinkedHashMap<String, byte[]>(MAX_CACHE_SIZE, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry eldest) {
                return size() > MAX_CACHE_SIZE;  // Evict oldest entries
            }
        };
        
        public static void addToCache(String key, byte[] data) {
            if (cache.size() >= MAX_CACHE_SIZE) {
                cache.remove(cache.keySet().iterator().next());  // Evict oldest
            }
            cache.put(key, data);
        }
    }
    
    
    // ==================== ISSUE #8: NULL POINTER EXCEPTIONS ====================
    
    /**
     * PROBLEM: Not checking for null values
     * Causes: NullPointerException crashes at runtime
     */
    public void processUserDataUnsafeMethod(User user) {
        // PROBLEM: No null check!
        String email = user.getEmail();  // Could be null
        String domain = email.substring(email.indexOf("@") + 1);  // Crash if null!
        
        System.out.println("Domain: " + domain);
    }
    
    /**
     * BETTER: Check for null
     */
    public void processUserDataSafeMethod(User user) {
        if (user == null) return;
        
        String email = user.getEmail();
        if (email == null || !email.contains("@")) {
            System.out.println("Invalid email");
            return;
        }
        
        String domain = email.substring(email.indexOf("@") + 1);
        System.out.println("Domain: " + domain);
    }
    
    
    // ==================== ISSUE #9: INEFFICIENT DATA STRUCTURE ====================
    
    /**
     * PROBLEM: Using ArrayList for frequent searches
     * Search in ArrayList: O(n) - linear search
     * For 100,000 items: 50,000 comparisons average
     */
    public boolean findUserInListMethod(String userId, List<User> users) {
        // PROBLEM: O(n) search for each call!
        for (User user : users) {
            if (user.getId().equals(userId)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * BETTER: Use Set or Map
     * Search in Set/Map: O(1) - constant time
     */
    public boolean findUserInSetMethod(String userId, Set<String> userIds) {
        // O(1) search!
        return userIds.contains(userId);
    }
    
    
    // ==================== ISSUE #10: SYNCHRONIZATION PROBLEMS ====================
    
    /**
     * PROBLEM: Unnecessary synchronization causing bottleneck
     * Every method call blocks others - single threaded!
     */
    static class BadConcurrency {
        private List<String> list = new ArrayList<>();
        
        public synchronized void addItem(String item) {  // PROBLEM: Synchronized!
            list.add(item);
        }
        
        public synchronized String getItem(int index) {  // PROBLEM: Synchronized!
            return list.get(index);
        }
        
        // If multiple threads try to access: only one at a time!
        // Application becomes single-threaded
    }
    
    /**
     * BETTER: Use CopyOnWriteArrayList or fine-grained locking
     */
    static class GoodConcurrency {
        private java.util.concurrent.CopyOnWriteArrayList<String> list = 
            new java.util.concurrent.CopyOnWriteArrayList<>();
        
        public void addItem(String item) {  // No synchronization needed
            list.add(item);  // Thread-safe internally
        }
        
        public String getItem(int index) {  // No synchronization needed
            return list.get(index);  // Thread-safe internally
        }
        
        // Multiple threads can read simultaneously!
    }
    
    
    // ==================== HELPER CLASSES ====================
    
    static class User {
        private String id;
        private String email;
        
        public String getId() { return id; }
        public String getEmail() { return email; }
    }
    
    static class UserWithOrders {
        private User user;
        private List<Order> orders;
        
        public UserWithOrders(User user, List<Order> orders) {
            this.user = user;
            this.orders = orders;
        }
    }
    
    static class Order {
        private String id;
        private double amount;
    }
    
    static class Item {
        private String name;
        private double price;
        private int stock;
        
        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getStock() { return stock; }
    }
    
    static class Point {
        double x, y;
        public Point(double x, double y) { this.x = x; this.y = y; }
    }
    
    
    // ==================== SIMULATION HELPERS ====================
    
    private List<User> queryDatabase(String query) {
        // Simulates database query
        try { Thread.sleep(10); } catch (InterruptedException e) {}
        return new ArrayList<>();
    }
    
    private List<UserWithOrders> queryDatabaseForJoin(String query) {
        // Simulates single database query with JOIN
        try { Thread.sleep(10); } catch (InterruptedException e) {}
        return new ArrayList<>();
    }
    
    
    // ==================== MAIN DEMONSTRATION ====================
    
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║           PROBLEMATIC JAVA CODE - REAL-WORLD ISSUES                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝\n");
        
        demonstrateIssues();
    }
    
    private static void demonstrateIssues() {
        System.out.println("10 CRITICAL ISSUES FOUND IN PRODUCTION CODE:\n");
        
        System.out.println("🔴 ISSUE #1: N+1 QUERY PROBLEM");
        System.out.println("   Problem:   1 query for users + n queries for each user's orders");
        System.out.println("   Example:   1,000 users = 1,001 database queries!");
        System.out.println("   Impact:    Database overload, slow response");
        System.out.println("   Solution:  Use JOIN query (1-2 queries total)\n");
        
        System.out.println("🔴 ISSUE #2: INEFFICIENT FILE READING");
        System.out.println("   Problem:   Reading file character-by-character");
        System.out.println("   Impact:    10x slower than buffered reading");
        System.out.println("   Risk:      Memory leak (file never closed)");
        System.out.println("   Solution:  Use BufferedReader with try-with-resources\n");
        
        System.out.println("🔴 ISSUE #3: STRING CONCATENATION IN LOOP");
        System.out.println("   Problem:   Using += in loop creates 1000+ String objects");
        System.out.println("   Impact:    30+ seconds for 10,000 items");
        System.out.println("   Memory:    1000+ MB wasted");
        System.out.println("   Solution:  Use StringBuilder\n");
        
        System.out.println("🔴 ISSUE #4: NESTED LOOPS WITH EXPENSIVE OPS");
        System.out.println("   Problem:   Triple nested loop + expensive Math.sqrt()");
        System.out.println("   Impact:    1,000,000 sqrt() calls");
        System.out.println("   Time:      10+ seconds");
        System.out.println("   Solution:  Pre-calculate, reduce complexity\n");
        
        System.out.println("🔴 ISSUE #5: EXCESSIVE OBJECT CREATION");
        System.out.println("   Problem:   Creating unnecessary temporary objects");
        System.out.println("   Impact:    Garbage collection pressure");
        System.out.println("   Result:    Application slowdown");
        System.out.println("   Solution:  Reuse objects, avoid boxing\n");
        
        System.out.println("🔴 ISSUE #6: BLOCKING WITHOUT TIMEOUT");
        System.out.println("   Problem:   Network calls without timeout");
        System.out.println("   Risk:      Thread hangs forever if server doesn't respond");
        System.out.println("   Impact:    Thread pool exhaustion");
        System.out.println("   Solution:  Set connection/read timeouts\n");
        
        System.out.println("🔴 ISSUE #7: MEMORY LEAK - UNBOUNDED CACHE");
        System.out.println("   Problem:   Cache grows indefinitely");
        System.out.println("   Risk:      OutOfMemoryError after days/weeks");
        System.out.println("   Impact:    Application crash");
        System.out.println("   Solution:  Use bounded cache with eviction policy\n");
        
        System.out.println("🔴 ISSUE #8: NULL POINTER EXCEPTIONS");
        System.out.println("   Problem:   Not checking for null values");
        System.out.println("   Risk:      Runtime crashes");
        System.out.println("   Impact:    Poor user experience");
        System.out.println("   Solution:  Check null, use Optional\n");
        
        System.out.println("🔴 ISSUE #9: WRONG DATA STRUCTURE");
        System.out.println("   Problem:   Using ArrayList for frequent searches");
        System.out.println("   Impact:    O(n) lookup = 50,000 comparisons for 100K items");
        System.out.println("   Solution:  Use Set or Map for O(1) lookup\n");
        
        System.out.println("🔴 ISSUE #10: OVER-SYNCHRONIZATION");
        System.out.println("   Problem:   Unnecessary synchronized methods");
        System.out.println("   Impact:    Single-threaded application (bottleneck)");
        System.out.println("   Solution:  Use concurrent collections\n");
        
        System.out.println("╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║  Impact Summary:  Performance degradation, crashes, hangs, leaks   ║");
        System.out.println("║  Solutions:       See optimized methods in each section            ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝\n");
    }
}
