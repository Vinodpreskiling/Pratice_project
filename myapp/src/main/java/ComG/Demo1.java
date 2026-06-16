package ComG;
import java.util.Scanner;
 
// Custom Exception for Age
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
 
abstract class Employee {
    Scanner sc = new Scanner(System.in);
 
    public int id;
    public String name;
    public int age;
 
    static String company = "Wipro";
 
    public Employee() throws InvalidAgeException {
        System.out.println("Enter ID");
        id = sc.nextInt();
 
        System.out.println("Enter Name");
        name = sc.next();
 
        System.out.println("Enter Age");
        age = sc.nextInt();
 
        if (age < 18 || age > 60) {
            throw new InvalidAgeException("Invalid Age! Age must be between 18 and 60.");
        }
    }
 
    abstract void raiseSalary();
    abstract void display();
}
 
final class Developer extends Employee {
    private int salary = 80000;
    private String designation = "Developer";
 
    public Developer() throws InvalidAgeException {
        super();
    }
 
    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + designation);
        System.out.println("Company: " + Employee.company);
    }
 
    void raiseSalary() {
        salary = salary + 5000;
        System.out.println("Developer Salary Raised");
    }
}
 
final class Clerk extends Employee {
    int salary = 25000;
    String designation = "Clerk";
 
    public Clerk() throws InvalidAgeException {
        super();
    }
 
    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + designation);
    }
 
    void raiseSalary() {
        salary = salary + 5000;
        System.out.println("Clerk Salary Raised");
    }
}
 
final class Tester extends Employee {
    int salary = 50000;
    String designation = "Tester";
 
    public Tester() throws InvalidAgeException {
        super();
    }
 
    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + designation);
    }
 
    void raiseSalary() {
        salary = salary + 5000;
        System.out.println("Tester Salary Raised");
    }
}
 
final class Manager extends Employee {
    int salary = 90000;
    String designation = "Manager";
 
    public Manager() throws InvalidAgeException {
        super();
    }
 
    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + designation);
    }
 
    void raiseSalary() {
        salary = salary + 5000;
        System.out.println("Manager Salary Raised");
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
            System.out.println("3. RAISE SALARY");
            System.out.println("4. EXIT");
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
 
                    try {
                        switch (choice2) {
                            case 1:
                                d = new Developer();
                                System.out.println("Developer Created Successfully");
                                break;
 
                            case 2:
                                c = new Clerk();
                                System.out.println("Clerk Created Successfully");
                                break;
 
                            case 3:
                                t = new Tester();
                                System.out.println("Tester Created Successfully");
                                break;
 
                            case 4:
                                m = new Manager();
                                System.out.println("Manager Created Successfully");
                                break;
 
                            case 5:
                                System.out.println("Returning to Main Menu...");
                                break;
 
                            default:
                                System.out.println("Invalid choice");
                        }
                    } catch (InvalidAgeException e) {
                        System.out.println("Age Exception: " + e.getMessage());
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
                            if (d != null)
                                d.display();
                            else
                                System.out.println("No Developer Found");
                            break;
 
                        case 2:
                            if (c != null)
                                c.display();
                            else
                                System.out.println("No Clerk Found");
                            break;
 
                        case 3:
                            if (t != null)
                                t.display();
                            else
                                System.out.println("No Tester Found");
                            break;
 
                        case 4:
                            if (m != null)
                                m.display();
                            else
                                System.out.println("No Manager Found");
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
                do {
                    System.out.println("\n====== Raise Salary Menu =====");
                    System.out.println("1. Developer");
                    System.out.println("2. Clerk");
                    System.out.println("3. Tester");
                    System.out.println("4. Manager");
                    System.out.println("5. Exit");
                    System.out.print("Whom to RAISE SALARY: ");
 
                    choice2 = sc.nextInt();
 
                    switch (choice2) {
                        case 1:
                            if (d != null)
                                d.raiseSalary();
                            else
                                System.out.println("No Developer Found");
                            break;
 
                        case 2:
                            if (c != null)
                                c.raiseSalary();
                            else
                                System.out.println("No Clerk Found");
                            break;
 
                        case 3:
                            if (t != null)
                                t.raiseSalary();
                            else
                                System.out.println("No Tester Found");
                            break;
 
                        case 4:
                            if (m != null)
                                m.raiseSalary();
                            else
                                System.out.println("No Manager Found");
                            break;
 
                        case 5:
                            System.out.println("Returning to Main Menu...");
                            break;
 
                        default:
                            System.out.println("Invalid choice");
                    }
 
                } while (choice2 != 5);
            }
 
            else if (choice1 == 4) {
                System.out.println("Thank you... Program Ended");
            }
 
            else {
                System.out.println("Invalid choice");
            }
 
        } while (choice1 != 4);
 
        sc.close();
    }
}