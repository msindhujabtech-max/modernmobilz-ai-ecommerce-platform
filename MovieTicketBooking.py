"""
Main application class for the Movie Ticket Booking System.
Provides a menu-driven console interface for booking and managing theater seats.

Usage: python MovieTicketBooking.py
"""

from Theater import Theater
from Seat import Seat


class MovieTicketBooking:
    """
    Main application class for the Movie Ticket Booking System.
    """
    
    def __init__(self):
        """Constructor initializes the theater and sets up the application."""
        self.theater = Theater()
        self.is_running = True
    
    def start(self):
        """
        Main entry point of the application.
        Displays welcome message and starts the main menu loop.
        """
        self.display_welcome_message()
        self.main_menu()
        self.display_exit_message()
    
    def display_welcome_message(self):
        """Displays the welcome message."""
        print("\n╔════════════════════════════════════════════════════╗")
        print("║    WELCOME TO MOVIE TICKET BOOKING SYSTEM          ║")
        print("║    Theater Capacity: 5 Rows × 10 Seats per Row    ║")
        print("╚════════════════════════════════════════════════════╝\n")
    
    def display_exit_message(self):
        """Displays the exit message."""
        print("\n╔════════════════════════════════════════════════════╗")
        print("║         Thank you for using our system!            ║")
        print("║              Have a great movie!                   ║")
        print("╚════════════════════════════════════════════════════╝\n")
    
    def main_menu(self):
        """Main menu loop that displays options and processes user choices."""
        while self.is_running:
            self.display_main_menu()
            choice = self.get_menu_choice(1, 5)
            
            if choice == 1:
                self.view_available_seats()
            elif choice == 2:
                self.book_seats()
            elif choice == 3:
                self.cancel_booking()
            elif choice == 4:
                self.display_full_seating_chart()
            elif choice == 5:
                self.is_running = False
                print("Exiting application...")
            else:
                print("Invalid choice. Please try again.")
    
    def display_main_menu(self):
        """Displays the main menu options."""
        print("\n┌────── MAIN MENU ──────┐")
        print("│ 1. View Available Seats")
        print("│ 2. Book Seat(s)")
        print("│ 3. Cancel Booking")
        print("│ 4. Display Seating Chart")
        print("│ 5. Exit")
        print("└──────────────────────┘")
    
    def view_available_seats(self):
        """Displays all available seats in the theater."""
        available_seats = self.theater.get_available_seats()
        
        if len(available_seats) == 0:
            print("\n✗ No available seats at this time.")
            return
        
        print("\n────────── AVAILABLE SEATS ──────────")
        print(f"Total Available: {len(available_seats)}")
        print("Seats (in seat number format - e.g., A1, B5):")
        
        # Display seats in organized rows
        available_list = ""
        for row in range(1, self.theater.get_total_rows() + 1):
            available_list += f"Row {chr(ord('A') + row - 1)}: "
            has_seats = False
            for seat in available_seats:
                if seat.get_row() == row:
                    available_list += f"{seat.get_seat_number()} "
                    has_seats = True
            if has_seats:
                available_list += "\n"
        
        print(available_list)
        print("─────────────────────────────────────")
    
    def book_seats(self):
        """Handles the process of booking one or more seats."""
        print("\n────────── BOOK SEATS ──────────")
        
        customer_name = self.get_customer_name()
        if customer_name is None:
            return
        
        book_more = True
        successful_bookings = 0
        
        while book_more:
            position = self.get_seat_position()
            if position is None:
                break
            
            row, column = position
            
            try:
                message = self.theater.book_seat(row, column, customer_name)
                print(f"✓ {message}")
                successful_bookings += 1
            except (ValueError, RuntimeError) as e:
                print(f"✗ Error: {str(e)}")
            
            if successful_bookings > 0:
                response = input("\nBook another seat? (y/n): ").strip().lower()
                book_more = response == "y"
            else:
                book_more = False
        
        if successful_bookings > 0:
            print(f"\n✓ Successfully booked {successful_bookings} seat(s) for {customer_name}")
    
    def cancel_booking(self):
        """Handles the process of canceling a booking."""
        print("\n────────── CANCEL BOOKING ──────────")
        
        position = self.get_seat_position()
        if position is None:
            return
        
        row, column = position
        
        try:
            message = self.theater.cancel_booking(row, column)
            print(f"✓ {message}")
        except (ValueError, RuntimeError) as e:
            print(f"✗ Error: {str(e)}")
    
    def display_full_seating_chart(self):
        """Displays the full seating chart of the theater."""
        print(self.theater.display_seating_chart())
    
    def get_customer_name(self):
        """
        Gets a valid customer name from the user.
        
        Returns:
            The customer name, or None if user wants to cancel
        """
        name = input("Enter customer name: ").strip()
        
        if not name:
            print("✗ Customer name cannot be empty.")
            return None
        
        if len(name) > 50:
            print("✗ Customer name is too long (max 50 characters).")
            return None
        
        return name
    
    def get_seat_position(self):
        """
        Gets valid seat position (row and column) from the user.
        Row should be A-E, Column should be 1-10.
        
        Returns:
            A tuple (row, column) in 1-indexed format, or None if invalid
        """
        user_input = input("Enter seat position (format: A1, B5, etc.) or 'cancel': ").strip().upper()
        
        if user_input == "CANCEL":
            print("Operation cancelled.")
            return None
        
        if not self.is_valid_seat_format(user_input):
            print("✗ Invalid format. Please use format like A1, B5, etc.")
            return None
        
        row_char = user_input[0]
        row = ord(row_char) - ord('A') + 1
        
        try:
            column = int(user_input[1:])
        except ValueError:
            print("✗ Invalid column number.")
            return None
        
        if row < 1 or row > self.theater.get_total_rows():
            print(f"✗ Row must be between A and {chr(ord('A') + self.theater.get_total_rows() - 1)}")
            return None
        
        if column < 1 or column > self.theater.get_seats_per_row():
            print(f"✗ Column must be between 1 and {self.theater.get_seats_per_row()}")
            return None
        
        return (row, column)
    
    def is_valid_seat_format(self, user_input):
        """
        Validates the seat format (e.g., A1, B5, E10).
        
        Args:
            user_input: the input string to validate
            
        Returns:
            True if the format is valid, False otherwise
        """
        if len(user_input) < 2 or len(user_input) > 3:
            return False
        
        first_char = user_input[0]
        if first_char < 'A' or first_char > 'E':
            return False
        
        try:
            number = int(user_input[1:])
            return 1 <= number <= self.theater.get_seats_per_row()
        except ValueError:
            return False
    
    def get_menu_choice(self, min_choice, max_choice):
        """
        Gets a valid menu choice from the user within the specified range.
        
        Args:
            min_choice: minimum valid choice
            max_choice: maximum valid choice
            
        Returns:
            The user's choice
        """
        while True:
            try:
                user_input = input("Enter your choice (1-5): ").strip()
                choice = int(user_input)
                
                if min_choice <= choice <= max_choice:
                    return choice
                else:
                    print(f"✗ Please enter a number between {min_choice} and {max_choice}: ", end="")
            except ValueError:
                print("✗ Invalid input. Please enter a valid number: ", end="")


def main():
    """Main entry point of the application."""
    application = MovieTicketBooking()
    application.start()


if __name__ == "__main__":
    main()
