import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Reservation record represents a room reservation (Java 17 Record).
 * Uses LocalDate instead of Date for modern Java 17 date handling.
 *
 * @param reservationId unique identifier for the reservation
 * @param customer the customer making the reservation
 * @param room the room being reserved
 * @param checkInDate the check-in date
 * @param checkOutDate the check-out date
 */
public record Reservation_Java17(String reservationId, Customer_Java17 customer, Room_Java17 room,
                          LocalDate checkInDate, LocalDate checkOutDate) {

    /**
     * Compact constructor for Reservation record with validation.
     */
    public Reservation_Java17 {
        if (reservationId == null || reservationId.isBlank()) {
            throw new IllegalArgumentException("Reservation ID cannot be null or blank");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }
        if (room == null) {
            throw new IllegalArgumentException("Room cannot be null");
        }
        if (checkInDate == null || checkOutDate == null) {
            throw new IllegalArgumentException("Dates cannot be null");
        }
        if (!checkOutDate.isAfter(checkInDate)) {
            throw new IllegalArgumentException("Check-out date must be after check-in date");
        }
    }

    /**
     * Calculates the number of nights for this reservation.
     *
     * @return number of nights between check-in and check-out
     */
    public long getNumberOfNights() {
        return ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }

    /**
     * Calculates the total price for this reservation.
     *
     * @return total price (nights × room price per night)
     */
    public double getTotalPrice() {
        return getNumberOfNights() * room.pricePerNight();
    }

    /**
     * Returns a formatted string representation of the reservation.
     *
     * @return formatted reservation details
     */
    @Override
    public String toString() {
        return """
                Reservation [ID: %s, Customer: %s, Room: %s, Check-In: %s, Check-Out: %s, Total Price: $%.2f]
                """.formatted(reservationId, customer.name(), room.roomNumber(),
                checkInDate, checkOutDate, getTotalPrice()).strip();
    }
}
