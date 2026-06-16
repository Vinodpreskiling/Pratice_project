package Coma;
 
import java.util.Scanner;
 
class Developer {
    Scanner sc = new Scanner(System.in);
    int id;
    String name;
    int age;
    int salary = 80000;
    String designation = "Developer";
 
    public Developer() {
        System.out.println("Enter ID");
        id = sc.nextInt();
 
        System.out.println("Enter Name");
        name = sc.next();
 
        System.out.println("Enter Age");
        age = sc.nextInt();
    }
 
    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + designation);
    }
}
 
class Clerk {
    Scanner sc = new Scanner(System.in);
    int id;
    String name;
    int age;
    int salary = 25000;
    String designation = "Clerk";
 
    public Clerk() {
        System.out.println("Enter ID");
        id = sc.nextInt();
 
        System.out.println("Enter Name");
        name = sc.next();
 
        System.out.println("Enter Age");
        age = sc.nextInt();
    }
 
    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + designation);
    }
}
 
class Tester {
    Scanner sc = new Scanner(System.in);
    int id;
    String name;
    int age;
    int salary = 50000;
    String designation = "Tester";
 
    public Tester() {
        System.out.println("Enter ID");
        id = sc.nextInt();
 
        System.out.println("Enter Name");
        name = sc.next();
 
        System.out.println("Enter Age");
        age = sc.nextInt();
    }
 
    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + designation);
    }
}
 
class Manager {
    Scanner sc = new Scanner(System.in);
    int id;
    String name;
    int age;
    int salary = 90000;
    String designation = "Manager";
 
    public Manager() {
        System.out.println("Enter ID");
        id = sc.nextInt();
 
        System.out.println("Enter Name");
        name = sc.next();
 
        System.out.println("Enter Age");
        age = sc.nextInt();
    }
 
    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + designation);
    }
}
 
public class Demo1 {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        int choice1;
        int choice2;
 
        Developer d = null;
        Clerk c = null;
        Tester t = null;
        Manager m = null;
 
        do {
            System.out.println("\n====== Main Menu =====");
            System.out.println("1. CREATE");
            System.out.println("2. DISPLAY");
            System.out.println("3. EXIT");
            System.out.print("Enter your choice: ");
            choice1 = sc.nextInt();
 
            if (choice1 == 1) {
                do {
                    System.out.println("\n====== Create Menu =====");
                    System.out.println("1. Developer");
                    System.out.println("2. Clerk");
                    System.out.println("3. Tester");
                    System.out.println("4. Manager");
                    System.out.println("5. Exit");
                    System.out.print("Enter your choice: ");
                    choice2 = sc.nextInt();
 
                    switch (choice2) {
                        case 1:
                            d = new Developer();
                            break;
 
                        case 2:
                            c = new Clerk();
                            break;
 
                        case 3:
                            t = new Tester();
                            break;
 
                        case 4:
                            m = new Manager();
                            break;
 
                        case 5:
                            System.out.println("Returning to Main Menu...");
                            break;
 
                        default:
                            System.out.println("Invalid choice");
                    }
 
                } while (choice2 != 5);
            }
 
            else if (choice1 == 2) {
                do {
                    System.out.println("\n====== Display Menu =====");
                    System.out.println("1. Developer");
                    System.out.println("2. Clerk");
                    System.out.println("3. Tester");
                    System.out.println("4. Manager");
                    System.out.println("5. Exit");
                    System.out.print("Whom to DISPLAY: ");
                    choice2 = sc.nextInt();
 
                    switch (choice2) {
                        case 1:
                            if (d != null) {
                                d.display();
                            } else {
                                System.out.println("No Developer Found");
                            }
                            break;
 
                        case 2:
                            if (c != null) {
                                c.display();
                            } else {
                                System.out.println("No Clerk Found");
                            }
                            break;
 
                        case 3:
                            if (t != null) {
                                t.display();
                            } else {
                                System.out.println("No Tester Found");
                            }
                            break;
 
                        case 4:
                            if (m != null) {
                                m.display();
                            } else {
                                System.out.println("No Manager Found");
                            }
                            break;
 
                        case 5:
                            System.out.println("Returning to Main Menu...");
                            break;
 
                        default:
                            System.out.println("Invalid choice");
                    }
 
                } while (choice2 != 5);
            }
 
            else if (choice1 == 3) {
                System.out.println("Thank you... Program Ended");
            }
 
            else {
                System.out.println("Invalid choice");
            }
 
        } while (choice1 != 3);
 
        sc.close();
    }
}