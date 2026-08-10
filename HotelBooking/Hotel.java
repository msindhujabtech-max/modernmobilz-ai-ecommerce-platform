import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Date;

/**
 * Hotel class manages all hotel operations including room management and reservations.
 * This class provides methods to book rooms, cancel reservations, and search reservations.
 */
public class Hotel {
    // Hotel attributes
    private String hotelName;
    private Map<String, Room> rooms; // Key: room number, Value: Room object
    private List<Reservation> reservations; // List of all reservations

    /**
     * Constructor to initialize the Hotel with a name.
     *
     * @param hotelName the name of the hotel
     */
    public Hotel(String hotelName) {
        this.hotelName = hotelName;
        this.rooms = new HashMap<String, Room>();
        this.reservations = new ArrayList<Reservation>();
    }

    /**
     * Gets the hotel name.
     *
     * @return the hotel name
     */
    public String getHotelName() {
        return hotelName;
    }

    /**
     * Adds a new room to the hotel.
     * Validates that the room number is unique.
     *
     * @param room the room to add
     * @return true if room was added successfully, false if room number already exists
     */
    public boolean addRoom(Room room) {
        if (room == null) {
            return false;
        }
        if (rooms.containsKey(room.getRoomNumber())) {
            return false;
        }
        rooms.put(room.getRoomNumber(), room);
        return true;
    }

    /**
     * Books a room for a customer.
     * Validates that the room exists and is not already booked.
     *
     * @param roomNumber the room number to book
     * @param customer the customer making the reservation
     * @param checkInDate the check-in date
     * @param checkOutDate the check-out date
     * @return the reservation ID if successful, null otherwise
     */
    public String bookRoom(String roomNumber, Customer customer, Date checkInDate, Date checkOutDate) {
        // Validate inputs
        if (!isValidBooking(roomNumber, checkInDate, checkOutDate)) {
            return null;
        }

        Room room = rooms.get(roomNumber);
        
        // Generate reservation ID
        String reservationId = "RES" + System.currentTimeMillis();
        
        // Create and add reservation
        Reservation reservation = new Reservation(reservationId, customer, room, checkInDate, checkOutDate);
        reservations.add(reservation);
        
        // Mark room as booked
        room.setBooked(true);
        
        return reservationId;
    }

    /**
     * Validates if a booking can be made.
     * Checks room existence, availability, and date validity.
     *
     * @param roomNumber the room number
     * @param checkInDate the check-in date
     * @param checkOutDate the check-out date
     * @return true if booking is valid, false otherwise
     */
    private boolean isValidBooking(String roomNumber, Date checkInDate, Date checkOutDate) {
        // Check if room exists
        if (!rooms.containsKey(roomNumber)) {
            return false;
        }

        Room room = rooms.get(roomNumber);
        
        // Check if room is available
        if (room.isBooked()) {
            return false;
        }

        // Check if dates are valid
        if (checkInDate == null || checkOutDate == null) {
            return false;
        }

        // Check if check-out date is after check-in date
        if (!checkOutDate.after(checkInDate)) {
            return false;
        }

        return true;
    }

    /**
     * Cancels a reservation by reservation ID.
     *
     * @param reservationId the ID of the reservation to cancel
     * @return true if cancellation was successful, false otherwise
     */
    public boolean cancelReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationId().equals(reservationId)) {
                // Mark room as available
                reservation.getRoom().setBooked(false);
                
                // Remove reservation
                reservations.remove(reservation);
                return true;
            }
        }
        return false;
    }

    /**
     * Gets all available rooms in the hotel.
     *
     * @return list of available rooms
     */
    public List<Room> getAvailableRooms() {
        List<Room> availableRooms = new ArrayList<Room>();
        for (Room room : rooms.values()) {
            if (!room.isBooked()) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }

    /**
     * Gets all booked rooms in the hotel.
     *
     * @return list of booked rooms
     */
    public List<Room> getBookedRooms() {
        List<Room> bookedRooms = new ArrayList<Room>();
        for (Room room : rooms.values()) {
            if (room.isBooked()) {
                bookedRooms.add(room);
            }
        }
        return bookedRooms;
    }

    /**
     * Gets all rooms in the hotel.
     *
     * @return list of all rooms
     */
    public List<Room> getAllRooms() {
        return new ArrayList<Room>(rooms.values());
    }

    /**
     * Searches for reservations by customer name.
     * Case-insensitive search.
     *
     * @param customerName the name of the customer to search for
     * @return list of reservations matching the customer name
     */
    public List<Reservation> searchReservationsByCustomerName(String customerName) {
        List<Reservation> results = new ArrayList<Reservation>();
        
        if (customerName == null || customerName.trim().isEmpty()) {
            return results;
        }

        String searchName = customerName.toLowerCase().trim();
        
        for (Reservation reservation : reservations) {
            if (reservation.getCustomer().getName().toLowerCase().contains(searchName)) {
                results.add(reservation);
            }
        }
        
        return results;
    }

    /**
     * Checks if a specific room is available.
     *
     * @param roomNumber the room number to check
     * @return true if room is available, false if booked or doesn't exist
     */
    public boolean isRoomAvailable(String roomNumber) {
        if (!rooms.containsKey(roomNumber)) {
            return false;
        }
        return !rooms.get(roomNumber).isBooked();
    }

    /**
     * Gets a room by room number.
     *
     * @param roomNumber the room number to retrieve
     * @return the Room object, or null if not found
     */
    public Room getRoomByNumber(String roomNumber) {
        return rooms.get(roomNumber);
    }

    /**
     * Gets all reservations in the hotel.
     *
     * @return list of all reservations
     */
    public List<Reservation> getAllReservations() {
        return new ArrayList<Reservation>(reservations);
    }

    /**
     * Gets the total number of rooms in the hotel.
     *
     * @return the number of rooms
     */
    public int getTotalRooms() {
        return rooms.size();
    }

    /**
     * Gets the number of available rooms.
     *
     * @return the number of available rooms
     */
    public int getAvailableRoomCount() {
        return getAvailableRooms().size();
    }

    /**
     * Gets the number of booked rooms.
     *
     * @return the number of booked rooms
     */
    public int getBookedRoomCount() {
        return getBookedRooms().size();
    }
}
