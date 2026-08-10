"""
Manages the theater seating arrangement and booking operations.
Provides functionality to view seats, book seats, cancel bookings, and display the seating chart.
"""

from Seat import Seat


class Theater:
    """
    Manages the theater seating arrangement and booking operations.
    """
    
    TOTAL_ROWS = 5
    SEATS_PER_ROW = 10
    
    def __init__(self):
        """Constructor initializes the theater with empty seats arranged in rows and columns."""
        self.seats = [[Seat(row + 1, col + 1) for col in range(self.SEATS_PER_ROW)] 
                      for row in range(self.TOTAL_ROWS)]
        self.booking_history = []
    
    def get_total_rows(self):
        """Returns the total number of rows in the theater."""
        return self.TOTAL_ROWS
    
    def get_seats_per_row(self):
        """Returns the number of seats per row."""
        return self.SEATS_PER_ROW
    
    def get_seat(self, row, column):
        """
        Gets a specific seat from the theater.
        
        Args:
            row: the row number (1-indexed)
            column: the column number (1-indexed)
            
        Returns:
            The Seat object
            
        Raises:
            ValueError: if row or column is invalid
        """
        self._validate_seat_position(row, column)
        return self.seats[row - 1][column - 1]
    
    def _validate_seat_position(self, row, column):
        """
        Validates if the seat position is within valid bounds.
        
        Args:
            row: the row number (1-indexed)
            column: the column number (1-indexed)
            
        Raises:
            ValueError: if row or column is out of bounds
        """
        if row < 1 or row > self.TOTAL_ROWS:
            raise ValueError(f"Row must be between 1 and {self.TOTAL_ROWS}")
        
        if column < 1 or column > self.SEATS_PER_ROW:
            raise ValueError(f"Column must be between 1 and {self.SEATS_PER_ROW}")
    
    def book_seat(self, row, column, customer_name):
        """
        Books a seat in the theater.
        
        Args:
            row: the row number (1-indexed)
            column: the column number (1-indexed)
            customer_name: the name of the customer
            
        Returns:
            A success message
            
        Raises:
            ValueError: if seat position is invalid
            RuntimeError: if seat is already booked
        """
        seat = self.get_seat(row, column)
        try:
            seat.book_seat(customer_name)
            booking_record = f"Booked {seat.get_seat_number()} by {customer_name}"
            self.booking_history.append(booking_record)
            return f"Successfully booked seat {seat.get_seat_number()} for {customer_name}"
        except RuntimeError as e:
            raise RuntimeError(f"Seat {seat.get_seat_number()} is already booked") from e
    
    def cancel_booking(self, row, column):
        """
        Cancels a booking for a specific seat.
        
        Args:
            row: the row number (1-indexed)
            column: the column number (1-indexed)
            
        Returns:
            A success message
            
        Raises:
            ValueError: if seat position is invalid
            RuntimeError: if seat is not booked
        """
        seat = self.get_seat(row, column)
        try:
            customer_name = seat.get_booked_by()
            seat.cancel_booking()
            cancellation_record = f"Cancelled {seat.get_seat_number()} (was booked by {customer_name})"
            self.booking_history.append(cancellation_record)
            return f"Successfully cancelled booking for seat {seat.get_seat_number()}"
        except RuntimeError as e:
            raise RuntimeError(f"Seat {seat.get_seat_number()} is not booked") from e
    
    def get_available_seats(self):
        """
        Gets the list of available seats.
        
        Returns:
            A list of available Seat objects
        """
        available_seats = []
        for row in range(self.TOTAL_ROWS):
            for col in range(self.SEATS_PER_ROW):
                if not self.seats[row][col].is_booked_status():
                    available_seats.append(self.seats[row][col])
        return available_seats
    
    def get_available_seat_count(self):
        """Gets the total number of available seats."""
        return len(self.get_available_seats())
    
    def get_booked_seat_count(self):
        """Gets the total number of booked seats."""
        return (self.TOTAL_ROWS * self.SEATS_PER_ROW) - self.get_available_seat_count()
    
    def get_booking_history(self):
        """Gets the booking history."""
        return self.booking_history.copy()
    
    def display_seating_chart(self):
        """
        Generates a string representation of the seating chart.
        Rows are labeled A-E and columns are labeled 1-10.
        
        Returns:
            A formatted seating chart string
        """
        chart = "\n==================== SEATING CHART ====================\n"
        chart += "Legend: O = Available, X = Booked\n"
        chart += "     "
        
        # Display column numbers
        for col in range(1, self.SEATS_PER_ROW + 1):
            chart += f"{col:2d} "
        chart += "\n"
        
        # Display rows
        for row in range(self.TOTAL_ROWS):
            row_label = chr(ord('A') + row)
            chart += f"{row_label}    "
            for col in range(self.SEATS_PER_ROW):
                status_char = self.seats[row][col].get_status_char()
                chart += f"{status_char}  "
            chart += "\n"
        
        chart += "========================================================\n"
        
        total_seats = self.TOTAL_ROWS * self.SEATS_PER_ROW
        occupancy_percentage = (self.get_booked_seat_count() / total_seats) * 100
        
        chart += (f"Available Seats: {self.get_available_seat_count()} | "
                 f"Booked Seats: {self.get_booked_seat_count()} | "
                 f"Occupancy: {occupancy_percentage:.1f}%\n")
        chart += "========================================================\n"
        
        return chart
