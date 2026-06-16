package Comf;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Demo1 {
public static void main(String[] args) {
	m1();
	}
static void m1() {
	m2();
	System.out.println("Hi m1");
}
static void m2() {
	m3();
	System.out.println("Hi m2");
}
static void m3() {
	try {
	System.out.println("Hi M3");
	Scanner sc=new Scanner(System.in);
	System.out.println("enter A value :");
	int a=sc.nextInt();
	System.out.println("enter B value :");
	int b=sc.nextInt();
	int c=a/b;
	System.out.println("Result    :"+c);
	}
	catch(InputMismatchException ime) {
		System.out.println("boss please give number only");
	}
	catch(ArithmeticException ae) {
		System.out.println("we can't divide anything by zero:");
		
	}
	finally {
		System.out.println("Thank you");
	}
}

}
