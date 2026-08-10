## Hotel Room Reservation System - Architecture & Design

### Project Overview

This is a complete, standalone Java 7 console application for hotel room reservation management.

### Technology Stack

- **Language:** Java 7 (no Java 8+ features)
- **Build System:** None (standalone compilation)
- **Collections Framework:** HashMap, ArrayList
- **Date/Time:** java.util.Date, SimpleDateFormat
- **I/O:** Scanner (console-based)

### Class Diagram & Relationships

```
┌─────────────────────────┐
│   HotelReservationSystem│
│   (Main Application)    │
├─────────────────────────┤
│ - hotel: Hotel          │
│ - scanner: Scanner      │
│ - dateFormat: SDF       │
└─────────────┬───────────┘
              │ uses
              ▼
┌─────────────────────────┐
│      Hotel              │
│   (Business Logic)      │
├─────────────────────────┤
│ - hotelName: String     │
│ - rooms: Map            │
│ - reservations: List    │
└─────────────┬───────────┘
         ┌────┴───┐
         │        │
         ▼        ▼
    ┌────────┐ ┌────────────┐
    │ Room   │ │ Reservation│
    ├────────┤ ├────────────┤
    │ -roomNo│ │ -resId     │
    │ -type  │ │ -customer  │
    │ -price │ │ -room      │
    │ -status│ │ -checkIn   │
    └────────┘ │ -checkOut  │
               │ -total     │
               └───┬────────┘
                   │ uses
                   ▼
            ┌────────────────┐
            │  Customer      │
            ├────────────────┤
            │ -customerId    │
            │ -name          │
            │ -email         │
            │ -phoneNumber   │
            └────────────────┘
```

### File Structure

```
HotelBooking/
├── Customer.java              (98 lines)   - Customer entity
├── Room.java                  (83 lines)   - Room entity
├── Reservation.java           (128 lines)  - Reservation entity
├── Hotel.java                 (264 lines)  - Core business logic
├── HotelReservationSystem.java (556 lines) - Main application & UI
├── README.md                  - Full documentation
├── QUICK_START.md             - Quick start guide
└── ARCHITECTURE.md            - This file
```

### Class Descriptions

#### 1. Customer.java (98 lines)

**Purpose:** Represents a hotel customer

**Attributes:**
- `customerId: String` - Unique customer identifier
- `name: String` - Customer's full name
- `email: String` - Email address
- `phoneNumber: String` - Contact phone number

**Key Methods:**
```java
public Customer(String customerId, String name, String email, String phoneNumber)
public String getCustomerId()
public String getName()
public String getEmail()
public String getPhoneNumber()
@Override public String toString()
@Override public boolean equals(Object o)
@Override public int hashCode()
```

**Features:**
- Immutable once created
- Equality based on name (case-insensitive)
- Hash code based on name
- Formatted output

---

#### 2. Room.java (83 lines)

**Purpose:** Represents a hotel room

**Attributes:**
- `roomNumber: String` - Unique room identifier (e.g., "201")
- `roomType: String` - Type classification (Single, Double, Suite)
- `pricePerNight: double` - Nightly rate
- `isBooked: boolean` - Current booking status

**Key Methods:**
```java
public Room(String roomNumber, String roomType, double pricePerNight)
public String getRoomNumber()
public String getRoomType()
public double getPricePerNight()
public boolean isBooked()
public void setBooked(boolean booked)
@Override public String toString()
```

**Features:**
- Status can be toggled (available/booked)
- Formatted price display ($X.XX)
- Status display in toString()
- Immutable room details (number, type, price)

---

#### 3. Reservation.java (128 lines)

**Purpose:** Represents a room reservation

**Attributes:**
- `reservationId: String` - Unique reservation identifier
- `customer: Customer` - Reference to customer
- `room: Room` - Reference to booked room
- `checkInDate: Date` - Check-in date
- `checkOutDate: Date` - Check-out date
- `totalPrice: double` - Calculated total cost
- `reservationDate: Date` - When reservation was made

