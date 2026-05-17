import java.util.ArrayList;
import java.util.Scanner;

// Room Class
class Room {
    int roomNumber;
    boolean booked;
    String customerName;

    // Constructor
    Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.booked = false;
        this.customerName = "";
    }
}

// Main Class
public class HotelBookingManagementSystem {

    // ArrayList to store rooms
    static ArrayList<Room> rooms = new ArrayList<>();

    // Scanner object
    static Scanner scanner = new Scanner(System.in);

    // Main Method
    public static void main(String[] args) {

        // Create 10 rooms
        for (int i = 1; i <= 10; i++) {
            rooms.add(new Room(i));
        }

        int choice;

        do {
            System.out.println("\n========== HOTEL BOOKING MANAGEMENT SYSTEM ==========");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Rooms");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            // Input validation
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                scanner.next();
                System.out.print("Enter your choice: ");
            }

            choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) {

                case 1:
                    viewAvailableRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelBooking();
                    break;

                case 4:
                    viewAllRooms();
                    break;

                case 5:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        scanner.close();
    }

    // Method to View Available Rooms
    public static void viewAvailableRooms() {

        boolean available = false;

        System.out.println("\n----- Available Rooms -----");

        for (Room room : rooms) {

            if (!room.booked) {
                System.out.println("Room Number: " + room.roomNumber);
                available = true;
            }
        }

        if (!available) {
            System.out.println("No rooms available.");
        }
    }

    // Method to Book Room
    public static void bookRoom() {

        System.out.print("Enter Room Number to Book: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Enter a valid room number.");
            scanner.next();
            System.out.print("Enter Room Number to Book: ");
        }

        int roomNo = scanner.nextInt();
        scanner.nextLine();

        boolean found = false;

        for (Room room : rooms) {

            if (room.roomNumber == roomNo) {

                found = true;

                if (!room.booked) {

                    System.out.print("Enter Customer Name: ");
                    String name = scanner.nextLine();

                    room.booked = true;
                    room.customerName = name;

                    System.out.println("Room booked successfully!");

                } else {
                    System.out.println("Room is already booked.");
                }

                break;
            }
        }

        if (!found) {
            System.out.println("Room number does not exist.");
        }
    }

    // Method to Cancel Booking
    public static void cancelBooking() {

        System.out.print("Enter Room Number to Cancel Booking: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Enter a valid room number.");
            scanner.next();
            System.out.print("Enter Room Number to Cancel Booking: ");
        }

        int roomNo = scanner.nextInt();

        boolean found = false;

        for (Room room : rooms) {

            if (room.roomNumber == roomNo) {

                found = true;

                if (room.booked) {

                    room.booked = false;
                    room.customerName = "";

                    System.out.println("Booking cancelled successfully!");

                } else {
                    System.out.println("Room is already available.");
                }

                break;
            }
        }

        if (!found) {
            System.out.println("Room number does not exist.");
        }
    }

    // Method to View All Rooms
    public static void viewAllRooms() {

        System.out.println("\n----- All Room Details -----");

        for (Room room : rooms) {

            if (room.booked) {

                System.out.println(
                        "Room " + room.roomNumber +
                        " | Booked | Customer: " + room.customerName
                );

            } else {

                System.out.println(
                        "Room " + room.roomNumber +
                        " | Available"
                );
            }
        }
    }
}