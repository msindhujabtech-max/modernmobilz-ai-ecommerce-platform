package com.hospital.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Database Configuration and Connection Manager with Connection Pooling
 * Handles H2 database initialization and connection management using HikariCP for performance
 * 
 * Performance Features:
 * - Connection Pooling (HikariCP): Reuses connections instead of creating new ones
 * - Connection Pool Size: Configurable for different load scenarios
 * - Statement Caching: JDBC driver benefits from reused connections
 * - Optimized Indexes: Created on frequently searched columns
 */
public class DatabaseConfig {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseConfig.class);
    private static final String DB_URL = ConfigLoader.getProperty("db.url", "jdbc:h2:mem:hospital;DB_CLOSE_DELAY=-1;MODE=MySQL");
    private static final String DB_USER = ConfigLoader.getProperty("db.user", "sa");
    private static final String DB_PASSWORD = ConfigLoader.getProperty("db.password", "");
    
    // Connection Pool Configuration
    private static final int MAX_POOL_SIZE = Integer.parseInt(ConfigLoader.getProperty("db.pool.max-size", "10"));
    private static final int MIN_POOL_SIZE = Integer.parseInt(ConfigLoader.getProperty("db.pool.min-size", "2"));
    private static final long CONNECTION_TIMEOUT = Long.parseLong(ConfigLoader.getProperty("db.pool.connection-timeout", "30000"));
    private static final long IDLE_TIMEOUT = Long.parseLong(ConfigLoader.getProperty("db.pool.idle-timeout", "600000"));
    private static final long MAX_LIFETIME = Long.parseLong(ConfigLoader.getProperty("db.pool.max-lifetime", "1800000"));
    
    private static HikariDataSource dataSource;

    static {
        try {
            // Load H2 driver
            Class.forName("org.h2.Driver");
            logger.info("H2 Driver loaded successfully");
            
            // Initialize connection pool
            initializeConnectionPool();
            
        } catch (ClassNotFoundException e) {
            logger.error("Failed to load H2 driver: {}", e.getMessage(), e);
        }
    }

    /**
     * Initializes HikariCP connection pool for improved performance
     * Connection pooling reduces overhead of creating new connections for each operation
     */
    private static void initializeConnectionPool() {
        try {
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(DB_URL);
            config.setUsername(DB_USER);
            config.setPassword(DB_PASSWORD);
            config.setMaximumPoolSize(MAX_POOL_SIZE);
            config.setMinimumIdle(MIN_POOL_SIZE);
            config.setConnectionTimeout(CONNECTION_TIMEOUT);
            config.setIdleTimeout(IDLE_TIMEOUT);
            config.setMaxLifetime(MAX_LIFETIME);
            config.setPoolName("HospitalDB-Pool");
            config.setAutoCommit(true);
            
            dataSource = new HikariDataSource(config);
            logger.info("HikariCP Connection Pool initialized with max pool size: {}", MAX_POOL_SIZE);
        } catch (Exception e) {
            logger.error("Failed to initialize connection pool: {}", e.getMessage(), e);
            throw new RuntimeException("Connection pool initialization failed", e);
        }
    }

    /**
     * Gets a database connection from the connection pool
     * Using connection pooling significantly improves performance by reusing connections
     *
     * @return Connection object from the pool
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            throw new SQLException("Connection pool not initialized");
        }
        logger.debug("Getting connection from HikariCP pool");
        return dataSource.getConnection();
    }

    /**
     * Initializes the database schema
     * Creates PATIENT table if it doesn't exist with optimized indexes
     *
     * @throws SQLException if schema initialization fails
     */
    public static void initializeDatabase() throws SQLException {
        logger.info("Initializing database schema");
        
        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            // Create PATIENT table with proper column constraints for performance
            String createTableSQL = "CREATE TABLE IF NOT EXISTS PATIENT (" +
                    "PATIENT_ID VARCHAR(50) PRIMARY KEY, " +
                    "NAME VARCHAR(100) NOT NULL, " +
                    "GENDER VARCHAR(10) NOT NULL, " +
                    "DATE_OF_BIRTH DATE NOT NULL, " +
                    "LOCATION VARCHAR(200) NOT NULL" +
                    ")";

            statement.execute(createTableSQL);
            logger.info("PATIENT table created or already exists");

            // Create composite index on NAME and DATE_OF_BIRTH for faster search queries
            String createIndexSQL = "CREATE INDEX IF NOT EXISTS idx_patient_name ON PATIENT(NAME)";
            statement.execute(createIndexSQL);
            logger.info("Index on PATIENT.NAME created");
            
            // Create index on DATE_OF_BIRTH for DOB searches
            String createDOBIndexSQL = "CREATE INDEX IF NOT EXISTS idx_patient_dob ON PATIENT(DATE_OF_BIRTH)";
            statement.execute(createDOBIndexSQL);
            logger.info("Index on PATIENT.DATE_OF_BIRTH created");

        } catch (SQLException e) {
            logger.error("Error initializing database: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Closes a database connection (returns it to the pool)
     * With connection pooling, this doesn't actually close the connection but returns it to the pool
     *
     * @param connection the Connection to close/return to pool
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                logger.debug("Connection returned to HikariCP pool");
            } catch (SQLException e) {
                logger.error("Error closing database connection: {}", e.getMessage(), e);
            }
        }
    }

    /**
     * Closes the entire connection pool (call on application shutdown)
     */
    public static void closePool() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            logger.info("HikariCP Connection Pool closed");
        }
    }

    /**
     * Gets connection pool statistics for monitoring
     * 
     * @return Pool statistics as a formatted string
     */
    public static String getPoolStats() {
        if (dataSource != null) {
            return String.format(
                "Active Connections: %d, Idle Connections: %d",
                dataSource.getHikariPoolMXBean().getActiveConnections(),
                dataSource.getHikariPoolMXBean().getIdleConnections()
            );
        }
        return "Connection pool not initialized";
    }
}