**Key Methods:**
```java
public Reservation(String reservationId, Customer customer, Room room, 
                   Date checkInDate, Date checkOutDate)
private double calculateTotalPrice()
public String getReservationId()
public Customer getCustomer()
public Room getRoom()
public Date getCheckInDate()
public Date getCheckOutDate()
public double getTotalPrice()
public Date getReservationDate()
@Override public String toString()
```

**Features:**
- Automatic total price calculation
- Duration: (checkOut - checkIn) / (1000*60*60*24) days
- Total: days × room.pricePerNight
- Formatted date output (dd/MM/yyyy)
- All data read-only after creation

---

#### 4. Hotel.java (264 lines)

**Purpose:** Core business logic for hotel operations

**Attributes:**
- `hotelName: String` - Name of the hotel
- `rooms: HashMap<String, Room>` - Room inventory (key: room number)
- `reservations: ArrayList<Reservation>` - All reservations

**Key Methods:**
```java
public Hotel(String hotelName)
public boolean addRoom(Room room)
public String bookRoom(String roomNumber, Customer customer, 
                       Date checkInDate, Date checkOutDate)
private boolean isValidBooking(String roomNumber, Date checkInDate, Date checkOutDate)
public boolean cancelReservation(String reservationId)
public List<Room> getAvailableRooms()
public List<Room> getBookedRooms()
public List<Room> getAllRooms()
public List<Reservation> searchReservationsByCustomerName(String customerName)
public boolean isRoomAvailable(String roomNumber)
public Room getRoomByNumber(String roomNumber)
public List<Reservation> getAllReservations()
public int getTotalRooms()
public int getAvailableRoomCount()
public int getBookedRoomCount()
```

**Features:**
- HashMap for O(1) room lookup
- ArrayList for reservations (iterate for search)
- Validates all bookings before creation
- Case-insensitive search
- Partial name matching in search
- Prevents duplicate room numbers
- Null checks on all inputs

---

#### 5. HotelReservationSystem.java (556 lines)

**Purpose:** Main application with menu-driven console interface

**Attributes:**
- `hotel: Hotel` - Hotel instance
- `scanner: Scanner` - Console input reader
- `dateFormat: SimpleDateFormat` - Date formatter (dd/MM/yyyy)

**Menu Options:**
1. Display All Rooms
2. Display Available Rooms
3. Display Booked Rooms
4. Check Room Availability
5. Book a Room
6. Search Reservations by Name
7. Cancel a Reservation
8. Display All Reservations
9. Display Hotel Statistics
10. Exit

**Key Methods:**
```java
public HotelReservationSystem()
private void initializeHotel()  // Adds 8 sample rooms
public void start()             // Main menu loop
private void displayMainMenu()
private void displayAllRooms()
private void displayAvailableRooms()
private void displayBookedRooms()
private void checkRoomAvailability()
private void bookRoom()
private void searchReservation()
private void cancelReservation()
private void displayAllReservations()
private void displayHotelStatistics()
private boolean isValidInput(String input)
private boolean isValidEmail(String email)
private boolean isValidPhoneNumber(String phone)
private Date parseDate(String dateString)
private int getIntInput()
private void clearScreen()
private void pause()
public static void main(String[] args)
```

**Validation:**
- Customer ID: Non-empty
- Customer Name: Non-empty
- Email: Must contain '@'
- Phone: Exactly 10 digits
- Room Number: Must exist and be available
- Dates: dd/MM/yyyy format, check-out after check-in

**Features:**
- Comprehensive input validation
- Error messages with [ERROR], [INFO], [SUCCESS] tags
- Box-drawn borders for visual appeal
- Screen clearing for UI clarity
- Pause prompts between screens
- Revenue calculation in statistics
- Occupancy rate percentage

---

### Data Flow

#### Booking Process
1. User selects "Book a Room"
2. System collects customer information
3. User specifies room and dates
4. System validates all inputs
5. Hotel.bookRoom() creates Reservation object
6. Room.setBooked(true) marks room unavailable
7. Reservation added to reservations list
8. Confirmation displayed with Reservation ID

#### Cancellation Process
1. User selects "Cancel Reservation"
2. User enters Reservation ID
3. Hotel.cancelReservation() searches for reservation
4. If found:
   - Removes reservation from list
   - Calls room.setBooked(false)
   - Returns success
