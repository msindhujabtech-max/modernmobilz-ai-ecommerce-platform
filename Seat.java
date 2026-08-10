import java.io.Serializable;
import java.util.Objects;

/**
 * Represents a single seat in the theater.
 * Each seat has a row, column, and booking status.
 */
public class Seat implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final int row;
    private final int column;
    private boolean isBooked;
    private String bookedBy;
    
    /**
     * Constructor for Seat.
     * 
     * @param row the row number of the seat
     * @param column the column number of the seat
     */
    public Seat(int row, int column) {
        if (row < 1 || column < 1) {
            throw new IllegalArgumentException("Row and column must be greater than 0");
        }
        this.row = row;
        this.column = column;
        this.isBooked = false;
        this.bookedBy = null;
    }
    
    // Getters and Setters
    public int getRow() {
        return row;
    }
    
    public int getColumn() {
        return column;
    }
    
    public boolean isBooked() {
        return isBooked;
    }
    
    public String getBookedBy() {
        return bookedBy;
    }
    
    /**
     * Books the seat with the customer name.
     * 
     * @param customerName the name of the customer booking the seat
     * @throws IllegalStateException if the seat is already booked
     */
    public void bookSeat(String customerName) {
        if (isBooked) {
            throw new IllegalStateException("Seat is already booked");
        }
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be null or empty");
        }
        this.isBooked = true;
        this.bookedBy = customerName;
    }
    
    /**
     * Cancels the booking for this seat.
     * 
     * @throws IllegalStateException if the seat is not booked
     */
    public void cancelBooking() {
        if (!isBooked) {
            throw new IllegalStateException("Seat is not booked");
        }
        this.isBooked = false;
        this.bookedBy = null;
    }
    
    /**
     * Returns the seat status as a character: 'X' for booked, 'O' for available.
     */
    public char getStatusChar() {
        return isBooked ? 'X' : 'O';
    }
    
    /**
     * Returns a string representation of seat position (e.g., "A1", "B5").
     */
    public String getSeatNumber() {
        char rowChar = (char) ('A' + row - 1);
        return rowChar + String.valueOf(column);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Seat seat = (Seat) o;
        return row == seat.row && column == seat.column;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }
    
    @Override
    public String toString() {
        return "Seat{" +
                "seatNumber='" + getSeatNumber() + '\'' +
                ", isBooked=" + isBooked +
                ", bookedBy='" + bookedBy + '\'' +
                '}';
    }
}
