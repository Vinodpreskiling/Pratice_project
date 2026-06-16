package Comc;

import java.util.Scanner;

class Employe {
    Scanner sc = new Scanner(System.in);
    int age;
    String name;
    int id;

    Employe() {
        System.out.println("Enter the age:");
        age = sc.nextInt();

        System.out.println("Enter the id:");
        id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the name:");
        name = sc.nextLine();
    }
}

class Develop extends Employe {
    int salary = 70000;
    String Designation = "Developer";

    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + Designation);
    }

    void raise() {
        salary = salary + (salary * 5 / 100);
        System.out.println("Developer  salary is raised 5%");
    }
}

class Tester extends Employe {
    int salary = 50000;
    String Designation = "Tester";

    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + Designation);
    }

    void raise() {
        salary = salary + (salary * 5 / 100);
        System.out.println("Tester salary is raised 5%");
      
    }
}

class Cleark extends Employe {
    int salary = 20000;
    String Designation = "Clerk";

    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + Designation);
    }

    void raise() {
        salary = salary + (salary * 5 / 100);
        System.out.println("Cleark salary is raised 5%");
       
    }
}

class Manager extends Employe {
    int salary = 90000;
    String Designation = "Manager";

    void display() {
        System.out.println("Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + Designation);
    }

    void raise() {
        salary = salary + (salary * 5 / 100);
        System.out.println("Tester salary is raised 5%");
    }
}

public class Demo1 {
    public static void main(String[] args) {

        int choice1, choice2;

        Develop d = null;
        Tester t = null;
        Manager M = null;
        Cleark C = null;

        Scanner sc = new Scanner(System.in);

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

                    switch (choice2) {
                        case 1:
                            d = new Develop();
                            break;

                        case 2:
                            C = new Cleark();
                            break;

                        case 3:
                            t = new Tester();
                            break;

                        case 4:
                            M = new Manager();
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
                            if (d != null)
                                d.display();
                            else
                                System.out.println("No Developer Found");
                            break;

                        case 2:
                            if (C != null)
                                C.display();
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
                            if (M != null)
                                M.display();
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
                    System.out.print("Whom to raise: ");
                    choice2 = sc.nextInt();

                    switch (choice2) {
                        case 1:
                            if (d != null)
                                d.raise();
                            else
                                System.out.println("No Developer Found");
                            break;

                        case 2:
                            if (C != null)
                                C.raise();
                            else
                                System.out.println("No Clerk Found");
                            break;

                        case 3:
                            if (t != null)
                                t.raise();
                            else
                                System.out.println("No Tester Found");
                            break;

                        case 4:
                            if (M != null)
                                M.raise();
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