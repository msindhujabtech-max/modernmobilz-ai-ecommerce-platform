import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Reservation class represents a room reservation made by a customer.
 * This class tracks reservation details including dates and pricing.
 */
public class Reservation {
    // Reservation attributes
    private String reservationId;
    private Customer customer;
    private Room room;
    private Date checkInDate;
    private Date checkOutDate;
    private double totalPrice;
    private Date reservationDate;

    /**
     * Constructor to initialize a Reservation with all details.
     *
     * @param reservationId unique identifier for the reservation
     * @param customer the customer making the reservation
     * @param room the room being reserved
     * @param checkInDate the check-in date
     * @param checkOutDate the check-out date
     */
    public Reservation(String reservationId, Customer customer, Room room, 
                      Date checkInDate, Date checkOutDate) {
        this.reservationId = reservationId;
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.reservationDate = new Date();
        this.totalPrice = calculateTotalPrice();
    }

    /**
     * Calculates the total price based on number of nights and room price.
     *
     * @return the total price for the reservation
     */
    private double calculateTotalPrice() {
        long diffInMillis = checkOutDate.getTime() - checkInDate.getTime();
        long numberOfNights = diffInMillis / (1000 * 60 * 60 * 24);
        return numberOfNights * room.getPricePerNight();
    }

    /**
     * Gets the reservation ID.
     *
     * @return the reservation ID
     */
    public String getReservationId() {
        return reservationId;
    }

    /**
     * Gets the customer for this reservation.
     *
     * @return the customer object
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Gets the reserved room.
     *
     * @return the room object
     */
    public Room getRoom() {
        return room;
    }

    /**
     * Gets the check-in date.
     *
     * @return the check-in date
     */
    public Date getCheckInDate() {
        return checkInDate;
    }

    /**
     * Gets the check-out date.
     *
     * @return the check-out date
     */
    public Date getCheckOutDate() {
        return checkOutDate;
    }

    /**
     * Gets the total price for this reservation.
     *
     * @return the total price
     */
    public double getTotalPrice() {
        return totalPrice;
    }

    /**
     * Gets the reservation date (when it was made).
     *
     * @return the reservation date
     */
    public Date getReservationDate() {
        return reservationDate;
    }

    /**
     * Returns a string representation of the reservation.
     *
     * @return formatted string with reservation details
     */
    @Override
    public String toString() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        return "Reservation [ID: " + reservationId + 
               ", Customer: " + customer.getName() + 
               ", Room: " + room.getRoomNumber() + 
               ", Check-In: " + dateFormat.format(checkInDate) + 
               ", Check-Out: " + dateFormat.format(checkOutDate) + 
               ", Total Price: $" + String.format("%.2f", totalPrice) + "]";
    }
}
