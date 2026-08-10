package com.taskmanagement.entity;

import java.io.Serializable;
import java.util.Objects;

/**
 * Represents a user/team member in the task management system.
 */
public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final String userId;
    private final String name;
    private final String email;
    private final String department;
    private int completedTasks;
    private int assignedTasks;
    
    /**
     * Constructor for User with validation.
     * 
     * @param userId unique identifier for the user
     * @param name name of the user
     * @param email email address of the user
     * @param department department of the user
     * @throws IllegalArgumentException if validation fails
     */
    public User(String userId, String name, String email, String department) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (email == null || !isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email address");
        }
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be null or empty");
        }
        
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.completedTasks = 0;
        this.assignedTasks = 0;
    }
    
    /**
     * Validates email format using a simple regex pattern.
     */
    private static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
    
    // Getters and Setters
    public String getUserId() {
        return userId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public int getCompletedTasks() {
        return completedTasks;
    }
    
    public int getAssignedTasks() {
        return assignedTasks;
    }
    
    public void incrementCompletedTasks() {
        this.completedTasks++;
    }
    
    public void incrementAssignedTasks() {
        this.assignedTasks++;
    }
    
    public void decrementAssignedTasks() {
        if (this.assignedTasks > 0) {
            this.assignedTasks--;
        }
    }
    
    /**
     * Returns the completion rate of the user.
     */
    public double getCompletionRate() {
        if (completedTasks + (assignedTasks - completedTasks) == 0) {
            return 0.0;
        }
        return (double) completedTasks / (completedTasks + (assignedTasks - completedTasks)) * 100;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(userId, user.userId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }
    
    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", completedTasks=" + completedTasks +
                ", assignedTasks=" + assignedTasks +
                ", completionRate=" + String.format("%.2f", getCompletionRate()) + "%" +
                '}';
    }
}
