package com.taskmanagement.exception;

/**
 * Custom exception for user-related errors.
 */
public class UserException extends Exception {
    private static final long serialVersionUID = 1L;
    
    public UserException(String message) {
        super(message);
    }
    
    public UserException(String message, Throwable cause) {
        super(message, cause);
    }
}
