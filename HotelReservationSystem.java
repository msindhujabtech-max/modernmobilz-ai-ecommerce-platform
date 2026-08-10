import java.util.Scanner;
import java.util.List;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;

/**
 * HotelReservationSystem is the main application class.
 * It provides a menu-driven console interface for hotel room reservation management.
 * 
 * Features:
 * - Display all available rooms
 * - Book a room
 * - Cancel a reservation
 * - Search reservations by customer name
 * - Check room availability
 * - Display booked and available rooms separately
 */
public class HotelReservationSystem {
    // Main hotel instance
    private Hotel hotel;
    // Scanner for user input
    private Scanner scanner;
    // Date formatter for user input
    private SimpleDateFormat dateFormat;

    /**
     * Constructor to initialize the reservation system.
     */
    public HotelReservationSystem() {
        this.hotel = new Hotel("Grand Hotel");
        this.scanner = new Scanner(System.in);
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        initializeHotel();
    }

    /**
     * Initializes the hotel with sample rooms.
     * Creates various room types with different prices.
     */
    private void initializeHotel() {
        // Add single rooms
        hotel.addRoom(new Room("101", "Single", 75.00));
        hotel.addRoom(new Room("102", "Single", 75.00));
        hotel.addRoom(new Room("103", "Single", 75.00));

        // Add double rooms
        hotel.addRoom(new Room("201", "Double", 100.00));
        hotel.addRoom(new Room("202", "Double", 100.00));
        hotel.addRoom(new Room("203", "Double", 100.00));

        // Add suite rooms
        hotel.addRoom(new Room("301", "Suite", 150.00));
        hotel.addRoom(new Room("302", "Suite", 150.00));

        System.out.println("\n=== Hotel Initialized Successfully ===");
        System.out.println("Hotel: " + hotel.getHotelName());
        System.out.println("Total Rooms: " + hotel.getTotalRooms());
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Displays the main menu and handles user navigation.
     */
    public void start() {
        boolean running = true;

        while (running) {
            clearScreen();
            displayMainMenu();
            
            int choice = getIntInput();

            switch (choice) {
                case 1:
                    displayAllRooms();
                    break;
                case 2:
                    displayAvailableRooms();
                    break;
                case 3:
                    displayBookedRooms();
                    break;
                case 4:
                    checkRoomAvailability();
                    break;
                case 5:
                    bookRoom();
                    break;
                case 6:
                    searchReservation();
                    break;
                case 7:
                    cancelReservation();
                    break;
                case 8:
                    displayAllReservations();
                    break;
                case 9:
                    displayHotelStatistics();
                    break;
                case 10:
                    running = false;
                    System.out.println("\n=== Thank you for using Hotel Reservation System ===");
                    break;
                default:
                    System.out.println("\n[ERROR] Invalid choice. Please select a valid option.");
                    pause();
            }
        }

        scanner.close();
    }

    /**
     * Displays the main menu with all available options.
     */
    private void displayMainMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  HOTEL ROOM RESERVATION SYSTEM       ║");
        System.out.println("║  " + hotel.getHotelName() + "                     ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Display All Rooms");
        System.out.println("2. Display Available Rooms");
        System.out.println("3. Display Booked Rooms");
        System.out.println("4. Check Room Availability");
        System.out.println("5. Book a Room");
        System.out.println("6. Search Reservations by Customer Name");
        System.out.println("7. Cancel a Reservation");
        System.out.println("8. Display All Reservations");
        System.out.println("9. Display Hotel Statistics");
        System.out.println("10. Exit");
        System.out.print("\nEnter your choice (1-10): ");
    }

    /**
     * Displays all rooms in the hotel with their details and status.
     */
    private void displayAllRooms() {
        clearScreen();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          ALL ROOMS IN HOTEL           ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        List<Room> rooms = hotel.getAllRooms();

        if (rooms.isEmpty()) {
            System.out.println("[INFO] No rooms available in the hotel.");
        } else {
            for (Room room : rooms) {
                System.out.println(room.toString());
            }
        }

        pause();
    }

    /**
     * Displays only available (unbooked) rooms in the hotel.
     */
    private void displayAvailableRooms() {
        clearScreen();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       AVAILABLE ROOMS IN HOTEL        ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        List<Room> availableRooms = hotel.getAvailableRooms();

        if (availableRooms.isEmpty()) {
            System.out.println("[INFO] No available rooms at this moment.");
        } else {
            System.out.println("Total Available Rooms: " + availableRooms.size() + "\n");
            for (Room room : availableRooms) {
                System.out.println(room.toString());
            }
        }

        pause();
    }

