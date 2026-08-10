package com.hospital.entity;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Patient Entity Class
 * Represents a patient in the Hospital Management System with personal information.
 */
public class Patient {
    private String patientId;
    private String name;
    private String gender;
    private LocalDate dateOfBirth;
    private String location;

    // Default Constructor
    public Patient() {
    }

    // Parameterized Constructor
    public Patient(String patientId, String name, String gender, LocalDate dateOfBirth, String location) {
        this.patientId = patientId;
        this.name = name;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.location = location;
    }

    // Getters and Setters
    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // equals() method for object comparison
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patient patient = (Patient) o;
        return Objects.equals(patientId, patient.patientId) &&
                Objects.equals(name, patient.name) &&
                Objects.equals(gender, patient.gender) &&
                Objects.equals(dateOfBirth, patient.dateOfBirth) &&
                Objects.equals(location, patient.location);
    }

    // hashCode() method
    @Override
    public int hashCode() {
        return Objects.hash(patientId, name, gender, dateOfBirth, location);
    }

    // toString() method for object representation
    @Override
    public String toString() {
        return "Patient{" +
                "patientId='" + patientId + '\'' +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", location='" + location + '\'' +
                '}';
    }
}
