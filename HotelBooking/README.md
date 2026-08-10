# Hotel Room Reservation System

A complete Java 7 console-based application for managing hotel room reservations.

## Overview

This is a menu-driven Hotel Room Reservation System that allows users to:
- Display all available rooms
- Book a room
- Cancel a reservation
- Search reservations by customer name
- Check room availability
- Display booked and available rooms separately
- View all reservations
- View hotel statistics

## Project Structure

The system consists of 5 main classes:

### 1. **Room.java**
Represents a hotel room with the following properties:
- Room Number (unique identifier)
- Room Type (Single, Double, Suite)
- Price Per Night
- Booking Status (booked/available)

Key Methods:
- `getRoomNumber()` - Get room identifier
- `getRoomType()` - Get room classification
- `getPricePerNight()` - Get nightly rate
- `isBooked()` - Check availability
- `setBooked(boolean)` - Update booking status

### 2. **Customer.java**
Represents a hotel customer with the following information:
- Customer ID
- Name
- Email
- Phone Number

Key Methods:
- Getters for all customer properties
- `toString()` - Display customer details
- `equals()` and `hashCode()` - Compare customers

### 3. **Reservation.java**
Represents a room reservation made by a customer:
- Reservation ID (unique identifier)
- Customer information
- Room reference
- Check-in Date
- Check-out Date
- Total Price (automatically calculated)
- Reservation Date

Key Methods:
- `calculateTotalPrice()` - Compute total cost based on nights and room rate
- Getters for all reservation properties
- `toString()` - Display reservation details

### 4. **Hotel.java**
Core business logic for hotel operations:
- Manages room inventory (HashMap for fast lookup)
- Manages all reservations (ArrayList)

Key Methods:
- `addRoom(Room)` - Add new room to inventory
- `bookRoom(String, Customer, Date, Date)` - Book a room
- `cancelReservation(String)` - Cancel a reservation
- `getAvailableRooms()` - Get list of available rooms
- `getBookedRooms()` - Get list of booked rooms
- `getAllRooms()` - Get all rooms
- `searchReservationsByCustomerName(String)` - Search reservations
- `isRoomAvailable(String)` - Check single room availability
- `getRoomByNumber(String)` - Get room details
- `getAllReservations()` - Get all reservations
- `getTotalRooms()` - Get room count
- `getAvailableRoomCount()` - Count available rooms
- `getBookedRoomCount()` - Count booked rooms

### 5. **HotelReservationSystem.java**
Main application class with console interface:
- Menu-driven user interface
- Input validation (email, phone number, dates)
- Display functions for all operations

## Data Collections Used

- **HashMap<String, Room>** - Fast room lookup by room number
- **ArrayList<Reservation>** - Store all reservations
- **ArrayList<Room>** - Return lists of rooms for display

## Compilation Instructions

### Compile All Files:
```bash
javac *.java
```

### Run the Application:
```bash
java HotelReservationSystem
```

## Usage

### Main Menu Options:

1. **Display All Rooms** - Shows all rooms with status
2. **Display Available Rooms** - Shows only unbooked rooms
3. **Display Booked Rooms** - Shows only booked rooms
4. **Check Room Availability** - Check specific room status
5. **Book a Room** - Create new reservation
6. **Search Reservations by Name** - Find reservations by customer name
7. **Cancel a Reservation** - Cancel existing reservation
8. **Display All Reservations** - View all active reservations
9. **Display Hotel Statistics** - View occupancy and revenue
10. **Exit** - Exit the application

## Hotel Configuration

The system initializes with the following rooms:

**Single Rooms (3 rooms):**
- Room 101, 102, 103 - $75.00 per night

**Double Rooms (3 rooms):**
- Room 201, 202, 203 - $100.00 per night

**Suite Rooms (2 rooms):**
- Room 301, 302 - $150.00 per night

**Total: 8 rooms**

## Input Validation

The system validates:
- **Customer ID** - Not empty
- **Customer Name** - Not empty
- **Email** - Valid email format (contains @)
- **Phone Number** - Exactly 10 digits
- **Room Number** - Must exist and be available
- **Check-in/Check-out Dates** - Format: dd/MM/yyyy, check-out must be after check-in

## Example Booking Process

1. Select "Book a Room" from menu
2. Enter customer details:
   - Customer ID: CUST001
   - Name: John Smith
   - Email: john@example.com
   - Phone: 5551234567
3. Enter room details:
   - Room Number: 201
   - Check-in Date: 25/07/2026
   - Check-out Date: 28/07/2026
4. System calculates total: 3 nights × $100 = $300
5. Reservation ID generated: RES{timestamp}

## Reservation Search

- Search is case-insensitive
- Performs partial matching
- Example: Search "John" finds "John Smith"

## Features

✅ Modular Design - Each class has single responsibility
✅ Collections Usage - HashMap and ArrayList for data storage
✅ Input Validation - Comprehensive validation for all inputs
✅ Error Handling - Clear error messages
✅ Well-Commented Code - Javadoc comments throughout
✅ Menu-Driven Interface - Easy navigation
✅ Real-Time Status - Immediate booking confirmation
✅ Revenue Calculation - Automatic total price calculation
✅ Java 7 Compatible - No Java 8+ features

## Java Version

Compatible with Java 7 and above. Does NOT use:
- Lambda expressions
- Streams API
- Module system
- Var keyword

## Technology Stack

- **Language:** Java 7+
- **Collections:** HashMap, ArrayList
- **Date Handling:** java.util.Date, SimpleDateFormat
- **I/O:** Scanner for console input

## Notes

- Reservation IDs are automatically generated using timestamp
- Rooms remain booked until explicitly cancelled
- System supports multiple reservations for the same customer
- Email format validation: must contain '@' symbol
- Phone numbers must be exactly 10 digits
- Dates must be in dd/MM/yyyy format

## Running Without Maven/Gradle

This is a standalone console application with no external dependencies.
Simply compile with `javac` and run with `java` command.

No build tool configuration required!

## License

Educational Project - Hotel Management System

---

**Version:** 1.0
**Date:** July 22, 2026
