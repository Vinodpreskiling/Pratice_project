package ComG;

import java.util.*;

// ================= Custom Exception =================
class InvalidAgeException1 extends Exception {
    InvalidAgeException1(String msg) {
        super(msg);
    }
}

// ================= Abstract Employee =================
abstract class Employ {

    int id, age;
    String name;
    static String company = "Wipro";
    static Scanner sc = new Scanner(System.in);

    Employ() throws InvalidAgeException1 {
        System.out.print("Enter ID: ");
        id = sc.nextInt();

        System.out.print("Enter Name: ");
        name = sc.next();

        System.out.print("Enter Age: ");
        age = sc.nextInt();

        if (age < 18 || age > 60)
            throw new InvalidAgeException1("Age must be between 18 and 60");
    }

    abstract void display();
    abstract void raiseSalary();
}

// ================= Developer =================
final class Developer1 extends Employ {
    int salary = 80000;

    Developer1() throws InvalidAgeException1{
        super();
    }

    void display() {
        System.out.println("\nId: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: Developer");
        System.out.println("Company: " + company);
    }

    void raiseSalary() {
        salary += 5000;
    }
}

// ================= Clerk =================
final class Clerk1 extends Employ {
    int salary = 25000;

    Clerk1() throws InvalidAgeException1 {
        super();
    }

    void display() {
        System.out.println("\nId: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: Clerk");
    }

    void raiseSalary() {
        salary += 3000;
    }
}

// ================= Tester =================
final class Tester1 extends Employ {
    int salary = 50000;

    Tester1() throws InvalidAgeException1 {
        super();
    }

    void display() {
        System.out.println("\nId: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: Tester");
    }

    void raiseSalary() {
        salary += 4000;
    }
}

// ================= Manager =================
final class Manager1 extends Employ {
    int salary = 90000;

    Manager1() throws InvalidAgeException1 {
        super();
    }

    void display() {
        System.out.println("\nId: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: Manager");
    }

    void raiseSalary() {
        salary += 10000;
    }
}

// ================= Main Class =================
public class Project2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Employ> list = new ArrayList<>();

        int mainChoice, subChoice;

        do {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. CREATE");
            System.out.println("2. DISPLAY");
            System.out.println("3. RAISE SALARY");
            System.out.println("4. EXIT");
            mainChoice = sc.nextInt();

            if (mainChoice == 1) {
                do {
                    System.out.println("\n-- CREATE MENU --");
                    System.out.println("1. Developer");
                    System.out.println("2. Clerk");
                    System.out.println("3. Tester");
                    System.out.println("4. Manager");
                    System.out.println("5. Exit");
                    subChoice = sc.nextInt();

                    try {
                        switch (subChoice) {
                            case 1: list.add(new Developer1()); break;
                            case 2: list.add(new Clerk1()); break;
                            case 3: list.add(new Tester1()); break;
                            case 4: list.add(new Manager1()); break;
                        }
                    } catch (InvalidAgeException1 e) {
                        System.out.println("Age Exception: " + e.getMessage());
                    }

                } while (subChoice != 5);
            }

            else if (mainChoice == 2) {
                if (list.isEmpty())
                    System.out.println("No Employees Found");
                else
                    for (Employ e : list)
                        e.display();
            }

            else if (mainChoice == 3) {
                if (list.isEmpty())
                    System.out.println("No Employees Found");
                else {
                    for (Employ e : list)
                        e.raiseSalary();
                    System.out.println("Salary Raised Successfully");
                }
            }

        } while (mainChoice != 4);

        System.out.println("Program Ended");
        sc.close();
    }
}
