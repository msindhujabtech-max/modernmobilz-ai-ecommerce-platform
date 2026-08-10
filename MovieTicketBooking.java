import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Main application class for the Movie Ticket Booking System.
 * Provides a menu-driven console interface for booking and managing theater seats.
 * 
 * Usage: java MovieTicketBooking
 */
public class MovieTicketBooking {
    
    private final Theater theater;
    private final Scanner scanner;
    private boolean isRunning;
    
    /**
     * Constructor initializes the theater and scanner for user input.
     */
    public MovieTicketBooking() {
        this.theater = new Theater();
        this.scanner = new Scanner(System.in);
        this.isRunning = true;
    }
    
    /**
     * Main entry point of the application.
     * Displays welcome message and starts the main menu loop.
     */
    public void start() {
        displayWelcomeMessage();
        mainMenu();
        scanner.close();
        displayExitMessage();
    }
    
    /**
     * Displays the welcome message.
     */
    private void displayWelcomeMessage() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║    WELCOME TO MOVIE TICKET BOOKING SYSTEM          ║");
        System.out.println("║    Theater Capacity: 5 Rows × 10 Seats per Row    ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
    }
    
    /**
     * Displays the exit message.
     */
    private void displayExitMessage() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║         Thank you for using our system!            ║");
        System.out.println("║              Have a great movie!                   ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");
    }
    
    /**
     * Main menu loop that displays options and processes user choices.
     */
    private void mainMenu() {
        while (isRunning) {
            displayMainMenu();
            int choice = getMenuChoice(1, 5);
            
            switch (choice) {
                case 1:
                    viewAvailableSeats();
                    break;
                case 2:
                    bookSeats();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    displayFullSeatingChart();
                    break;
                case 5:
                    isRunning = false;
                    System.out.println("Exiting application...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    /**
     * Displays the main menu options.
     */
    private void displayMainMenu() {
        System.out.println("\n┌────── MAIN MENU ──────┐");
        System.out.println("│ 1. View Available Seats");
        System.out.println("│ 2. Book Seat(s)");
        System.out.println("│ 3. Cancel Booking");
        System.out.println("│ 4. Display Seating Chart");
        System.out.println("│ 5. Exit");
        System.out.println("└──────────────────────┘");
        System.out.print("Enter your choice (1-5): ");
    }
    
    /**
     * Displays all available seats in the theater.
     */
    private void viewAvailableSeats() {
        List<Seat> availableSeats = theater.getAvailableSeats();
        
        if (availableSeats.isEmpty()) {
            System.out.println("\n✗ No available seats at this time.");
            return;
        }
        
        System.out.println("\n────────── AVAILABLE SEATS ──────────");
        System.out.println("Total Available: " + availableSeats.size());
        System.out.println("Seats (in seat number format - e.g., A1, B5):");
        
        // Display seats in organized rows
        StringBuilder availableList = new StringBuilder();
        for (int row = 1; row <= theater.getTotalRows(); row++) {
            availableList.append("Row ").append((char)('A' + row - 1)).append(": ");
            boolean hasSeats = false;
            for (Seat seat : availableSeats) {
                if (seat.getRow() == row) {
                    availableList.append(seat.getSeatNumber()).append(" ");
                    hasSeats = true;
                }
            }
            if (hasSeats) {
                availableList.append("\n");
            }
        }
        System.out.println(availableList);
        System.out.println("─────────────────────────────────────");
    }
    
    /**
     * Handles the process of booking one or more seats.
     */
    private void bookSeats() {
        System.out.println("\n────────── BOOK SEATS ──────────");
        
        String customerName = getCustomerName();
        if (customerName == null) {
            return;
        }
        
        boolean bookMore = true;
        int successfulBookings = 0;
        
        while (bookMore) {
            int[] position = getSeatPosition();
            if (position == null) {
                break;
            }
            
            int row = position[0];
            int column = position[1];
            
            try {
                String message = theater.bookSeat(row, column, customerName);
                System.out.println("✓ " + message);
                successfulBookings++;
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("✗ Error: " + e.getMessage());
            }
            
            if (successfulBookings > 0) {
                System.out.print("\nBook another seat? (y/n): ");
                String response = scanner.nextLine().trim().toLowerCase();
                bookMore = response.equals("y");
            } else {
                bookMore = false;
            }
        }
        
        if (successfulBookings > 0) {
            System.out.println("\n✓ Successfully booked " + successfulBookings + " seat(s) for " + customerName);
        }
    }
    
    /**
     * Handles the process of canceling a booking.
     */
    private void cancelBooking() {
        System.out.println("\n────────── CANCEL BOOKING ──────────");
        
        int[] position = getSeatPosition();
        if (position == null) {
            return;
        }
        
        int row = position[0];
        int column = position[1];
        
        try {
            String message = theater.cancelBooking(row, column);
            System.out.println("✓ " + message);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    /**
     * Displays the full seating chart of the theater.
     */
    private void displayFullSeatingChart() {
        System.out.println(theater.displaySeatingChart());
    }
    
    /**
     * Gets a valid customer name from the user.
     * 
     * @return the customer name, or null if user wants to cancel
     */
    private String getCustomerName() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            System.out.println("✗ Customer name cannot be empty.");
            return null;
        }
        
        if (name.length() > 50) {
            System.out.println("✗ Customer name is too long (max 50 characters).");
            return null;
        }
        
        return name;
    }
    
    /**
     * Gets valid seat position (row and column) from the user.
     * Row should be A-E, Column should be 1-10.
     * 
     * @return an array [row, column] in 1-indexed format, or null if invalid
     */
    private int[] getSeatPosition() {
        System.out.print("Enter seat position (format: A1, B5, etc.) or 'cancel': ");
        String input = scanner.nextLine().trim().toUpperCase();
        
        if (input.equals("CANCEL")) {
            System.out.println("Operation cancelled.");
            return null;
        }
        
        if (!isValidSeatFormat(input)) {
            System.out.println("✗ Invalid format. Please use format like A1, B5, etc.");
            return null;
        }
        
        char rowChar = input.charAt(0);
        int row = rowChar - 'A' + 1;
        int column = Integer.parseInt(input.substring(1));
        
        if (row < 1 || row > theater.getTotalRows()) {
            System.out.println("✗ Row must be between A and " + (char)('A' + theater.getTotalRows() - 1));
            return null;
        }
        
        if (column < 1 || column > theater.getSeatsPerRow()) {
            System.out.println("✗ Column must be between 1 and " + theater.getSeatsPerRow());
            return null;
        }
        
        return new int[]{row, column};
    }
    
    /**
     * Validates the seat format (e.g., A1, B5, E10).
     * 
     * @param input the input string to validate
     * @return true if the format is valid, false otherwise
     */
    private boolean isValidSeatFormat(String input) {
        if (input.length() < 2 || input.length() > 3) {
            return false;
        }
        
        char firstChar = input.charAt(0);
        if (firstChar < 'A' || firstChar > 'E') {
            return false;
        }
        
        try {
            int number = Integer.parseInt(input.substring(1));
            return number >= 1 && number <= theater.getSeatsPerRow();
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Gets a valid menu choice from the user within the specified range.
     * 
     * @param min minimum valid choice
     * @param max maximum valid choice
     * @return the user's choice
     */
    private int getMenuChoice(int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);
                
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.print("✗ Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("✗ Invalid input. Please enter a valid number: ");
            } catch (InputMismatchException e) {
                System.out.print("✗ Invalid input. Please try again: ");
                scanner.nextLine(); // Clear the buffer
            }
        }
    }
    
    /**
     * Main method to start the application.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        MovieTicketBooking application = new MovieTicketBooking();
        application.start();
    }
}
