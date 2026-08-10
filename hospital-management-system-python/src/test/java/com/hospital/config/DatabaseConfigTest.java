package com.hospital.config;

import org.junit.Test;

import java.sql.Connection;

import static org.junit.Assert.*;

public class DatabaseConfigTest {

    @Test
    public void testGetPoolStatsAndCloseConnection() throws Exception {
        // get a connection and close it via helper
        Connection conn = DatabaseConfig.getConnection();
        assertNotNull("Connection should not be null", conn);

        DatabaseConfig.closeConnection(conn);

        String stats = DatabaseConfig.getPoolStats();
        assertNotNull("Pool stats should not be null", stats);
        assertTrue("Pool stats should contain Active Connections or Connection pool not initialized",
                stats.contains("Active Connections") || stats.contains("Connection pool not initialized"));
    }
}
