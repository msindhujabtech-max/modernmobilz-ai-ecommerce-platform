"""
Represents a single seat in the theater.
Each seat has a row, column, and booking status.
"""

class Seat:
    """
    Represents a single seat in the theater.
    Each seat has a row, column, and booking status.
    """
    
    def __init__(self, row, column):
        """
        Constructor for Seat.
        
        Args:
            row: the row number of the seat
            column: the column number of the seat
            
        Raises:
            ValueError: if row or column is less than 1
        """
        if row < 1 or column < 1:
            raise ValueError("Row and column must be greater than 0")
        
        self.row = row
        self.column = column
        self.is_booked = False
        self.booked_by = None
    
    def get_row(self):
        """Returns the row number."""
        return self.row
    
    def get_column(self):
        """Returns the column number."""
        return self.column
    
    def is_booked_status(self):
        """Returns whether the seat is booked."""
        return self.is_booked
    
    def get_booked_by(self):
        """Returns the name of the customer who booked the seat."""
        return self.booked_by
    
    def book_seat(self, customer_name):
        """
        Books the seat with the customer name.
        
        Args:
            customer_name: the name of the customer booking the seat
            
        Raises:
            ValueError: if customer_name is empty
            RuntimeError: if the seat is already booked
        """
        if self.is_booked:
            raise RuntimeError("Seat is already booked")
        
        if customer_name is None or customer_name.strip() == "":
            raise ValueError("Customer name cannot be null or empty")
        
        self.is_booked = True
        self.booked_by = customer_name
    
    def cancel_booking(self):
        """
        Cancels the booking for this seat.
        
        Raises:
            RuntimeError: if the seat is not booked
        """
        if not self.is_booked:
            raise RuntimeError("Seat is not booked")
        
        self.is_booked = False
        self.booked_by = None
    
    def get_status_char(self):
        """
        Returns the seat status as a character.
        'X' for booked, 'O' for available.
        """
        return 'X' if self.is_booked else 'O'
    
    def get_seat_number(self):
        """
        Returns a string representation of seat position.
        Example: "A1", "B5", "E10"
        """
        row_char = chr(ord('A') + self.row - 1)
        return row_char + str(self.column)
    
    def __eq__(self, other):
        """Checks equality based on seat position."""
        if not isinstance(other, Seat):
            return False
        return self.row == other.row and self.column == other.column
    
    def __hash__(self):
        """Returns hash based on row and column."""
        return hash((self.row, self.column))
    
    def __str__(self):
        """Returns string representation of the seat."""
        return (f"Seat{{seatNumber='{self.get_seat_number()}', "
                f"isBooked={self.is_booked}, bookedBy='{self.booked_by}'}}")
    
    def __repr__(self):
        """Returns representation of the seat."""
        return self.__str__()
