## Hotel Room Reservation System - Quick Start Guide

### Prerequisites
- Java 7 or higher installed
- Terminal/Command Prompt access
- Current directory should be the HotelBooking folder

### Step 1: Compile the Application

Navigate to the HotelBooking directory and run:
```bash
javac *.java
```

This will compile all 5 Java files:
- Customer.java
- Room.java
- Reservation.java
- Hotel.java
- HotelReservationSystem.java

### Step 2: Run the Application

```bash
java HotelReservationSystem
```

The application will start and display the main menu.

### Step 3: Interact with the System

#### Example 1: Book a Room

1. Press `5` to select "Book a Room"
2. Enter customer ID: `CUST001`
3. Enter customer name: `John Smith`
4. Enter email: `john@example.com`
5. Enter phone: `5551234567`
6. Enter room number: `201`
7. Enter check-in date: `25/07/2026`
8. Enter check-out date: `28/07/2026`
9. System confirms booking with Reservation ID

#### Example 2: Search Reservation

1. Press `6` to select "Search Reservations by Name"
2. Enter customer name: `John`
3. System displays all reservations for customers with "John" in their name

#### Example 3: Cancel Reservation

1. Press `7` to select "Cancel a Reservation"
2. Enter the Reservation ID (from booking confirmation)
3. System confirms cancellation

#### Example 4: Check Room Availability

1. Press `4` to select "Check Room Availability"
2. Enter room number: `201`
3. System shows room status (Available/Booked)

#### Example 5: View Hotel Statistics

1. Press `9` to select "Display Hotel Statistics"
2. System shows:
   - Total rooms
   - Available rooms
   - Booked rooms
   - Occupancy rate
   - Total reservations
   - Total revenue

### Available Room Numbers

#### Single Rooms ($75/night)
- 101, 102, 103

#### Double Rooms ($100/night)
- 201, 202, 203

#### Suite Rooms ($150/night)
- 301, 302

### Input Requirements

**Customer ID:**
- Non-empty string

**Customer Name:**
- Non-empty string

**Email:**
- Must contain @ symbol
- Format: name@domain

**Phone Number:**
- Exactly 10 digits

**Dates:**
- Format: dd/MM/yyyy
- Check-out must be after check-in

**Room Number:**
- Must be one of the valid room numbers listed above
- Room must be available (not booked)

### Sample Session Walkthrough

```
=== Hotel Initialized Successfully ===
Hotel: Grand Hotel
Total Rooms: 8

Press Enter to continue...

╔════════════════════════════════════════╗
║  HOTEL ROOM RESERVATION SYSTEM         ║
║  Grand Hotel                            ║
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

Enter your choice (1-10): 2

╔════════════════════════════════════════╗
║       AVAILABLE ROOMS IN HOTEL        ║
╚════════════════════════════════════════╝

Total Available Rooms: 8

Room [Number: 101, Type: Single, Price: $75.00, Status: AVAILABLE]
Room [Number: 102, Type: Single, Price: $75.00, Status: AVAILABLE]
Room [Number: 103, Type: Single, Price: $75.00, Status: AVAILABLE]
Room [Number: 201, Type: Double, Price: $100.00, Status: AVAILABLE]
Room [Number: 202, Type: Double, Price: $100.00, Status: AVAILABLE]
Room [Number: 203, Type: Double, Price: $100.00, Status: AVAILABLE]
Room [Number: 301, Type: Suite, Price: $150.00, Status: AVAILABLE]
Room [Number: 302, Type: Suite, Price: $150.00, Status: AVAILABLE]

Press Enter to continue...
```

### Troubleshooting

**Problem:** "Main class not found" or "Could not find or load main class"
- **Solution:** Make sure you're in the correct directory and the class files are compiled

**Problem:** "Scanner exception" or input errors
- **Solution:** Make sure inputs match the required format
  - Phone: Must be 10 digits
  - Email: Must contain @
  - Dates: Must be dd/MM/yyyy

**Problem:** "Room does not exist"
- **Solution:** Use valid room numbers: 101-103, 201-203, 301-302

**Problem:** "Room is already booked"
- **Solution:** Choose an available room or cancel an existing reservation first

### Features Overview

✅ **8 Pre-configured Rooms** - Single, Double, and Suite types

✅ **Complete Booking System** - Customer info + room selection + date validation

✅ **Search Functionality** - Find reservations by customer name

✅ **Reservation Management** - View, book, and cancel reservations

✅ **Real-time Status** - Immediate confirmation of all operations

✅ **Revenue Tracking** - Automatic price calculation based on nights stayed

✅ **Hotel Statistics** - Occupancy rate and financial reports

✅ **Input Validation** - Prevents invalid data entry

✅ **User-Friendly Menu** - Easy navigation with clear options

### Key Functionality

| Feature | Menu Option | Details |
|---------|------------|---------|
| View Rooms | 1 | See all 8 rooms with details |
| Available Only | 2 | Shows only unbooked rooms |
| Booked Only | 3 | Shows only booked rooms |
| Single Room Status | 4 | Check specific room availability |
| Make Booking | 5 | Complete reservation process |
| Find Reservations | 6 | Search by customer name |
| Cancel Booking | 7 | Cancel existing reservation |
| All Reservations | 8 | View all active bookings |
| Statistics | 9 | View occupancy & revenue |
| Exit | 10 | Close application |

### Example Date Calculations

- Check-in: 25/07/2026, Check-out: 28/07/2026 = 3 nights
- Room rate: $100/night × 3 nights = $300 total

### Notes

- Reservation IDs are system-generated with timestamp
- Same customer can have multiple reservations
- Cancelled reservations free up rooms immediately
- Search is case-insensitive and matches partial names
- Date format is strictly dd/MM/yyyy

### Exit Application

From main menu, select option `10` to exit gracefully.

---

**Happy Booking!**

For detailed API documentation, see README.md
