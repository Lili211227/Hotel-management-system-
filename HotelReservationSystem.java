package hotelresevationsystem;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class HotelReservationSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        System.out.println("=== Hotel Reservation System (cleaned) ===\n");
        while (!exit) {
            System.out.println("--------------------------------------------");
            System.out.println("            Welcome to Our Hotel!!!!!       ");
            System.out.println("--------------------------------------------");
            System.out.println("1- Customer Menu");
            System.out.println("2- Admin Menu ");
            System.out.println("3- Exit");
            System.out.print("Enter your choice: ");
            int choice = -1;
            try { choice = Integer.parseInt(scanner.nextLine().trim()); } catch (Exception e) { choice = -1; }

            switch (choice) {
                case 1: CustomerMenu(scanner); break;
                case 2: AdminMenu(scanner); break;
                case 3: exit = true; break;
                default: System.out.println("Invalid Choice!"); break;
            }
        }
        scanner.close();
        System.out.println("Thank you for using the Hotel Reservation System!");
    }

    public static void CustomerMenu(Scanner scanner) {
        boolean exit = false;
        while (!exit) {
            System.out.println("--------------------------------------------");
            System.out.println("            Customer Menu                   ");
            System.out.println("--------------------------------------------");
            System.out.println("1- Book a Room");
            System.out.println("2- Cancel Booking");
            System.out.println("3- View Booking");
            System.out.println("4- Back to Main Menu");
            System.out.print("Enter Your Choice: ");
            int choice = -1; try { choice = Integer.parseInt(scanner.nextLine().trim()); } catch (Exception e) { choice = -1; }

            switch (choice) {
                case 1: BookRoom(scanner); break;
                case 2: CancelBooking(scanner); break;
                case 3: ViewBooking(scanner); break;
                case 4: exit = true; break;
                default: System.out.println("Invalid Choice!!!"); break;
            }
        }
    }

    public static void AdminMenu(Scanner scanner) {
        boolean exit= false;
        while(!exit) {
            System.out.println("--------------------------------------------");
            System.out.println("                Admin Menu                  ");
            System.out.println("--------------------------------------------");
            System.out.println("1- Add New Rooms");
            System.out.println("2- View All Booking");
            System.out.println("3- View All Rooms");
            System.out.println("4- Back to Main Menu");
            System.out.print("Enter Your Choice: ");
            int choice = -1; try { choice = Integer.parseInt(scanner.nextLine().trim()); } catch (Exception e) { choice = -1; }

            switch(choice) {
                case 1: AddNewRooms(scanner); break;
                case 2: ViewAllBookings(); break;
                case 3: ViewAllRooms(); break;
                case 4: exit = true; break;
                default: System.out.println("Invalid Choice!!!"); break;
            }
        }
    }

    public static void BookRoom(Scanner scanner) {
        System.out.print("Enter Your Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Your Fayda No: ");
        int fayda = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter Your Phone No: ");
        int phone = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter Your Address: ");
        String address = scanner.nextLine().trim();

        Guest guest = new Guest(fayda, name, phone, address);

        System.out.println("Select Room Type:");
        System.out.println("1. Single Room");
        System.out.println("2. Double Room");
        System.out.println("3. Suite Room");
        System.out.print("Enter your choice : ");
        String choice = scanner.nextLine().trim();

        System.out.print("Enter Your number of Nights: ");
        int nights = Integer.parseInt(scanner.nextLine().trim());

        String date;
        while (true) {
            System.out.print("Enter your check-in date (yyyy-mm-dd): ");
            date = scanner.nextLine().trim();
            try {
                LocalDate parsedDate = LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
                if (parsedDate.isBefore(LocalDate.now())) {
                    System.out.println("Check-in date cannot be in the past.");
                    continue;
                }
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please enter in yyyy-mm-dd format.");
            }
        }

        // find available room
        Room available = RoomManager.findAvailableRoomByType(choice);
        if (available == null) {
            System.out.println("Sorry, no available rooms of that type. Please try later or contact admin.");
            return;
        }

        available.setNumber_of_Nights(nights);
        available.bookRoom(); // mark unavailable
        Bookings booking = new Bookings(guest, available, date);
        System.out.println("Booking successful! Details:");
        booking.showBookingDetails();
    }

    public static void CancelBooking(Scanner scanner) {
        System.out.print("Enter your full name to cancel booking: ");
        String name = scanner.nextLine().trim();
        Bookings.cancelBookingByName(name);
    }

    public static void ViewBooking(Scanner scanner) {
        System.out.print("Enter your full name to view booking: ");
        String name = scanner.nextLine().trim();
        Bookings.viewBookingByName(name);
    }

    public static void AddNewRooms(Scanner scanner) {
        System.out.println("Select Room Type to Add:");
        System.out.println("1. Single Room");
        System.out.println("2. Double Room");
        System.out.println("3. Suite Room");
        System.out.print("Enter room type: ");
        int roomTypeChoice = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter the number of rooms to add: ");
        int numberOfRooms = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < numberOfRooms; i++) {
            int roomNumber = RoomManager.getNextRoomNumber();
            Room newRoom;
            switch (roomTypeChoice) {
                case 1: newRoom = new SingleRoom(roomNumber, true); break;
                case 2: newRoom = new DoubleRoom(roomNumber, true); break;
                case 3: newRoom = new SuiteRoom(roomNumber, true); break;
                default: System.out.println("Invalid room type."); return;
            }
            RoomManager.addRoom(newRoom);
        }
        System.out.println(numberOfRooms + " new rooms added successfully.");
    }

    public static void ViewAllBookings() {
        if (Bookings.getAllBookings().isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            for (Bookings booking : Bookings.getAllBookings()) {
                System.out.println("=================================");
                booking.showBookingDetails();
            }
        }
    }

    public static void ViewAllRooms() {
        System.out.println("All rooms:");
        for (Room r : RoomManager.getRooms()) {
            System.out.println("Room#: " + r.getRoomNumber() + " | Type: " + r.getRoomtype() + " | Available: " + r.isAvailable());
        }
    }
}