    /**
     * Displays only booked rooms in the hotel.
     */
    private void displayBookedRooms() {
        clearScreen();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║         BOOKED ROOMS IN HOTEL         ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        List<Room> bookedRooms = hotel.getBookedRooms();

        if (bookedRooms.isEmpty()) {
            System.out.println("[INFO] No booked rooms at this moment.");
        } else {
            System.out.println("Total Booked Rooms: " + bookedRooms.size() + "\n");
            for (Room room : bookedRooms) {
                System.out.println(room.toString());
            }
        }

        pause();
    }

    /**
     * Checks and displays the availability status of a specific room.
     */
    private void checkRoomAvailability() {
        clearScreen();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      CHECK ROOM AVAILABILITY          ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        System.out.print("Enter room number: ");
        String roomNumber = scanner.nextLine().trim();

        // Validate room number
        if (roomNumber.isEmpty()) {
            System.out.println("\n[ERROR] Room number cannot be empty.");
            pause();
            return;
        }

        Room room = hotel.getRoomByNumber(roomNumber);

        if (room == null) {
            System.out.println("\n[ERROR] Room number '" + roomNumber + "' does not exist.");
        } else {
            System.out.println("\n" + room.toString());
            if (hotel.isRoomAvailable(roomNumber)) {
                System.out.println("\n[SUCCESS] This room is AVAILABLE for booking.");
            } else {
                System.out.println("\n[INFO] This room is currently BOOKED.");
            }
        }

        pause();
    }

    /**
     * Books a room for a customer.
     * Collects customer information and reservation dates.
     */
    private void bookRoom() {
        clearScreen();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║            BOOK A ROOM                ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // Get customer information
        System.out.print("Enter customer ID: ");
        String customerId = scanner.nextLine().trim();
        if (!isValidInput(customerId)) {
            System.out.println("\n[ERROR] Invalid customer ID.");
            pause();
            return;
        }

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine().trim();
        if (!isValidInput(customerName)) {
            System.out.println("\n[ERROR] Invalid customer name.");
            pause();
            return;
        }

        System.out.print("Enter customer email: ");
        String email = scanner.nextLine().trim();
        if (!isValidEmail(email)) {
            System.out.println("\n[ERROR] Invalid email format.");
            pause();
            return;
        }

        System.out.print("Enter customer phone number: ");
        String phone = scanner.nextLine().trim();
        if (!isValidPhoneNumber(phone)) {
            System.out.println("\n[ERROR] Invalid phone number (must be 10 digits).");
            pause();
            return;
        }

        // Get room information
        System.out.print("\nEnter room number: ");
        String roomNumber = scanner.nextLine().trim();
        if (!isValidInput(roomNumber)) {
            System.out.println("\n[ERROR] Invalid room number.");
            pause();
            return;
        }

        // Check if room exists and is available
        if (!hotel.isRoomAvailable(roomNumber)) {
            if (hotel.getRoomByNumber(roomNumber) == null) {
                System.out.println("\n[ERROR] Room number '" + roomNumber + "' does not exist.");
            } else {
                System.out.println("\n[ERROR] Room number '" + roomNumber + "' is already booked.");
            }
            pause();
            return;
        }

        // Get dates
        System.out.print("Enter check-in date (dd/MM/yyyy): ");
        Date checkInDate = parseDate(scanner.nextLine().trim());
        if (checkInDate == null) {
            System.out.println("\n[ERROR] Invalid date format. Please use dd/MM/yyyy.");
            pause();
            return;
        }

        System.out.print("Enter check-out date (dd/MM/yyyy): ");
        Date checkOutDate = parseDate(scanner.nextLine().trim());
        if (checkOutDate == null) {
            System.out.println("\n[ERROR] Invalid date format. Please use dd/MM/yyyy.");
            pause();
            return;
        }

        // Validate dates
        if (!checkOutDate.after(checkInDate)) {
            System.out.println("\n[ERROR] Check-out date must be after check-in date.");
            pause();
            return;
        }

        // Create customer and book room
        Customer customer = new Customer(customerId, customerName, email, phone);
        String reservationId = hotel.bookRoom(roomNumber, customer, checkInDate, checkOutDate);

        if (reservationId != null) {
            // Get reservation details
            List<Reservation> reservations = hotel.getAllReservations();
            for (Reservation reservation : reservations) {
                if (reservation.getReservationId().equals(reservationId)) {
                    System.out.println("\n╔════════════════════════════════════════╗");
                    System.out.println("║      RESERVATION CONFIRMED!           ║");
                    System.out.println("╚════════════════════════════════════════╝");
                    System.out.println("\n" + reservation.toString());
                    System.out.println("\n[SUCCESS] Room booked successfully!");
                    break;
                }
            }
        } else {
            System.out.println("\n[ERROR] Failed to book room. Please check your input.");
        }

        pause();
    }

