package com.hospital.dao;

import com.hospital.config.DatabaseConfig;
import com.hospital.entity.Patient;
import com.hospital.exception.PatientException;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class PatientDAOTest {

    private static PatientDAO dao;

    @BeforeClass
    public static void init() throws Exception {
        DatabaseConfig.initializeDatabase();
        dao = new PatientDAO();
    }

    @Before
    public void ensureDb() throws Exception {
        // Ensure schema exists before each test
        DatabaseConfig.initializeDatabase();
    }

    @Test
    public void testAddPatientsBatchAndGet() throws PatientException {
        Patient p1 = new Patient("P300", "Batch One", "M", LocalDate.of(1980,1,1), "A");
        Patient p2 = new Patient("P301", "Batch Two", "F", LocalDate.of(1981,2,2), "B");

        dao.addPatientsBatch(Arrays.asList(p1, p2));

        Patient got1 = dao.getPatientById("P300");
        Patient got2 = dao.getPatientById("P301");

        assertNotNull("P300 should be present after batch insert", got1);
        assertNotNull("P301 should be present after batch insert", got2);
        assertEquals("Names should match", "Batch One", got1.getName());
    }

    @Test
    public void testUpdatePatientsBatch() throws PatientException {
        // First add
        Patient p1 = new Patient("P310", "Original", "M", LocalDate.of(1970,3,3), "X");
        dao.addPatient(p1);

        // Update fields
        Patient updated = new Patient("P310", "Updated", "M", LocalDate.of(1970,3,3), "Y");
        dao.updatePatientsBatch(Arrays.asList(updated));

        Patient got = dao.getPatientById("P310");
        assertNotNull(got);
        assertEquals("Updated", got.getName());
        assertEquals("Y", got.getLocation());
    }

    @Test
    public void testClearCacheAndStats() throws PatientException {
        Patient p = new Patient("P320", "CacheTest", "F", LocalDate.of(1999,9,9), "C");
        dao.addPatient(p);

        // Ensure cache has content via get
        Patient got = dao.getPatientById("P320");
        assertNotNull(got);

        // Clear cache and verify stats
        dao.clearCache();
        String stats = dao.getCacheStats();
        assertTrue("Cache should be empty after clear", stats.contains("Cache Size: 0"));
    }
}
