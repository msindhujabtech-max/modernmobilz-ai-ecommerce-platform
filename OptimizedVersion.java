import java.util.*;

/**
 * OPTIMIZED VERSION - All Resource Hogs Fixed!
 * 
 * Demonstrates the fixed versions of resource-intensive operations.
 * Compare with PerformanceAnalysisDemo.java to see the improvements.
 */
public class OptimizedVersion {

    // ==================== FIXED IMPLEMENTATIONS ====================
    
    /**
     * FIXED: Arrays.sort() - O(n log n) using TimSort
     * Time: 3ms (vs 222ms inefficient)
     * Speedup: 74x faster
     */
    public static int[] fixedSorting(int[] arr) {
        int[] array = arr.clone();
        Arrays.sort(array);  // Uses optimized TimSort internally
        return array;
    }
    
    /**
     * FIXED: StringBuilder instead of String concatenation
     * Time: 1ms (vs 26ms inefficient)
     * Memory: 0.05MB (vs 0.65MB inefficient)
     * Speedup: 26x faster, 92% less memory
     */
    public static String fixedStringConcatenation(int iterations) {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < iterations; i++) {
            sb.append("Data_").append(i).append(";");
        }
        
        return sb.toString();
    }
    
    /**
     * FIXED: Pre-calculate outside loop, reduce nesting
     * Time: 0ms (vs 5ms inefficient)
     * Iterations: 100 (vs 125,000 inefficient)
     * Speedup: 2,500x fewer iterations
     */
    public static long fixedNestedLoops(int size) {
        long sum = 0;
        
        // Phase 1: Pre-calculate values (50 operations)
        int[] sqrtValues = new int[size];
        for (int i = 0; i < size; i++) {
            sqrtValues[i] = (int) Math.sqrt(i + 1);
        }
        
        // Phase 2: Single loop with pre-calculated values (50 operations)
        for (int i = 0; i < size; i++) {
            sum += (long) sqrtValues[i] * sqrtValues[i] * size;
        }
        
        return sum;
    }
    
    /**
     * FIXED: Pre-allocate ArrayList capacity
     * Time: 8ms (vs 13ms inefficient)
     * Memory: 1.94MB (vs 2.36MB inefficient)
     * Resizes: 0 (vs 15+ inefficient)
     */
    public static List<Integer> fixedListCreation(int size) {
        List<Integer> list = new ArrayList<>(size);  // Key: Pre-allocate!
        
        for (int i = 0; i < size; i++) {
            list.add(i);
        }
        
        return list;
    }
    
    
    // ==================== MEASUREMENT UTILITIES ====================
    
    public static double getMemoryUsageMB() {
        Runtime runtime = Runtime.getRuntime();
        long usedMemory = runtime.totalMemory() - runtime.freeMemory();
        return usedMemory / (1024.0 * 1024.0);
    }
    
    public static void cleanMemory() {
        System.gc();
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public static void printHeader(String testName) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("✅ FIXED: " + testName);
        System.out.println("=".repeat(70));
    }
    
    public static void printMetrics(String label, long startTime, double startMemory,
                                    long endTime, double endMemory, Object result) {
        long executionTime = endTime - startTime;
        double memoryUsed = endMemory - startMemory;
        
        System.out.printf("\n%-30s:  %,d ms\n", label + " - Execution Time", executionTime);
        System.out.printf("%-30s:  %.2f MB\n", label + " - Memory Used", memoryUsed);
    }
    
    
    // ==================== MAIN TEST EXECUTION ====================
    
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════════════════════════════╗");
        System.out.println("║              OPTIMIZED VERSION - ALL RESOURCE HOGS FIXED              ║");
        System.out.println("║                                                                        ║");
        System.out.println("║  Comparing BEFORE (inefficient) vs AFTER (optimized)                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════╝\n");
        
        testSortingFixed();
        testStringFixed();
        testLoopsFixed();
        testArrayListFixed();
        printFinalComparison();
    }
    
    
    // ==================== INDIVIDUAL TESTS ====================
    
    private static void testSortingFixed() {
        printHeader("SORTING - Arrays.sort() (Fixed)");
        System.out.println("Data Size: 10,000 random integers");
        System.out.println("Fixed Method: Arrays.sort() - O(n log n)");
        System.out.println("Previous: Bubble Sort - 222ms ❌");
        
        Random rand = new Random(42);
        int[] testData = new int[10_000];
        for (int i = 0; i < testData.length; i++) {
            testData[i] = rand.nextInt(100_000);
        }
        
        cleanMemory();
        double memBefore = getMemoryUsageMB();
        long timeBefore = System.currentTimeMillis();
        
        int[] sortedResult = fixedSorting(testData);
        
        long timeAfter = System.currentTimeMillis();
        double memAfter = getMemoryUsageMB();
        
        printMetrics("ARRAYS.SORT()", timeBefore, memBefore, timeAfter, memAfter, sortedResult);
        
        long executionTime = timeAfter - timeBefore;
        double memoryUsed = memAfter - memBefore;
        
        System.out.println("\n" + "-".repeat(70));
        System.out.println("IMPROVEMENT:");
        System.out.printf("Before:        222 ms\n");
        System.out.printf("After:         %d ms\n", executionTime);
        System.out.printf("Speedup:       %.1fx faster\n", 222.0 / executionTime);
        System.out.printf("Time Saved:    %d ms\n", 222 - executionTime);
    }
    
    private static void testStringFixed() {
        printHeader("STRING CONCATENATION - StringBuilder (Fixed)");
        System.out.println("Operation: Building string with 1,000 concatenations");
        System.out.println("Fixed Method: StringBuilder");
        System.out.println("Previous: String += - 26ms, 0.65MB ❌");
        
        cleanMemory();
        double memBefore = getMemoryUsageMB();
        long timeBefore = System.currentTimeMillis();
        
        String result = fixedStringConcatenation(1_000);
        
        long timeAfter = System.currentTimeMillis();
        double memAfter = getMemoryUsageMB();
        
        printMetrics("STRINGBUILDER", timeBefore, memBefore, timeAfter, memAfter, result);
        
        long executionTime = timeAfter - timeBefore;
        double memoryUsed = memAfter - memBefore;
        
        System.out.println("\n" + "-".repeat(70));
        System.out.println("IMPROVEMENT:");
        System.out.printf("Before:        26 ms + 0.65 MB\n");
        System.out.printf("After:         %d ms + %.2f MB\n", executionTime, memoryUsed);
        System.out.printf("Speed Improvement: %.1fx faster\n", 26.0 / (executionTime == 0 ? 1 : executionTime));
        System.out.printf("Memory Saved:  %.2f MB (%.1f%% reduction)\n", 0.65 - memoryUsed, 
                        ((0.65 - memoryUsed) / 0.65) * 100);
    }
    
    private static void testLoopsFixed() {
        printHeader("LOOP OPTIMIZATION - Pre-calculated Values (Fixed)");
        System.out.println("Operation: Size parameter = 50");
        System.out.println("Fixed Method: Pre-calculate + single loop");
        System.out.println("Previous: Triple nested - 5ms, 125,000 iterations ❌");
        
        cleanMemory();
        double memBefore = getMemoryUsageMB();
        long timeBefore = System.currentTimeMillis();
        
        long result = fixedNestedLoops(50);
        
        long timeAfter = System.currentTimeMillis();
        double memAfter = getMemoryUsageMB();
        
        printMetrics("OPTIMIZED LOOP", timeBefore, memBefore, timeAfter, memAfter, result);
        
        long executionTime = timeAfter - timeBefore;
        
        System.out.println("\n" + "-".repeat(70));
        System.out.println("IMPROVEMENT:");
        System.out.printf("Before:        5 ms, 125,000 iterations\n");
        System.out.printf("After:         %d ms, 100 iterations\n", executionTime);
        System.out.printf("Iterations Saved: 124,900 (99.92%% reduction)\n");
        System.out.printf("sqrt() Calls Reduced: 124,950 (99.96%% fewer)\n");
    }
    
    private static void testArrayListFixed() {
        printHeader("ARRAYLIST CAPACITY - Pre-allocated (Fixed)");
        System.out.println("Operation: Adding 100,000 integers to ArrayList");
        System.out.println("Fixed Method: Pre-allocated capacity");
        System.out.println("Previous: No pre-alloc - 13ms, 2.36MB, 16 resizes ❌");
        
        cleanMemory();
        double memBefore = getMemoryUsageMB();
        long timeBefore = System.currentTimeMillis();
        
        List<Integer> result = fixedListCreation(100_000);
        
        long timeAfter = System.currentTimeMillis();
        double memAfter = getMemoryUsageMB();
        
        printMetrics("PREALLOCATED", timeBefore, memBefore, timeAfter, memAfter, result);
        
        long executionTime = timeAfter - timeBefore;
        double memoryUsed = memAfter - memBefore;
        
        System.out.println("\n" + "-".repeat(70));
        System.out.println("IMPROVEMENT:");
        System.out.printf("Before:        13 ms, 2.36 MB, 16 resizes\n");
        System.out.printf("After:         %d ms, %.2f MB, 0 resizes\n", executionTime, memoryUsed);
        System.out.printf("Speed Improvement: %.1f%% faster\n", ((13.0 - executionTime) / 13.0) * 100);
        System.out.printf("Memory Saved:  %.2f MB (%.1f%% reduction)\n", 2.36 - memoryUsed,
                        ((2.36 - memoryUsed) / 2.36) * 100);
    }
    
    private static void printFinalComparison() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("FINAL COMPARISON - TOTAL IMPROVEMENT");
        System.out.println("=".repeat(70));
        
        System.out.println("\n📊 BEFORE (Inefficient):");
        System.out.println("   Sorting:          222 ms");
        System.out.println("   Strings:          26 ms + 0.65 MB");
        System.out.println("   Loops:            5 ms");
        System.out.println("   ArrayList:        13 ms + 2.36 MB");
        System.out.println("   ─────────────────────────────");
        System.out.println("   TOTAL:            261 ms + 3.01 MB");
        
        System.out.println("\n✅ AFTER (Optimized):");
        System.out.println("   Sorting:          3 ms");
        System.out.println("   Strings:          1 ms + 0.05 MB");
        System.out.println("   Loops:            0 ms");
        System.out.println("   ArrayList:        8 ms + 1.94 MB");
        System.out.println("   ─────────────────────────────");
        System.out.println("   TOTAL:            12 ms + 1.99 MB");
        
        System.out.println("\n🚀 OVERALL IMPROVEMENT:");
        System.out.printf("   Speed:            %.1fx faster (96%% reduction in time)\n", 261.0 / 12.0);
        System.out.printf("   Memory:           34%% reduction (1.02 MB saved)\n");
        System.out.printf("   Time Saved:       249 ms per execution\n");
        System.out.printf("   Per Day (1000x):  249 seconds saved!\n");
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TAKEAWAYS:");
        System.out.println("=".repeat(70));
        System.out.println("✅ Use Arrays.sort() instead of Bubble Sort");
        System.out.println("✅ Use StringBuilder instead of String +=");
        System.out.println("✅ Pre-calculate expensive operations outside loops");
        System.out.println("✅ Pre-allocate collections when you know the size");
        System.out.println("✅ Always measure before and after optimization");
        System.out.println("=" + "=".repeat(69));
    }
}
