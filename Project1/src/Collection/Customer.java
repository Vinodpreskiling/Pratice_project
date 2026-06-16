package Collection;

import java.util.*;

// -------- MODEL CLASS --------
class Feedback {
    String customerName;
    int rating;
    String comment;

    Feedback(String customerName, int rating, String comment) {
        this.customerName = customerName;
        this.rating = rating;
        this.comment = comment;
    }

    void display() {
        System.out.println("----------------------------");
        System.out.println("Customer : " + customerName);
        System.out.println("Rating   : " + rating);
        System.out.println("Comment  : " + comment);
        System.out.println("----------------------------");
    }
}

// -------- MAIN CLASS --------
public class Customer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Feedback> feedbackList = new ArrayList<>();
        TreeMap<Integer, List<Feedback>> ratingMap = new TreeMap<>();

        int choice;

        do {
            System.out.println("\n==== CUSTOMER FEEDBACK SYSTEM ====");
            System.out.println("1. Add Feedback");
            System.out.println("2. Calculate Average Rating");
            System.out.println("3. Display Best Rated Feedback");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // ADD FEEDBACK
                    System.out.print("Enter Customer Name: ");
                    String name = sc.next();

                    System.out.print("Enter Rating (1-5): ");
                    int rating = sc.nextInt();

                    System.out.print("Enter Comment: ");
                    String comment = sc.next();

                    Feedback fb = new Feedback(name, rating, comment);
                    feedbackList.add(fb);

                    ratingMap.putIfAbsent(rating, new ArrayList<>());
                    ratingMap.get(rating).add(fb);

                    System.out.println("Feedback Added.");
                    break;

                case 2: // AVERAGE RATING
                    if (feedbackList.isEmpty()) {
                        System.out.println("No feedback available.");
                    } else {
                        int total = 0;
                        for (Feedback f : feedbackList) {
                            total += f.rating;
                        }
                        double avg = (double) total / feedbackList.size();
                        System.out.println("Average Rating: " + avg);
                    }
                    break;

                case 3: // BEST RATED FEEDBACK
                    if (ratingMap.isEmpty()) {
                        System.out.println("No feedback available.");
                    } else {
                        int bestRating = ratingMap.lastKey();
                        System.out.println("Best Rated Feedback (Rating: " + bestRating + ")");
                        for (Feedback f : ratingMap.get(bestRating)) {
                            f.display();
                        }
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