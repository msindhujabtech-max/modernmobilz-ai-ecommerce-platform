package com.taskmanagement.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a task in the task management system.
 * Immutable class with validation for task properties.
 */
public class Task implements Comparable<Task>, Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum Priority {
        LOW, MEDIUM, HIGH, CRITICAL
    }
    
    public enum Status {
        PENDING, IN_PROGRESS, COMPLETED, ON_HOLD
    }
    
    private final String taskId;
    private final String title;
    private final String description;
    private final Priority priority;
    private Status status;
    private final LocalDate dueDate;
    private final String assignee;
    private final LocalDate createdDate;
    
    /**
     * Constructor for Task with validation.
     * 
     * @param taskId unique identifier for the task
     * @param title title of the task
     * @param description description of the task
     * @param priority priority level
     * @param dueDate due date for the task
     * @param assignee person assigned to the task
     * @throws IllegalArgumentException if validation fails
     */
    public Task(String taskId, String title, String description, Priority priority,
                LocalDate dueDate, String assignee) {
        if (taskId == null || taskId.trim().isEmpty()) {
            throw new IllegalArgumentException("Task ID cannot be null or empty");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be null or empty");
        }
        if (priority == null) {
            throw new IllegalArgumentException("Priority cannot be null");
        }
        if (dueDate == null) {
            throw new IllegalArgumentException("Due date cannot be null");
        }
        if (dueDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Due date cannot be in the past");
        }
        if (assignee == null || assignee.trim().isEmpty()) {
            throw new IllegalArgumentException("Assignee cannot be null or empty");
        }
        
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.assignee = assignee;
        this.status = Status.PENDING;
        this.createdDate = LocalDate.now();
    }
    
    // Getters
    public String getTaskId() {
        return taskId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public Priority getPriority() {
        return priority;
    }
    
    public Status getStatus() {
        return status;
    }
    
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public String getAssignee() {
        return assignee;
    }
    
    public LocalDate getCreatedDate() {
        return createdDate;
    }
    
    /**
     * Updates the status of the task.
     * 
     * @param newStatus the new status
     */
    public void setStatus(Status newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        this.status = newStatus;
    }
    
    /**
     * Returns true if the task is overdue.
     */
    public boolean isOverdue() {
        return LocalDate.now().isAfter(dueDate) && status != Status.COMPLETED;
    }
    
    /**
     * Returns the priority level as an integer (higher number = higher priority).
     */
    public int getPriorityLevel() {
        switch (priority) {
            case LOW:
                return 1;
            case MEDIUM:
                return 2;
            case HIGH:
                return 3;
            case CRITICAL:
                return 4;
            default:
                return 0;
        }
    }
    
    @Override
    public int compareTo(Task other) {
        // Compare by priority (descending), then by due date (ascending)
        int priorityComparison = Integer.compare(other.getPriorityLevel(), this.getPriorityLevel());
        if (priorityComparison != 0) {
            return priorityComparison;
        }
        return this.dueDate.compareTo(other.dueDate);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return Objects.equals(taskId, task.taskId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(taskId);
    }
    
    @Override
    public String toString() {
        return "Task{" +
                "taskId='" + taskId + '\'' +
                ", title='" + title + '\'' +
                ", priority=" + priority +
                ", status=" + status +
                ", dueDate=" + dueDate +
                ", assignee='" + assignee + '\'' +
                ", overdue=" + isOverdue() +
                '}';
    }
}
