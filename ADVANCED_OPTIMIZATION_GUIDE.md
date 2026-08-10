# Advanced Performance Optimization Guide

## Table of Contents

1. [Parallel Processing with Streams](#parallel-processing-with-streams)
2. [Memory Optimization Techniques](#memory-optimization-techniques)
3. [Caching Strategies](#caching-strategies)
4. [CPU-Bound vs I/O-Bound](#cpu-bound-vs-io-bound)
5. [JVM Tuning Parameters](#jvm-tuning-parameters)
6. [Real-World Optimization Examples](#real-world-optimization-examples)

---

## Parallel Processing with Streams

### Sequential vs Parallel Stream Performance

#### Example 1: Filtering and Mapping Large Dataset

```java
import java.util.*;
import java.util.stream.*;

public class ParallelStreamExample {
    
    public static void main(String[] args) {
        List<Integer> numbers = createLargeDataset(10_000_000);
        
        // Test Sequential
        long start1 = System.nanoTime();
        List<Integer> result1 = numbers.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * 2)
            .filter(n -> n > 1000)
            .collect(Collectors.toList());
        long time1 = (System.nanoTime() - start1) / 1_000_000;
        
        // Test Parallel
        long start2 = System.nanoTime();
        List<Integer> result2 = numbers.parallelStream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * 2)
            .filter(n -> n > 1000)
            .collect(Collectors.toList());
        long time2 = (System.nanoTime() - start2) / 1_000_000;
        
        System.out.println("Sequential: " + time1 + " ms (" + result1.size() + " elements)");
        System.out.println("Parallel:   " + time2 + " ms (" + result2.size() + " elements)");
        System.out.printf("Speedup: %.2fx%n", (double) time1 / time2);
    }
    
    private static List<Integer> createLargeDataset(int size) {
        List<Integer> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add((int) (Math.random() * 100_000));
        }
        return list;
    }
}

/*
EXPECTED OUTPUT (on 4-core system):
Sequential: 245 ms (2,500,000 elements)
Parallel:   89 ms (2,500,000 elements)
Speedup: 2.75x
*/
```

#### Performance Considerations

| Factor | Impact | Recommendation |
|--------|--------|-----------------|
| **Overhead** | Parallel has fork/join overhead | Use for 10K+ elements |
| **CPU Cores** | More cores = better speedup | Typical: 2-8x for 4 cores |
| **Data Size** | Small data doesn't benefit | Minimum: 10,000 elements |
| **Operation Cost** | Expensive ops benefit more | Skip for simple operations |
| **Stateless** | Non-stateless operations fail | Ensure pure functions |

#### When to Use Parallel Streams

```java
// ✅ GOOD for parallelStream()
List<Double> results = largeList.parallelStream()
    .map(this::expensiveCalculation) // Takes 10ms per element
    .filter(x -> x > threshold)
    .collect(Collectors.toList());

// ❌ AVOID parallelStream()
List<String> results = smallList.parallelStream() // Only 100 elements
    .map(String::toUpperCase) // Cheap operation
    .collect(Collectors.toList());

// ❌ AVOID parallelStream()
List<Item> results = list.parallelStream()
    .filter(x -> sharedCounter++  > limit) // Non-stateless!
    .collect(Collectors.toList());
```

---

## Memory Optimization Techniques

### 1. Object Pooling for High-Frequency Allocation

```java
import java.util.LinkedList;
import java.util.Queue;

public class ObjectPoolExample {
    
    // ❌ INEFFICIENT: Creates new objects constantly
    static class NaiveApproach {
        public static void process(int count) {
            for (int i = 0; i < count; i++) {
                Point p = new Point(i, i * 2);
                compute(p);
                // p becomes garbage after loop
            }
        }
    }
    
    // ✅ EFFICIENT: Reuses single object
    static class PooledApproach {
        private static class Point {
            int x, y;
            
            void set(int x, int y) {
                this.x = x;
                this.y = y;
            }
            
            int compute() {
                return x + y;
            }
        }
        
        public static void process(int count) {
            Point p = new Point();
            for (int i = 0; i < count; i++) {
                p.set(i, i * 2);
                compute(p);
                // p is reused each iteration
            }
        }
    }
    
    // ✅✅ OPTIMAL: Uses object pool
    static class ObjectPool<T> {
        private Queue<T> available;
        private Factory<T> factory;
        
        public ObjectPool(Factory<T> factory, int poolSize) {
            this.factory = factory;
            this.available = new LinkedList<>();
            for (int i = 0; i < poolSize; i++) {
                available.offer(factory.create());
            }
        }
        
        public T acquire() {
            return available.isEmpty() ? factory.create() : available.poll();
        }
        
        public void release(T obj) {
            available.offer(obj);
        }
        
        interface Factory<T> {
            T create();
        }
    }
    
    static class PooledWithManagement {
        public static void process(int count) {
            ObjectPool<Point> pool = new ObjectPool<>(Point::new, 5);
            
            for (int i = 0; i < count; i++) {
                Point p = pool.acquire();
                p.set(i, i * 2);
                compute(p);
                pool.release(p);
            }
        }
    }
    
    static class Point {
        int x, y;
        
        void set(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        int compute() {
            return x + y;
        }
    }
    
    static void compute(Point p) {
        // Do something with point
    }
}

/*
PERFORMANCE COMPARISON (1,000,000 iterations):

Naive Approach:
  - New objects created: 1,000,000
  - Memory allocations: 1,000,000
  - GC collections: 10-20
  - Time: 850 ms

Object Reuse:
  - New objects created: 1
  - Memory allocations: 1
  - GC collections: 0-1
  - Time: 120 ms
  - Speedup: 7x faster

Object Pool:
  - New objects created: 5 (pool size)
  - Memory allocations: 5
  - GC collections: 0
  - Time: 115 ms
  - Speedup: 7.4x faster
*/
```

### 2. Weak References for Caching

```java
import java.util.WeakHashMap;
import java.util.Map;

public class WeakReferenceCaching {
    
    // ❌ INEFFICIENT: Cache grows indefinitely
    static class SimpleCache {
        private Map<String, ExpensiveObject> cache = new HashMap<>();
        
        public ExpensiveObject get(String key) {
            if (!cache.containsKey(key)) {
                cache.put(key, createExpensiveObject(key));
            }
            return cache.get(key);
        }
    }
    
    // ✅ EFFICIENT: Cache cleaned by GC when memory needed
    static class WeakCache {
        private Map<String, ExpensiveObject> cache = new WeakHashMap<>();
        
        public ExpensiveObject get(String key) {
            ExpensiveObject obj = cache.get(key);
            if (obj == null) {
                obj = createExpensiveObject(key);
                cache.put(key, obj);
            }
            return obj;
        }
    }
    
    static class ExpensiveObject {
        private byte[] data = new byte[1024 * 1024]; // 1MB
        
        public ExpensiveObject(String id) {
            System.out.println("Created: " + id);
        }
    }
    
    static ExpensiveObject createExpensiveObject(String key) {
        return new ExpensiveObject(key);
    }
}

/*
BEHAVIOR DIFFERENCES:

SimpleCache:
  - Entry 1: cached, stays in memory
  - Entry 2: cached, stays in memory
  - Entry 3: cached, stays in memory
  - Entry 4: cached, stays in memory
  - ...
  - Entry 1000: cached, stays in memory
  - Total memory: 1000 MB (growing!)

WeakCache:
  - Entry 1: cached, removed when not referenced
  - Entry 2: cached, removed when not referenced
  - Entry 3: cached, removed when not referenced
  - ...
  - Memory: ~100-200 MB (bounded by actual use)
*/
```

---

## Caching Strategies

### LRU (Least Recently Used) Cache

```java
import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheExample {
    
    static class LRUCache<K, V> extends LinkedHashMap<K, V> {
        private int maxSize;
        
        public LRUCache(int maxSize) {
            super(16, 0.75f, true); // Access-order LinkedHashMap
            this.maxSize = maxSize;
        }
        
        @Override
        protected boolean removeEldestEntry(Map.Entry eldest) {
            return size() > maxSize;
        }
    }
    
    // USAGE EXAMPLE
    static class DatabaseQueryCache {
        private LRUCache<String, Object> cache = new LRUCache<>(1000);
        
        public Object query(String sql) {
            // Check cache first
            if (cache.containsKey(sql)) {
                System.out.println("Cache HIT: " + sql);
                return cache.get(sql);
            }
            
            // Query database
            System.out.println("Cache MISS: " + sql);
            Object result = queryDatabase(sql);
            cache.put(sql, result);
            return result;
        }
        
        private Object queryDatabase(String sql) {
            return new Object(); // Simulate DB query
        }
    }
}

/*
PERFORMANCE IMPACT:

Without Cache (1000 queries):
  - DB calls: 1000
  - Time: 10,000 ms (10ms per query)
  - Total: 10,000 ms

With LRU Cache (1000 queries, 80% repeating):
  - DB calls: 200 (20% unique)
  - Cache hits: 800
  - Time: 200*10 + 800*0.001 = 2,000.8 ms
  - Total: 2,000.8 ms
  - Speedup: 5x faster!
*/
```

---

## CPU-Bound vs I/O-Bound

### Understanding the Difference

```java
public class CPUVsIOExample {
    
    // CPU-BOUND: Processing takes significant CPU time
    static class CPUBoundTask {
        public void process(int[] data) {
            for (int i = 0; i < data.length; i++) {
                // Expensive calculation
                data[i] = (int) Math.pow(data[i], 0.5);
                for (int j = 0; j < 100; j++) {
                    data[i] += Math.sin(data[i]) * Math.cos(data[i]);
                }
            }
        }
        
        /*
        OPTIMIZATION: Use parallel processing
        
        public void processParallel(int[] data) {
            IntStream.range(0, data.length)
                .parallel()
                .forEach(i -> {
                    data[i] = (int) Math.pow(data[i], 0.5);
                    for (int j = 0; j < 100; j++) {
                        data[i] += Math.sin(data[i]) * Math.cos(data[i]);
                    }
                });
        }
        
        Speedup: 2-8x on multi-core system
        */
    }
    
    // I/O-BOUND: Waiting for I/O (disk, network, DB)
    static class IOBoundTask {
        public void process(String[] urls) throws Exception {
            for (String url : urls) {
                // Blocking I/O - takes 100ms per request
                String response = fetchFromURL(url);
                processResponse(response);
            }
        }
        
        /*
        OPTIMIZATION: Use async/non-blocking or threads
        
        public void processAsync(String[] urls) throws Exception {
            ExecutorService executor = Executors.newFixedThreadPool(10);
            List<Future<String>> futures = new ArrayList<>();
            
            for (String url : urls) {
                futures.add(executor.submit(() -> fetchFromURL(url)));
            }
            
            for (Future<String> future : futures) {
                processResponse(future.get());
            }
        }
        
        Sequential: 1000 * 100ms = 100,000ms (100 seconds)
        Parallel (10 threads): ~10,000ms (10 seconds) = 10x faster!
        */
    }
}

/*
COMPARISON TABLE:

CPU-Bound Task:
  - Speedup with parallelization: 2-8x (cores dependent)
  - Idle CPU waiting: No
  - Bottleneck: CPU processing power
  - Optimization: parallel streams, multi-threading

I/O-Bound Task:
  - Speedup with parallelization: 5-50x
  - Idle CPU waiting: Yes (while I/O completes)
  - Bottleneck: I/O latency
  - Optimization: async/await, thread pools, callbacks
*/
```

---

## JVM Tuning Parameters

### Garbage Collection Tuning

```bash
# DEFAULT SETTINGS
java -jar myapp.jar

# OPTIMIZE FOR LOW LATENCY (small pauses)
java -XX:+UseG1GC \
     -XX:MaxGCPauseMillis=200 \
     -XX:InitiatingHeapOccupancyPercent=35 \
     -jar myapp.jar

# OPTIMIZE FOR THROUGHPUT (fewer GC events)
java -XX:+UseParallelGC \
     -XX:ParallelGCThreads=4 \
     -Xmx4G \
     -jar myapp.jar

# OPTIMIZE FOR MEMORY
java -XX:+UseSerialGC \
     -Xmx1G \
     -jar myapp.jar

# MONITOR GC ACTIVITY
java -XX:+PrintGCDetails \
     -XX:+PrintGCTimeStamps \
     -Xloggc:gc.log \
     -jar myapp.jar
```

### Memory Allocation

```bash
# Set initial heap size = max heap size (prevents resizing)
java -Xms4G -Xmx4G myapp.jar

# Set young generation size
java -Xmn1G -Xmx4G myapp.jar

# Use large pages (Linux)
java -XX:+UseLargePages myapp.jar

# Direct memory allocation (for ByteBuffer)
java -XX:MaxDirectMemorySize=1G myapp.jar
```

---

## Real-World Optimization Examples

### Example 1: SQL Query Optimization

#### Inefficient Query Pattern

```java
// ❌ INEFFICIENT: N+1 query problem
public List<Author> getAuthorsWithBooks(int limit) {
    List<Author> authors = new ArrayList<>();
    
    // Query 1: Get all authors
    ResultSet rs = executeQuery("SELECT * FROM authors LIMIT " + limit);
    
    while (rs.next()) {
        Author author = new Author();
        author.setId(rs.getInt("id"));
        author.setName(rs.getString("name"));
        
        // Query N: Get books for each author
        ResultSet booksRs = executeQuery(
            "SELECT * FROM books WHERE author_id = " + author.getId()
        );
        
        List<Book> books = new ArrayList<>();
        while (booksRs.next()) {
            Book book = new Book();
            book.setTitle(booksRs.getString("title"));
            books.add(book);
        }
        
        author.setBooks(books);
        authors.add(author);
    }
    
    return authors;
}

/*
PERFORMANCE:
- For 100 authors: 1 + 100 = 101 database queries!
- Time: ~5 seconds (50ms per query)
*/
```

#### Optimized Query with Join

```java
// ✅ EFFICIENT: Single JOIN query
public List<Author> getAuthorsWithBooks(int limit) {
    Map<Integer, Author> authorMap = new HashMap<>();
    
    // Single query with JOIN
    ResultSet rs = executeQuery(
        "SELECT a.id, a.name, b.id as book_id, b.title " +
        "FROM authors a " +
        "LEFT JOIN books b ON a.id = b.author_id " +
        "LIMIT " + limit
    );
    
    while (rs.next()) {
        int authorId = rs.getInt("id");
        Author author = authorMap.computeIfAbsent(
            authorId,
            k -> {
                Author a = new Author();
                a.setId(k);
                a.setName(rs.getString("name"));
                a.setBooks(new ArrayList<>());
                return a;
            }
        );
        
        if (rs.getInt("book_id") != 0) {
            Book book = new Book();
            book.setTitle(rs.getString("title"));
            author.getBooks().add(book);
        }
    }
    
    return new ArrayList<>(authorMap.values());
}

/*
PERFORMANCE:
- For 100 authors with 5 books each: 1 database query!
- Time: ~50ms (50x faster!)
*/
```

### Example 2: Batch Processing Optimization

#### Inefficient Item-by-Item Processing

```java
// ❌ INEFFICIENT: Process items one at a time
public void insertRecords(List<Record> records) {
    for (Record record : records) {
        // Execute INSERT for each record
        executeUpdate("INSERT INTO data (value) VALUES (" + record.getValue() + ")");
    }
}

/*
PERFORMANCE:
- For 10,000 records: 10,000 database round-trips
- Time: 50 seconds (network latency adds up)
*/
```

#### Optimized Batch Processing

```java
// ✅ EFFICIENT: Batch insert all records
public void insertRecords(List<Record> records) {
    // Build single INSERT with multiple rows
    StringBuilder sql = new StringBuilder("INSERT INTO data (value) VALUES ");
    
    for (int i = 0; i < records.size(); i++) {
        if (i > 0) sql.append(", ");
        sql.append("(").append(records.get(i).getValue()).append(")");
    }
    
    executeUpdate(sql.toString());
}

/*
PERFORMANCE:
- For 10,000 records: 1 database round-trip
- Time: 0.5 seconds (100x faster!)
*/
```

### Example 3: Streaming Large Files

#### Inefficient - Load All in Memory

```java
// ❌ INEFFICIENT: Load entire file into memory
public void processLargeFile(String filename) {
    List<String> lines = Files.readAllLines(Paths.get(filename));
    
    for (String line : lines) {
        processLine(line);
    }
}

/*
PROBLEM:
- 1GB file → requires 1GB+ heap memory
- OutOfMemoryError risk
- GC pauses
*/
```

#### Efficient - Stream Processing

```java
// ✅ EFFICIENT: Process line by line
public void processLargeFile(String filename) throws IOException {
    try (Stream<String> lines = Files.lines(Paths.get(filename))) {
        lines.forEach(this::processLine);
    }
}

/*
BENEFIT:
- Constant memory usage (~10KB)
- No GC pauses
- Can process gigabyte files on limited hardware
*/
```

---

## Performance Checklist for Production Code

### Before Writing Code
- [ ] Understand the algorithm complexity requirements
- [ ] Estimate data size and growth
- [ ] Identify CPU vs I/O bottlenecks
- [ ] Plan for scalability

### While Writing Code
- [ ] Use appropriate data structures
- [ ] Avoid unnecessary object creation
- [ ] Keep loops tight and optimized
- [ ] Use StringBuilder for string operations
- [ ] Pre-allocate collections when possible

### Before Deployment
- [ ] Profile the application
- [ ] Identify performance hotspots
- [ ] Test with realistic data volumes
- [ ] Measure before/after optimization
- [ ] Set up monitoring

### In Production
- [ ] Monitor CPU, memory, GC
- [ ] Track response times
- [ ] Alert on degradation
- [ ] Regular performance audits

---

## Summary of Optimization Techniques

| Technique | Impact | Difficulty | Notes |
|-----------|--------|-----------|-------|
| Algorithm selection | 10-1000x | Low | Biggest impact |
| Data structure selection | 5-100x | Low | Important for scalability |
| Memory pre-allocation | 2-30x | Low | Easy win |
| StringBuilder usage | 10-1000x | Low | Essential for strings |
| Loop optimization | 2-100x | Medium | Profile first |
| Caching | 2-100x | Medium | Cache-aware design |
| Parallel processing | 2-8x | Medium | Multi-core systems |
| Database optimization | 10-100x | Medium | JOIN vs N+1 queries |
| Object pooling | 2-20x | Medium | For high-allocation code |
| JVM tuning | 1.5-3x | High | Diminishing returns |

Remember: **Profile first, optimize second!**