5. Confirmation displayed

#### Search Process
1. User selects "Search Reservations"
2. User enters customer name
3. Hotel searches all reservations
4. Filters by partial name match (case-insensitive)
5. Returns matching reservations
6. Displays results or "no results found"

---

### Collections Usage

**HashMap<String, Room>**
- Stores rooms by room number
- Enables O(1) lookup time
- Used for: addRoom, getRoomByNumber, isRoomAvailable, bookRoom validation

**ArrayList<Reservation>**
- Stores all reservations
- Used for: adding reservations, cancellation, search, listing

**ArrayList<Room>** (returned by methods)
- Used to return filtered room lists
- Methods: getAvailableRooms(), getBookedRooms(), getAllRooms()

---

### Input Validation

**Email Validation Regex:**
```
^[A-Za-z0-9+_.-]+@(.+)$
```
- Requires @ symbol
- Alphanumeric characters, +, _, ., - before @
- At least one character after @

**Phone Validation Regex:**
```
^\d{10}$
```
- Exactly 10 digits
- No spaces or special characters

**Date Validation:**
- Format: dd/MM/yyyy
- Uses SimpleDateFormat.parse()
- Check-out must be after check-in

---

### Initialization

Default hotel setup:
- **Single Rooms (3):** 101, 102, 103 @ $75/night
- **Double Rooms (3):** 201, 202, 203 @ $100/night
- **Suite Rooms (2):** 301, 302 @ $150/night
- **Total: 8 rooms**

---

### Error Handling

**Strategy:** Fail-safe validation
- All inputs validated before processing
- Null checks on objects
- Empty string checks
- Format validation with regex
- Graceful error messages

**Error Messages Include:**
- [ERROR] - Critical failures
- [INFO] - Informational messages
- [SUCCESS] - Successful operations

---

### Requirements Met

✅ 1. Display all available rooms
✅ 2. Book a room
✅ 3. Cancel a reservation
✅ 4. Search reservations by customer name
✅ 5. Check room availability
✅ 6. Display booked and available rooms separately
✅ 7. Menu-driven interface
✅ 8. Classes: Room, Customer, Hotel (+ Reservation)
✅ 9. Collections: HashMap, ArrayList
✅ 10. Input validation: Email, phone, dates
✅ 11. Modular, well-commented code

---

### Java 7 Compatibility

**No Java 8+ Features Used:**
- ❌ Lambda expressions
- ❌ Streams API
- ❌ Method references
- ❌ Default interface methods
- ❌ var keyword (Java 10+)
- ❌ Records (Java 14+)
- ❌ Sealed classes (Java 15+)

**Features Used:**
- ✅ Generics (Java 5+)
- ✅ Enhanced for-loop (Java 5+)
- ✅ HashMap, ArrayList (Java 1.2+)
- ✅ Scanner (Java 5+)
- ✅ Annotations (@Override, etc.) (Java 5+)
- ✅ SimpleDateFormat (Java 1.1+)

---

### Compilation & Execution

**Compile:**
```bash
javac *.java
```

**Run:**
```bash
java HotelReservationSystem
```

**No Dependencies:**
- No external libraries
- No Maven/Gradle needed
- Standard Java library only
- No configuration files

---

### Performance Characteristics

| Operation | Time Complexity | Space Complexity |
|-----------|-----------------|------------------|
| Get room by number | O(1) | - |
| Add room | O(1) | O(1) |
| Book room | O(1) | O(1) |
| Cancel reservation | O(n) | - |
| Search reservations | O(n*m) | O(k) |
| Get available rooms | O(n) | O(k) |
| Get booked rooms | O(n) | O(k) |

Where:
- n = number of rooms/reservations
- m = average string length
- k = result count

---

### Code Quality Metrics

- **Total Lines:** ~1,150 lines of code
- **Comments:** Comprehensive Javadoc
- **Methods:** ~45 methods across classes
- **Classes:** 5 main classes
- **Cyclomatic Complexity:** Low (simple control flow)
- **Cohesion:** High (single responsibility)
- **Coupling:** Low (minimal dependencies)

---

**Version:** 1.0
**Created:** July 22, 2026
**Status:** Complete & Ready for Production
