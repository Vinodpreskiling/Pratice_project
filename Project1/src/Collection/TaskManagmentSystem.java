package Collection;

import java.util.*;

// -------- MODEL CLASS --------
class Task implements Comparable<Task> {
    int taskId;
    String description;
    int priority;

    Task(int taskId, String description, int priority) {
        this.taskId = taskId;
        this.description = description;
        this.priority = priority;
    }

    @Override
    public int compareTo(Task t) {
        return this.priority - t.priority; // lower value = higher priority
    }

    void display() {
        System.out.println("----------------------------");
        System.out.println("Task ID     : " + taskId);
        System.out.println("Description : " + description);
        System.out.println("Priority    : " + priority);
        System.out.println("----------------------------");
    }
}

// -------- MAIN CLASS --------
public class TaskManagmentSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PriorityQueue<Task> tasks = new PriorityQueue<>();

        int choice;

        do {
            System.out.println("\n==== TASK MANAGEMENT SYSTEM ====");
            System.out.println("1. Add Task");
            System.out.println("2. View Next Task");
            System.out.println("3. Complete Task");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // ADD TASK
                    System.out.print("Enter Task ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Description: ");
                    String desc = sc.next();

                    System.out.print("Enter Priority (1 = High): ");
                    int priority = sc.nextInt();

                    tasks.add(new Task(id, desc, priority));
                    System.out.println("Task Added.");
                    break;

                case 2: // VIEW NEXT TASK
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        System.out.println("Next Task:");
                        tasks.peek().display(); // view highest priority task
                    }
                    break;

                case 3: // COMPLETE TASK
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks to complete.");
                    } else {
                        System.out.println("Completed Task:");
                        tasks.poll().display(); // remove highest priority task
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