import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * HotelReservationSystem is the main application class for Java 17.
 * Uses text blocks, var keyword, enhanced switch, and modern features.
 */
public class HotelReservationSystem_Java17 {
    private final Hotel_Java17 hotel;
    private final Scanner scanner;
    private final DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /**
     * Constructor to initialize the reservation system.
     */
    public HotelReservationSystem_Java17() {
        this.hotel = new Hotel_Java17("Grand Hotel");
        this.scanner = new Scanner(System.in);
        initializeHotel();
    }

    /**
     * Initializes the hotel with sample rooms.
     */
    private void initializeHotel() {
        // Add single rooms
        hotel.addRoom(new Room_Java17("101", "Single", 75.00, false));
        hotel.addRoom(new Room_Java17("102", "Single", 75.00, false));
        hotel.addRoom(new Room_Java17("103", "Single", 75.00, false));

        // Add double rooms
        hotel.addRoom(new Room_Java17("201", "Double", 100.00, false));
        hotel.addRoom(new Room_Java17("202", "Double", 100.00, false));
        hotel.addRoom(new Room_Java17("203", "Double", 100.00, false));

        // Add suite rooms
        hotel.addRoom(new Room_Java17("301", "Suite", 150.00, false));
        hotel.addRoom(new Room_Java17("302", "Suite", 150.00, false));

        // Using text block (Java 17 feature)
        System.out.println("""
                
                === Hotel Initialized Successfully ===
                Hotel: %s
                Total Rooms: %d
                
                Press Enter to continue...
                """.formatted(hotel.getHotelName(), hotel.getTotalRooms()));
        scanner.nextLine();
    }

    /**
     * Displays the main menu and handles user navigation.
     */
    public void start() {
        var running = true;

        while (running) {
            clearScreen();
            displayMainMenu();

            var choice = getIntInput();

            // Java 17 enhanced switch expression
            running = switch (choice) {
                case 1 -> {
                    displayAllRooms();
                    yield true;
                }
                case 2 -> {
                    displayAvailableRooms();
                    yield true;
                }
                case 3 -> {
                    displayBookedRooms();
                    yield true;
                }
                case 4 -> {
                    checkRoomAvailability();
                    yield true;
                }
                case 5 -> {
                    bookRoom();
                    yield true;
                }
                case 6 -> {
                    searchReservation();
                    yield true;
                }
                case 7 -> {
                    cancelReservation();
                    yield true;
                }
                case 8 -> {
                    displayAllReservations();
                    yield true;
                }
                case 9 -> {
                    displayHotelStatistics();
                    yield true;
                }
                case 10 -> {
                    System.out.println("\n=== Thank you for using Hotel Reservation System ===");
                    yield false;
                }
                default -> {
                    System.out.println("\n[ERROR] Invalid choice. Please select a valid option.");
                    pause();
                    yield true;
                }
            };
        }

        scanner.close();
    }

    /**
     * Displays the main menu using text block (Java 17 feature).
     */
    private void displayMainMenu() {
        System.out.println("""
                ╔════════════════════════════════════════╗
                ║  HOTEL ROOM RESERVATION SYSTEM       ║
                ║  %s%s║
                ╚════════════════════════════════════════╝
                
                --- Main Menu ---
                1. Display All Rooms
                2. Display Available Rooms
                3. Display Booked Rooms
                4. Check Room Availability
                5. Book a Room
                6. Search Reservations by Customer Name
                7. Cancel a Reservation
                8. Display All Reservations
                9. Display Hotel Statistics
                10. Exit
                
                Enter your choice (1-10): """
                .formatted(hotel.getHotelName(), " ".repeat(21 - hotel.getHotelName().length())));
    }

    /**
     * Displays all rooms in the hotel.
     */
    private void displayAllRooms() {
        clearScreen();
        System.out.println("""
                
                ╔════════════════════════════════════════╗
                ║          ALL ROOMS IN HOTEL           ║
                ╚════════════════════════════════════════╝
                """);

        var rooms = hotel.getAllRooms();
        if (rooms.isEmpty()) {
            System.out.println("[INFO] No rooms available in the hotel.");
        } else {
            rooms.forEach(System.out::println);
        }

        pause();
    }

    /**
     * Displays only available rooms using streams.
     */
    private void displayAvailableRooms() {
        clearScreen();
        System.out.println("""
                
                ╔════════════════════════════════════════╗
                ║       AVAILABLE ROOMS IN HOTEL        ║
                ╚════════════════════════════════════════╝
                """);

        var availableRooms = hotel.getAvailableRooms();
        if (availableRooms.isEmpty()) {
            System.out.println("[INFO] No available rooms at this moment.");
        } else {
            System.out.println("Total Available Rooms: " + availableRooms.size() + "\n");
            availableRooms.forEach(System.out::println);
        }

        pause();
    }

