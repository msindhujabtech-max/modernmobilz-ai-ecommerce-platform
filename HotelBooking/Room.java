/**
 * Room class represents a hotel room with its details and booking status.
 * This class encapsulates all room-related information.
 */
public class Room {
    // Room attributes
    private String roomNumber;
    private String roomType; // Single, Double, Suite
    private double pricePerNight;
    private boolean isBooked;

    /**
     * Constructor to initialize a Room with room details.
     *
     * @param roomNumber the unique identifier for the room
     * @param roomType the type of room (Single, Double, Suite)
     * @param pricePerNight the price per night for this room
     */
    public Room(String roomNumber, String roomType, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.isBooked = false;
    }

    /**
     * Gets the room number.
     *
     * @return the room number
     */
    public String getRoomNumber() {
        return roomNumber;
    }

    /**
     * Gets the room type.
     *
     * @return the room type
     */
    public String getRoomType() {
        return roomType;
    }

    /**
     * Gets the price per night.
     *
     * @return the price per night
     */
    public double getPricePerNight() {
        return pricePerNight;
    }

    /**
     * Checks if the room is currently booked.
     *
     * @return true if booked, false otherwise
     */
    public boolean isBooked() {
        return isBooked;
    }

    /**
     * Sets the booking status of the room.
     *
     * @param booked true to mark as booked, false to mark as available
     */
    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    /**
     * Returns a string representation of the room.
     *
     * @return formatted string with room details
     */
    @Override
    public String toString() {
        return "Room [Number: " + roomNumber + ", Type: " + roomType + 
               ", Price: $" + String.format("%.2f", pricePerNight) + 
               ", Status: " + (isBooked ? "BOOKED" : "AVAILABLE") + "]";
    }
}