    /**
     * Searches for reservations by customer name.
     */
    private void searchReservation() {
        clearScreen();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║    SEARCH RESERVATIONS BY NAME        ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        System.out.print("Enter customer name to search: ");
        String customerName = scanner.nextLine().trim();

        if (customerName.isEmpty()) {
            System.out.println("\n[ERROR] Customer name cannot be empty.");
            pause();
            return;
        }

        List<Reservation> results = hotel.searchReservationsByCustomerName(customerName);

        if (results.isEmpty()) {
            System.out.println("\n[INFO] No reservations found for customer name containing: " + customerName);
        } else {
            System.out.println("\n[SEARCH RESULTS] Found " + results.size() + " reservation(s):\n");
            for (Reservation reservation : results) {
                System.out.println(reservation.toString());
            }
        }

        pause();
    }

    /**
     * Cancels a reservation by reservation ID.
     */
    private void cancelReservation() {
        clearScreen();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      CANCEL A RESERVATION             ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        System.out.print("Enter reservation ID to cancel: ");
        String reservationId = scanner.nextLine().trim();

        if (!isValidInput(reservationId)) {
            System.out.println("\n[ERROR] Invalid reservation ID.");
            pause();
            return;
        }

        if (hotel.cancelReservation(reservationId)) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║   RESERVATION CANCELLED SUCCESSFULLY   ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("\n[SUCCESS] Reservation '" + reservationId + "' has been cancelled.");
            System.out.println("[INFO] The room is now available for booking.");
        } else {
            System.out.println("\n[ERROR] Reservation ID '" + reservationId + "' not found.");
        }

        pause();
    }

    /**
     * Displays all reservations in the hotel.
     */
    private void displayAllReservations() {
        clearScreen();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       ALL RESERVATIONS IN HOTEL       ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        List<Reservation> reservations = hotel.getAllReservations();

        if (reservations.isEmpty()) {
            System.out.println("[INFO] No reservations found.");
        } else {
            System.out.println("Total Reservations: " + reservations.size() + "\n");
            for (Reservation reservation : reservations) {
                System.out.println(reservation.toString());
            }
        }

        pause();
    }

    /**
     * Displays hotel statistics including room counts and occupancy.
     */
    private void displayHotelStatistics() {
        clearScreen();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       HOTEL STATISTICS & REPORT       ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        System.out.println("Hotel Name: " + hotel.getHotelName());
        System.out.println("Total Rooms: " + hotel.getTotalRooms());
        System.out.println("Available Rooms: " + hotel.getAvailableRoomCount());
        System.out.println("Booked Rooms: " + hotel.getBookedRoomCount());

        double occupancyRate = (double) hotel.getBookedRoomCount() / hotel.getTotalRooms() * 100;
        System.out.println("Occupancy Rate: " + String.format("%.2f", occupancyRate) + "%");

        System.out.println("\nTotal Reservations: " + hotel.getAllReservations().size());

        double totalRevenue = 0.0;
        for (Reservation reservation : hotel.getAllReservations()) {
            totalRevenue += reservation.getTotalPrice();
        }
        System.out.println("Total Revenue: $" + String.format("%.2f", totalRevenue));

        pause();
    }

    /**
     * Validates if a string input is not empty.
     *
     * @param input the input to validate
     * @return true if input is valid, false otherwise
     */
    private boolean isValidInput(String input) {
        return input != null && !input.isEmpty();
    }

    /**
     * Validates email format.
     *
     * @param email the email to validate
     * @return true if email is valid, false otherwise
     */
    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    /**
     * Validates phone number (must be 10 digits).
     *
     * @param phone the phone number to validate
     * @return true if phone number is valid, false otherwise
     */
    private boolean isValidPhoneNumber(String phone) {
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        return phone.matches("^\\d{10}$");
    }

    /**
     * Parses a date string in format dd/MM/yyyy.
     *
     * @param dateString the date string to parse
     * @return the parsed Date object, or null if parsing fails
     */
    private Date parseDate(String dateString) {
        try {
            return dateFormat.parse(dateString);
        } catch (ParseException e) {
            return null;
        }
    }

    /**
     * Gets integer input from user with validation.
     *
     * @return the integer entered by user
     */
    private int getIntInput() {
        try {
            int input = Integer.parseInt(scanner.nextLine().trim());
            return input;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Clears the console screen.
     */
    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    /**
     * Pauses execution and waits for user to press Enter.
     */
    private void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    /**
     * Main method - Entry point of the application.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        HotelReservationSystem system = new HotelReservationSystem();
        system.start();
    }
}
