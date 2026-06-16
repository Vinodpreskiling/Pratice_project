package Comf;

import java.util.Scanner;

// Custom Exception for minimum age
class MinAgeException extends RuntimeException {
    public MinAgeException() {
       // super();
    }
}

// Custom Exception for maximum age
class MaxAgeException extends RuntimeException {
    public MaxAgeException() {
       // super();
    }
}

class Employee {
    void display() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age:");
        int age = sc.nextInt();

        if (age < 18) {
            throw new MinAgeException();
        } 
        else if (age > 50) {
            throw new MaxAgeException();
        } 
        else {
            System.out.println("Age is okay");
        }
    }
}

public class Demo6 {
    public static void main(String[] args) {
        try {
            Employee e = new Employee();
            e.display();
        }
        catch (MinAgeException e) {
            System.out.println("Not recommended for marriage (Below 18)");
        }
        catch (MaxAgeException e) {
            System.out.println("Not recommended for marriage (Above 50)");
        }
        finally {
            System.out.println("Thank you");
        }
    }
}