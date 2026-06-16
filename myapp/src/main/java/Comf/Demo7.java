package Comf;

import java.util.Scanner;

// Custom Exception for minimum age
class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
       super(msg);
    }
}
class Employee1 {
    void display() throws InvalidAgeException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age:");
        int age = sc.nextInt();

        if (age < 18) {
            throw new InvalidAgeException("Invalid Age for Marriage");
        } 
        else if (age > 50) {
            throw new InvalidAgeException("Not recommended for marriage");
        } 
        else {
            System.out.println("Age is okay");
        }
    }
}

public class Demo7 {
    public static void main(String[] args) throws InvalidAgeException {
        try {
            Employee1 e = new Employee1();
            e.display();
        }
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Thank you");
        }
    }
}