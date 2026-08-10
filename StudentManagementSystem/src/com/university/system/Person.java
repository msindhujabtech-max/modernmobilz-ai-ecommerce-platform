package com.university.system;

import java.io.Serializable;

/**
 * Abstract base class representing a person in the university system.
 * <p>
 * This class serves as a template for all university persons (students, faculty, staff, etc.).
 * It demonstrates key OOP concepts including inheritance, encapsulation, and abstraction.
 * All subclasses must provide their own implementation of the abstract {@link #getDetails()} method.
 * </p>
 * 
 * <p><strong>Design Principles:</strong></p>
 * <ul>
 *   <li><strong>Encapsulation:</strong> All fields are private with controlled access through getters</li>
 *   <li><strong>Single Responsibility:</strong> Focuses only on common person attributes</li>
 *   <li><strong>Template Method:</strong> Abstract method provides contract for subclasses</li>
 * </ul>
 * 
 * <p><strong>Validation:</strong></p>
 * All fields are validated during construction to ensure data integrity:
 * <ul>
 *   <li>Name: Non-empty string</li>
 *   <li>Email: Contains '@' character (basic validation)</li>
 *   <li>Phone Number: Valid format with digits, spaces, dashes, and parentheses</li>
 * </ul>
 * 
 * @author Software Engineering Student
 * @version 2.0
 * @since 1.0
 * @see Student
 * @see Validator
 */
public abstract class Person implements Serializable {
    
    /**
     * Serial version UID for serialization compatibility.
     */
    private static final long serialVersionUID = 1L;
    
    /**
     * The person's full name.
     */
    private String name;
    
    /**
     * The person's email address.
     */
    private String email;
    
    /**
     * The person's phone number.
     */
    private String phoneNumber;
    
    /**
     * Constructs a {@code Person} with the specified personal information.
     * <p>
     * All parameters are validated before assignment. If any validation fails,
     * an {@link InvalidStudentException} is thrown and the object is not created.
     * </p>
     * 
     * @param name the person's full name (cannot be null or empty)
     * @param email the person's email address (must contain '@')
     * @param phoneNumber the person's phone number (must have valid characters)
     * @throws InvalidStudentException if any parameter fails validation
     */
    public Person(String name, String email, String phoneNumber) 
            throws InvalidStudentException {
        setName(name);
        setEmail(email);
        setPhoneNumber(phoneNumber);
    }
    
    /**
     * Validates and sets the person's name.
     * <p>
     * The name is trimmed of whitespace and must not be empty after trimming.
     * </p>
     * 
     * @param name the name to set (cannot be null or empty after trimming)
     * @throws InvalidStudentException if name is null or empty
     */
    protected void setName(String name) throws InvalidStudentException {
        Validator.validateNotEmpty(name, "Name");
        this.name = name.trim();
    }
    
    /**
     * Validates and sets the person's email address.
     * <p>
     * Email is normalized to lowercase and trimmed. Basic validation checks for
     * the presence of an '@' character. The email is stored in lowercase to ensure
     * case-insensitive comparisons.
     * </p>
     * 
     * @param email the email address to set (must contain '@')
     * @throws InvalidStudentException if email is null or doesn't contain '@'
     */
    protected void setEmail(String email) throws InvalidStudentException {
        Validator.validateEmail(email);
        this.email = email.toLowerCase().trim();
    }
    
    /**
     * Validates and sets the person's phone number.
     * <p>
     * Phone number can contain digits, spaces, dashes, plus signs, and parentheses.
     * Any other characters are considered invalid. The phone number is stored as-is
     * (after trimming) to preserve formatting.
     * </p>
     * 
     * @param phoneNumber the phone number to set (must contain only valid characters)
     * @throws InvalidStudentException if phone number contains invalid characters
     */
    protected void setPhoneNumber(String phoneNumber) throws InvalidStudentException {
        Validator.validatePhoneNumber(phoneNumber);
        this.phoneNumber = phoneNumber.trim();
    }
    
    /**
     * Gets the person's full name.
     * 
     * @return the person's name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Gets the person's email address.
     * 
     * @return the person's email address (lowercase)
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Gets the person's phone number.
     * 
     * @return the person's phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    /**
     * Returns a detailed string representation of this person.
     * <p>
     * This abstract method must be implemented by all subclasses to provide
     * their specific details. This demonstrates the Template Method and
     * Strategy patterns.
     * </p>
     * 
     * @return a detailed string containing person-specific information
     */
    public abstract String getDetails();
    
    /**
     * Returns a string representation of the person with basic contact information.
     * 
     * @return a formatted string containing name, email, and phone number
     */
    @Override
    public String toString() {
        return "Name: " + name + " | Email: " + email + " | Phone: " + phoneNumber;
    }
}
