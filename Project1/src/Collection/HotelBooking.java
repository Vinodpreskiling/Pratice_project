package Collection;

import java.util.*;

// -------- MODEL CLASS --------
class Room {
    int roomNo;
    String type;
    boolean booked;

    Room(int roomNo, String type) {
        this.roomNo = roomNo;
        this.type = type;
        this.booked = false;
    }

    void display() {
        System.out.println("-----------------------------");
        System.out.println("Room No : " + roomNo);
        System.out.println("Type    : " + type);
        System.out.println("Status  : " + (booked ? "Booked" : "Available"));
        System.out.println("-----------------------------");
    }
}

// -------- MAIN CLASS --------
public class HotelBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, Room> rooms = new HashMap<>();

        // Adding rooms
        rooms.put(101, new Room(101, "Single"));
        rooms.put(102, new Room(102, "Double"));
        rooms.put(103, new Room(103, "Deluxe"));

        int choice;

        do {
            System.out.println("\n==== HOTEL ROOM BOOKING SYSTEM ====");
            System.out.println("1. Book Room");
            System.out.println("2. Cancel Booking");
            System.out.println("3. View Availability");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // BOOK ROOM
                    System.out.print("Enter Room No to Book: ");
                    int bookNo = sc.nextInt();

                    if (rooms.containsKey(bookNo)) {
                        Room r = rooms.get(bookNo);
                        if (!r.booked) {
                            r.booked = true;
                            System.out.println("Room Booked Successfully.");
                        } else {
                            System.out.println("Room already booked.");
                        }
                    } else {
                        System.out.println("Room not found.");
                    }
                    break;

                case 2: // CANCEL BOOKING
                    System.out.print("Enter Room No to Cancel Booking: ");
                    int cancelNo = sc.nextInt();

                    if (rooms.containsKey(cancelNo)) {
                        Room r = rooms.get(cancelNo);
                        if (r.booked) {
                            r.booked = false;
                            System.out.println("Booking Cancelled.");
                        } else {
                            System.out.println("Room is not booked.");
                        }
                    } else {
                        System.out.println("Room not found.");
                    }
                    break;

                case 3: // VIEW AVAILABILITY
                    System.out.println("\n--- Room Availability ---");
                    for (Room r : rooms.values()) {
                        r.display();
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}