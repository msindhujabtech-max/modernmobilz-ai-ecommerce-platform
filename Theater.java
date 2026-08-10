import java.util.ArrayList;
import java.util.List;

/**
 * Manages the theater seating arrangement and booking operations.
 * Provides functionality to view seats, book seats, cancel bookings, and display the seating chart.
 */
public class Theater {
    private static final int TOTAL_ROWS = 5;
    private static final int SEATS_PER_ROW = 10;
    
    private final Seat[][] seats;
    private final List<String> bookingHistory;
    
    /**
     * Constructor initializes the theater with empty seats arranged in rows and columns.
     */
    public Theater() {
        this.seats = new Seat[TOTAL_ROWS][SEATS_PER_ROW];
        this.bookingHistory = new ArrayList<>();
        initializeSeats();
    }
    
    /**
     * Initializes all seats in the theater.
     */
    private void initializeSeats() {
        for (int row = 0; row < TOTAL_ROWS; row++) {
            for (int col = 0; col < SEATS_PER_ROW; col++) {
                seats[row][col] = new Seat(row + 1, col + 1);
            }
        }
    }
    
    /**
     * Returns the total number of rows in the theater.
     */
    public int getTotalRows() {
        return TOTAL_ROWS;
    }
    
    /**
     * Returns the number of seats per row.
     */
    public int getSeatsPerRow() {
        return SEATS_PER_ROW;
    }
    
    /**
     * Gets a specific seat from the theater.
     * 
     * @param row the row number (1-indexed)
     * @param column the column number (1-indexed)
     * @return the Seat object
     * @throws IllegalArgumentException if row or column is invalid
     */
    public Seat getSeat(int row, int column) {
        validateSeatPosition(row, column);
        return seats[row - 1][column - 1];
    }
    
    /**
     * Validates if the seat position is within valid bounds.
     * 
     * @param row the row number (1-indexed)
     * @param column the column number (1-indexed)
     * @throws IllegalArgumentException if row or column is out of bounds
     */
    private void validateSeatPosition(int row, int column) {
        if (row < 1 || row > TOTAL_ROWS) {
            throw new IllegalArgumentException("Row must be between 1 and " + TOTAL_ROWS);
        }
        if (column < 1 || column > SEATS_PER_ROW) {
            throw new IllegalArgumentException("Column must be between 1 and " + SEATS_PER_ROW);
        }
    }
    
    /**
     * Books a seat in the theater.
     * 
     * @param row the row number (1-indexed)
     * @param column the column number (1-indexed)
     * @param customerName the name of the customer
     * @return a success message
     * @throws IllegalArgumentException if seat position is invalid
     * @throws IllegalStateException if seat is already booked
     */
    public String bookSeat(int row, int column, String customerName) {
        Seat seat = getSeat(row, column);
        try {
            seat.bookSeat(customerName);
            String bookingRecord = "Booked " + seat.getSeatNumber() + " by " + customerName;
            bookingHistory.add(bookingRecord);
            return "Successfully booked seat " + seat.getSeatNumber() + " for " + customerName;
        } catch (IllegalStateException e) {
            throw new IllegalStateException("Seat " + seat.getSeatNumber() + " is already booked");
        }
    }
    
    /**
     * Cancels a booking for a specific seat.
     * 
     * @param row the row number (1-indexed)
     * @param column the column number (1-indexed)
     * @return a success message
     * @throws IllegalArgumentException if seat position is invalid
     * @throws IllegalStateException if seat is not booked
     */
    public String cancelBooking(int row, int column) {
        Seat seat = getSeat(row, column);
        try {
            String customerName = seat.getBookedBy();
            seat.cancelBooking();
            String cancellationRecord = "Cancelled " + seat.getSeatNumber() + " (was booked by " + customerName + ")";
            bookingHistory.add(cancellationRecord);
            return "Successfully cancelled booking for seat " + seat.getSeatNumber();
        } catch (IllegalStateException e) {
            throw new IllegalStateException("Seat " + seat.getSeatNumber() + " is not booked");
        }
    }
    
    /**
     * Gets the list of available seats.
     * 
     * @return a list of available Seat objects
     */
    public List<Seat> getAvailableSeats() {
        List<Seat> availableSeats = new ArrayList<>();
        for (int row = 0; row < TOTAL_ROWS; row++) {
            for (int col = 0; col < SEATS_PER_ROW; col++) {
                if (!seats[row][col].isBooked()) {
                    availableSeats.add(seats[row][col]);
                }
            }
        }
        return availableSeats;
    }
    
    /**
     * Gets the total number of available seats.
     * 
     * @return the count of available seats
     */
    public int getAvailableSeatCount() {
        return getAvailableSeats().size();
    }
    
    /**
     * Gets the total number of booked seats.
     * 
     * @return the count of booked seats
     */
    public int getBookedSeatCount() {
        return (TOTAL_ROWS * SEATS_PER_ROW) - getAvailableSeatCount();
    }
    
    /**
     * Gets the booking history.
     * 
     * @return a list of booking transactions
     */
    public List<String> getBookingHistory() {
        return new ArrayList<>(bookingHistory);
    }
    
    /**
     * Generates a string representation of the seating chart.
     * Rows are labeled A-E and columns are labeled 1-10.
     * 
     * @return a formatted seating chart string
     */
    public String displaySeatingChart() {
        StringBuilder chart = new StringBuilder();
        chart.append("\n==================== SEATING CHART ====================\n");
        chart.append("Legend: O = Available, X = Booked\n");
        chart.append("     ");
        
        // Display column numbers
        for (int col = 1; col <= SEATS_PER_ROW; col++) {
            chart.append(String.format("%2d ", col));
        }
        chart.append("\n");
        
        // Display rows
        for (int row = 0; row < TOTAL_ROWS; row++) {
            char rowLabel = (char) ('A' + row);
            chart.append(String.format("%c    ", rowLabel));
            for (int col = 0; col < SEATS_PER_ROW; col++) {
                char statusChar = seats[row][col].getStatusChar();
                chart.append(String.format("%c  ", statusChar));
            }
            chart.append("\n");
        }
        
        chart.append("========================================================\n");
        chart.append(String.format("Available Seats: %d | Booked Seats: %d | Occupancy: %.1f%%\n",
                getAvailableSeatCount(), getBookedSeatCount(),
                (double) getBookedSeatCount() / (TOTAL_ROWS * SEATS_PER_ROW) * 100));
        chart.append("========================================================\n");
        
        return chart.toString();
    }
}
