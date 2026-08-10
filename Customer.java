/**
 * Customer class represents a hotel customer.
 * This class stores customer information and contact details.
 */
public class Customer {
    // Customer attributes
    private String customerId;
    private String name;
    private String email;
    private String phoneNumber;

    /**
     * Constructor to initialize a Customer with their details.
     *
     * @param customerId unique identifier for the customer
     * @param name the name of the customer
     * @param email the email address of the customer
     * @param phoneNumber the phone number of the customer
     */
    public Customer(String customerId, String name, String email, String phoneNumber) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    /**
     * Gets the customer ID.
     *
     * @return the customer ID
     */
    public String getCustomerId() {
        return customerId;
    }

    /**
     * Gets the customer name.
     *
     * @return the customer name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the customer email.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Gets the customer phone number.
     *
     * @return the phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Returns a string representation of the customer.
     *
     * @return formatted string with customer details
     */
    @Override
    public String toString() {
        return "Customer [ID: " + customerId + ", Name: " + name + 
               ", Email: " + email + ", Phone: " + phoneNumber + "]";
    }

    /**
     * Compares two Customer objects by name.
     *
     * @param o the object to compare
     * @return true if the names are equal
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return name.equalsIgnoreCase(customer.name);
    }

    /**
     * Returns hash code based on customer name.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }
}