    /**
     * Displays only booked rooms using streams.
     */
    private void displayBookedRooms() {
        clearScreen();
        System.out.println("""
                
                ╔════════════════════════════════════════╗
                ║         BOOKED ROOMS IN HOTEL         ║
                ╚════════════════════════════════════════╝
                """);

        var bookedRooms = hotel.getBookedRooms();
        if (bookedRooms.isEmpty()) {
            System.out.println("[INFO] No booked rooms at this moment.");
        } else {
            System.out.println("Total Booked Rooms: " + bookedRooms.size() + "\n");
            bookedRooms.forEach(System.out::println);
        }

        pause();
    }

    /**
     * Checks and displays the availability status of a specific room.
     */
    private void checkRoomAvailability() {
        clearScreen();
        System.out.println("""
                
                ╔════════════════════════════════════════╗
                ║      CHECK ROOM AVAILABILITY          ║
                ╚════════════════════════════════════════╝
                """);

        System.out.print("Enter room number: ");
        var roomNumber = scanner.nextLine().trim();

        if (roomNumber.isBlank()) {
            System.out.println("\n[ERROR] Room number cannot be empty.");
            pause();
            return;
        }

        var room = hotel.getRoomByNumber(roomNumber);

        // Java 17 pattern matching (instanceof with pattern)
        if (room != null) {
            System.out.println("\n" + room);
            System.out.println(hotel.isRoomAvailable(roomNumber)
                    ? "\n[SUCCESS] This room is AVAILABLE for booking."
                    : "\n[INFO] This room is currently BOOKED.");
        } else {
            System.out.println("\n[ERROR] Room number '" + roomNumber + "' does not exist.");
        }

        pause();
    }

