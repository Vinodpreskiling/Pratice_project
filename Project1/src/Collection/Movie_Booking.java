package Collection;

import java.util.*;

// -------- MODEL CLASS --------
class Movie {
    String movieName;
    int availableSeats;

    Movie(String movieName, int availableSeats) {
        this.movieName = movieName;
        this.availableSeats = availableSeats;
    }

    void display() {
        System.out.println("---------------------------");
        System.out.println("Movie Name     : " + movieName);
        System.out.println("AvailableSeats : " + availableSeats);
        System.out.println("---------------------------");
    }
}

// -------- MAIN CLASS --------
public class Movie_Booking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // HashMap to store movies
        HashMap<String, Movie> movies = new HashMap<>();

        // Initial movies
        movies.put("Avatar", new Movie("Avatar", 50));
        movies.put("Inception", new Movie("Inception", 40));
        movies.put("Interstellar", new Movie("Interstellar", 30));

        int choice;

        do {
            System.out.println("\n==== MOVIE TICKET BOOKING SYSTEM ====");
            System.out.println("1. View Movies");
            System.out.println("2. Book Tickets");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // VIEW MOVIES
                    for (Movie m : movies.values()) {
                        m.display();
                    }
                    break;

                case 2: // BOOK TICKETS
                    System.out.print("Enter Movie Name: ");
                    String bookName = sc.next();

                    Movie bookMovie = movies.get(bookName);

                    if (bookMovie != null) {
                        System.out.print("Enter Number of Tickets: ");
                        int tickets = sc.nextInt();

                        if (tickets <= bookMovie.availableSeats) {
                            bookMovie.availableSeats -= tickets;
                            System.out.println("Tickets Booked Successfully.");
                        } else {
                            System.out.println("Not enough seats available.");
                        }
                    } else {
                        System.out.println("Movie not found.");
                    }
                    break;

                case 3: // CANCEL BOOKING
                    System.out.print("Enter Movie Name: ");
                    String cancelName = sc.next();

                    Movie cancelMovie = movies.get(cancelName);

                    if (cancelMovie != null) {
                        System.out.print("Enter Number of Tickets to Cancel: ");
                        int cancelTickets = sc.nextInt();

                        cancelMovie.availableSeats += cancelTickets;
                        System.out.println("Booking Cancelled Successfully.");
                    } else {
                        System.out.println("Movie not found.");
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