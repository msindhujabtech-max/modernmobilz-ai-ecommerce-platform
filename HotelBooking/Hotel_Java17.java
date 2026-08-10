import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Hotel class manages all hotel operations using Java 17 features.
 * Uses streams, records, and modern collection operations.
 */
public class Hotel_Java17 {
    private final String hotelName;
    private final Map<String, Room_Java17> rooms; // Key: room number, Value: Room object
    private final List<Reservation_Java17> reservations;

    /**
     * Constructor to initialize the Hotel with a name.
     *
     * @param hotelName the name of the hotel
     */
    public Hotel_Java17(String hotelName) {
        this.hotelName = hotelName;
        this.rooms = new HashMap<>();
        this.reservations = new ArrayList<>();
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
     * Adds a new room to the hotel with validation.
     *
     * @param room the room to add
     * @return true if room was added successfully
     */
    public boolean addRoom(Room_Java17 room) {
        if (room == null || rooms.containsKey(room.roomNumber())) {
            return false;
        }
        rooms.put(room.roomNumber(), room);
        return true;
    }

    /**
     * Books a room for a customer using modern validation.
     *
     * @param roomNumber the room number to book
     * @param customer the customer making the reservation
     * @param checkInDate the check-in date
     * @param checkOutDate the check-out date
     * @return the reservation ID if successful, null otherwise
     */
    public String bookRoom(String roomNumber, Customer_Java17 customer, LocalDate checkInDate, LocalDate checkOutDate) {
        try {
            var room = rooms.get(roomNumber);

            // Using pattern matching (Java 17 feature)
            if (room == null || room.isBooked()) {
                return null;
            }

            var reservationId = "RES" + System.currentTimeMillis();
            var reservation = new Reservation_Java17(reservationId, customer, room, checkInDate, checkOutDate);

            reservations.add(reservation);
            // Update room status using withBooking method
            rooms.put(roomNumber, room.withBooking(true));

            return reservationId;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /**
     * Cancels a reservation by reservation ID.
     *
     * @param reservationId the ID of the reservation to cancel
     * @return true if cancellation was successful
     */
    public boolean cancelReservation(String reservationId) {
        var reservation = reservations.stream()
                .filter(r -> r.reservationId().equals(reservationId))
                .findFirst();

        if (reservation.isPresent()) {
            var res = reservation.get();
            var roomNumber = res.room().roomNumber();
            var room = rooms.get(roomNumber);
            rooms.put(roomNumber, room.withBooking(false));
            reservations.remove(res);
            return true;
        }
        return false;
    }

    /**
     * Gets all available rooms using streams.
     *
     * @return list of available rooms
     */
    public List<Room_Java17> getAvailableRooms() {
        return rooms.values().stream()
                .filter(room -> !room.isBooked())
                .collect(Collectors.toList());
    }

    /**
     * Gets all booked rooms using streams.
     *
     * @return list of booked rooms
     */
    public List<Room_Java17> getBookedRooms() {
        return rooms.values().stream()
                .filter(Room_Java17::isBooked)
                .collect(Collectors.toList());
    }

    /**
     * Gets all rooms in the hotel.
     *
     * @return list of all rooms
     */
    public List<Room_Java17> getAllRooms() {
        return new ArrayList<>(rooms.values());
    }

    /**
     * Searches for reservations by customer name using streams.
     *
     * @param customerName the name of the customer to search for
     * @return list of matching reservations
     */
    public List<Reservation_Java17> searchReservationsByCustomerName(String customerName) {
        if (customerName == null || customerName.isBlank()) {
            return List.of(); // Java 17: immutable empty list
        }

        var searchName = customerName.toLowerCase().trim();
        return reservations.stream()
                .filter(res -> res.customer().name().toLowerCase().contains(searchName))
                .collect(Collectors.toList());
    }

    /**
     * Checks if a specific room is available.
     *
     * @param roomNumber the room number to check
     * @return true if room is available
     */
    public boolean isRoomAvailable(String roomNumber) {
        return rooms.containsKey(roomNumber) && !rooms.get(roomNumber).isBooked();
    }

    /**
     * Gets a room by room number.
     *
     * @param roomNumber the room number to retrieve
     * @return the Room object, or null if not found
     */
    public Room_Java17 getRoomByNumber(String roomNumber) {
        return rooms.get(roomNumber);
    }

    /**
     * Gets all reservations in the hotel.
     *
     * @return list of all reservations
     */
    public List<Reservation_Java17> getAllReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Gets the total number of rooms.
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
        return (int) rooms.values().stream()
                .filter(room -> !room.isBooked())
                .count();
    }

    /**
     * Gets the number of booked rooms.
     *
     * @return the number of booked rooms
     */
    public int getBookedRoomCount() {
        return (int) rooms.values().stream()
                .filter(Room_Java17::isBooked)
                .count();
    }

    /**
     * Gets total revenue from all reservations using streams.
     *
     * @return total revenue
     */
    public double getTotalRevenue() {
        return reservations.stream()
                .mapToDouble(Reservation_Java17::getTotalPrice)
                .sum();
    }
}
