package com.hospital.entity;

import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class PatientTest {

    @Test
    public void testEqualsAndHashCodeAndToString() {
        Patient p1 = new Patient("PX01", "Alice", "F", LocalDate.of(1990, 1, 1), "Town");
        Patient p2 = new Patient("PX01", "Alice", "F", LocalDate.of(1990, 1, 1), "Town");
        Patient p3 = new Patient("PX02", "Bob", "M", LocalDate.of(1992, 2, 2), "City");

        // equals/hashCode for identical content
        assertEquals("Patients with same id should be equal", p1, p2);
        assertEquals("HashCodes should be equal for equal objects", p1.hashCode(), p2.hashCode());

        // different patient
        assertNotEquals("Different patients should not be equal", p1, p3);

        // toString should contain at least id and name
        String s = p1.toString();
        assertTrue("toString should contain patient id", s.contains("PX01"));
        assertTrue("toString should contain patient name", s.contains("Alice"));
    }
}
