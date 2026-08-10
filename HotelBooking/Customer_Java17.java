/**
 * Customer record represents a hotel customer (Java 17 Record).
 * Records provide immutable data carriers with auto-generated equals, hashCode, and toString.
 *
 * @param customerId unique identifier for the customer
 * @param name the name of the customer
 * @param email the email address of the customer
 * @param phoneNumber the phone number of the customer
 */
public record Customer_Java17(String customerId, String name, String email, String phoneNumber) {

    /**
     * Returns a formatted string representation of the customer.
     *
     * @return formatted customer details
     */
    @Override
    public String toString() {
        return """
                Customer [ID: %s, Name: %s, Email: %s, Phone: %s]
                """.formatted(customerId, name, email, phoneNumber).strip();
    }
}
