/**
 * Room record represents a hotel room (Java 17 Record).
 * Immutable data carrier with auto-generated equals, hashCode, and toString.
 *
 * @param roomNumber the unique identifier for the room
 * @param roomType the type of room (Single, Double, Suite)
 * @param pricePerNight the price per night for this room
 * @param isBooked the current booking status
 */
public record Room_Java17(String roomNumber, String roomType, double pricePerNight, boolean isBooked) {

    /**
     * Compact constructor for Room record with validation.
     */
    public Room_Java17 {
        if (roomNumber == null || roomNumber.isBlank()) {
            throw new IllegalArgumentException("Room number cannot be null or blank");
        }
        if (roomType == null || roomType.isBlank()) {
            throw new IllegalArgumentException("Room type cannot be null or blank");
        }
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price per night must be positive");
        }
    }

    /**
     * Creates a new Room with updated booking status.
     * Records are immutable, so we create a new instance with the updated status.
     *
     * @param booked the new booking status
     * @return a new Room instance with updated status
     */
    public Room_Java17 withBooking(boolean booked) {
        return new Room_Java17(this.roomNumber, this.roomType, this.pricePerNight, booked);
    }

    /**
     * Returns a formatted string representation of the room.
     *
     * @return formatted room details with status
     */
    @Override
    public String toString() {
        var status = isBooked ? "BOOKED" : "AVAILABLE";
        return "Room [Number: %s, Type: %s, Price: $%.2f, Status: %s]"
                .formatted(roomNumber, roomType, pricePerNight, status);
    }
}