    /**
     * Books a room for a customer.
     */
    private void bookRoom() {
        clearScreen();
        System.out.println("""
                
                ╔════════════════════════════════════════╗
                ║            BOOK A ROOM                ║
                ╚════════════════════════════════════════╝
                """);

        // Get customer information
        System.out.print("Enter customer ID: ");
        var customerId = scanner.nextLine().trim();
        if (customerId.isBlank()) {
            System.out.println("\n[ERROR] Invalid customer ID.");
            pause();
            return;
        }

        System.out.print("Enter customer name: ");
        var customerName = scanner.nextLine().trim();
        if (customerName.isBlank()) {
            System.out.println("\n[ERROR] Invalid customer name.");
            pause();
            return;
        }

        System.out.print("Enter customer email: ");
        var email = scanner.nextLine().trim();
        if (!isValidEmail(email)) {
            System.out.println("\n[ERROR] Invalid email format.");
            pause();
            return;
        }

        System.out.print("Enter customer phone number: ");
        var phone = scanner.nextLine().trim();
        if (!isValidPhoneNumber(phone)) {
            System.out.println("\n[ERROR] Invalid phone number (must be 10 digits).");
            pause();
            return;
        }

        // Get room information
        System.out.print("\nEnter room number: ");
        var roomNumber = scanner.nextLine().trim();
        if (roomNumber.isBlank()) {
            System.out.println("\n[ERROR] Invalid room number.");
            pause();
            return;
        }

        if (!hotel.isRoomAvailable(roomNumber)) {
            var roomMsg = hotel.getRoomByNumber(roomNumber) == null
                    ? "\n[ERROR] Room number '" + roomNumber + "' does not exist."
                    : "\n[ERROR] Room number '" + roomNumber + "' is already booked.";
            System.out.println(roomMsg);
            pause();
            return;
        }

        // Get dates
        System.out.print("Enter check-in date (dd/MM/yyyy): ");
        var checkInDate = parseDate(scanner.nextLine().trim());
        if (checkInDate == null) {
            System.out.println("\n[ERROR] Invalid date format. Please use dd/MM/yyyy.");
            pause();
            return;
        }

        System.out.print("Enter check-out date (dd/MM/yyyy): ");
        var checkOutDate = parseDate(scanner.nextLine().trim());
        if (checkOutDate == null) {
            System.out.println("\n[ERROR] Invalid date format. Please use dd/MM/yyyy.");
            pause();
            return;
        }

        if (!checkOutDate.isAfter(checkInDate)) {
            System.out.println("\n[ERROR] Check-out date must be after check-in date.");
            pause();
            return;
        }

        // Create customer and book room
        try {
            var customer = new Customer_Java17(customerId, customerName, email, phone);
            var reservationId = hotel.bookRoom(roomNumber, customer, checkInDate, checkOutDate);

            if (reservationId != null) {
                var reservations = hotel.getAllReservations();
                var reservation = reservations.stream()
                        .filter(r -> r.reservationId().equals(reservationId))
                        .findFirst();

                if (reservation.isPresent()) {
                    System.out.println("""
                            
                            ╔════════════════════════════════════════╗
                            ║      RESERVATION CONFIRMED!           ║
                            ╚════════════════════════════════════════╝
                            
                            %s
                            
                            [SUCCESS] Room booked successfully!
                            """.formatted(reservation.get()));
                }
            } else {
                System.out.println("\n[ERROR] Failed to book room. Please check your input.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        }

        pause();
    }

    /**
     * Searches for reservations by customer name using streams.
     */
    private void searchReservation() {
        clearScreen();
        System.out.println("""
                
                ╔════════════════════════════════════════╗
                ║    SEARCH RESERVATIONS BY NAME        ║
                ╚════════════════════════════════════════╝
                """);

        System.out.print("Enter customer name to search: ");
        var customerName = scanner.nextLine().trim();

        if (customerName.isBlank()) {
            System.out.println("\n[ERROR] Customer name cannot be empty.");
            pause();
            return;
        }

        var results = hotel.searchReservationsByCustomerName(customerName);

        if (results.isEmpty()) {
            System.out.println("\n[INFO] No reservations found for customer name containing: " + customerName);
        } else {
            System.out.println("\n[SEARCH RESULTS] Found " + results.size() + " reservation(s):\n");
            results.forEach(System.out::println);
        }

        pause();
    }

    /**
     * Cancels a reservation by reservation ID.
     */
    private void cancelReservation() {
        clearScreen();
        System.out.println("""
                
                ╔════════════════════════════════════════╗
                ║      CANCEL A RESERVATION             ║
                ╚════════════════════════════════════════╝
                """);

        System.out.print("Enter reservation ID to cancel: ");
        var reservationId = scanner.nextLine().trim();

        if (reservationId.isBlank()) {
            System.out.println("\n[ERROR] Invalid reservation ID.");
            pause();
            return;
        }

        if (hotel.cancelReservation(reservationId)) {
            System.out.println("""
                    
                    ╔════════════════════════════════════════╗
                    ║   RESERVATION CANCELLED SUCCESSFULLY   ║
                    ╚════════════════════════════════════════╝
                    
                    [SUCCESS] Reservation '%s' has been cancelled.
                    [INFO] The room is now available for booking.
                    """.formatted(reservationId));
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
        System.out.println("""
                
                ╔════════════════════════════════════════╗
                ║       ALL RESERVATIONS IN HOTEL       ║
                ╚════════════════════════════════════════╝
                """);

        var reservations = hotel.getAllReservations();
        if (reservations.isEmpty()) {
            System.out.println("[INFO] No reservations found.");
        } else {
            System.out.println("Total Reservations: " + reservations.size() + "\n");
            reservations.forEach(System.out::println);
        }

        pause();
    }

    /**
     * Displays hotel statistics using streams.
     */
    private void displayHotelStatistics() {
        clearScreen();
        System.out.println("""
                
                ╔════════════════════════════════════════╗
                ║       HOTEL STATISTICS & REPORT       ║
                ╚════════════════════════════════════════╝
                """);

        var totalRooms = hotel.getTotalRooms();
        var bookedRooms = hotel.getBookedRoomCount();
        var occupancyRate = (double) bookedRooms / totalRooms * 100;
        var totalRevenue = hotel.getTotalRevenue();

        System.out.println("""
                Hotel Name: %s
                Total Rooms: %d
                Available Rooms: %d
                Booked Rooms: %d
                Occupancy Rate: %.2f%%
                
                Total Reservations: %d
                Total Revenue: $%.2f
                """.formatted(
                hotel.getHotelName(),
                totalRooms,
                hotel.getAvailableRoomCount(),
                bookedRooms,
                occupancyRate,
                hotel.getAllReservations().size(),
                totalRevenue));

        pause();
    }

    /**
     * Validates email format using regex pattern.
     *
     * @param email the email to validate
     * @return true if email is valid
     */
    private boolean isValidEmail(String email) {
        return email != null && !email.isBlank() && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    /**
     * Validates phone number (must be 10 digits).
     *
     * @param phone the phone number to validate
     * @return true if phone number is valid
     */
    private boolean isValidPhoneNumber(String phone) {
        return phone != null && !phone.isBlank() && phone.matches("^\\d{10}$");
    }

    /**
     * Parses a date string using LocalDate and DateTimeFormatter.
     *
     * @param dateString the date string to parse
     * @return the parsed LocalDate, or null if parsing fails
     */
    private LocalDate parseDate(String dateString) {
        try {
            return LocalDate.parse(dateString, dateFormat);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /**
     * Gets integer input from user with validation using var keyword.
     *
     * @return the integer entered by user
     */
    private int getIntInput() {
        try {
            var input = Integer.parseInt(scanner.nextLine().trim());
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
     * Main method - Entry point of the application (Java 17 version).
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        var system = new HotelReservationSystem_Java17();
        system.start();
    }
}
