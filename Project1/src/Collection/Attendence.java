package Collection;

import java.util.*;

public class Attendence {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Student details
        HashMap<Integer, String> students = new HashMap<>();

        // Attendance record
        HashMap<Integer, Boolean> attendance = new HashMap<>();

        // Adding students
        students.put(1, "Vinod");
        students.put(2, "Ravi");
        students.put(3, "Anil");

        int choice;

        do {
            System.out.println("\n==== ATTENDANCE MANAGEMENT SYSTEM ====");
            System.out.println("1. Mark Attendance");
            System.out.println("2. Generate Report");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // MARK ATTENDANCE
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();

                    if (students.containsKey(roll)) {
                        System.out.print("Present? (true/false): ");
                        boolean present = sc.nextBoolean();
                        attendance.put(roll, present);
                        System.out.println("Attendance Marked.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 2: // GENERATE REPORT
                    System.out.println("\n--- Attendance Report ---");
                    for (Map.Entry<Integer, String> entry : students.entrySet()) {
                        int r = entry.getKey();
                        String name = entry.getValue();
                        boolean status = attendance.getOrDefault(r, false);

                        System.out.println(
                            "Roll No: " + r +
                            ", Name: " + name +
                            ", Status: " + (status ? "Present" : "Absent")
                        );
                    }
                    break;

                case 3:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);

        sc.close();
    }
}