package Collection;

import java.util.*;

public class Course {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // HashMap to store student and their courses
        HashMap<String, ArrayList<String>> enrollments = new HashMap<>();

        int choice;

        do {
            System.out.println("\n==== COURSE ENROLLMENT SYSTEM ====");
            System.out.println("1. Enroll Course");
            System.out.println("2. Drop Course");
            System.out.println("3. View Registered Courses");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // ENROLL COURSE
                    System.out.print("Enter Student Name: ");
                    String student = sc.next();

                    System.out.print("Enter Course Name: ");
                    String course = sc.next();

                    enrollments.putIfAbsent(student, new ArrayList<>());
                    enrollments.get(student).add(course);

                    System.out.println("Course Enrolled Successfully.");
                    break;

                case 2: // DROP COURSE
                    System.out.print("Enter Student Name: ");
                    String dropStudent = sc.next();

                    if (enrollments.containsKey(dropStudent)) {
                        System.out.print("Enter Course Name to Drop: ");
                        String dropCourse = sc.next();

                        boolean removed = enrollments.get(dropStudent).remove(dropCourse);

                        if (removed) {
                            System.out.println("Course Dropped Successfully.");
                        } else {
                            System.out.println("Course not found.");
                        }
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3: // VIEW COURSES
                    System.out.print("Enter Student Name: ");
                    String viewStudent = sc.next();

                    if (enrollments.containsKey(viewStudent)) {
                        System.out.println("Registered Courses:");
                        for (String c : enrollments.get(viewStudent)) {
                            System.out.println("- " + c);
                        }
                    } else {
                        System.out.println("Student not found.");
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