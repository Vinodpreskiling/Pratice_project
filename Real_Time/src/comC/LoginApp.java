package comC;

import java.util.Scanner;

// ---------------- OTP Background Service ----------------
class SendOTP extends Thread {

    private String mobile;

    SendOTP(String mobile) {
        this.mobile = mobile;
    }

    @Override
    public void run() {
        try {
            System.out.println("OTP Service: Sending OTP to " + mobile);
            Thread.sleep(2000); // simulate SMS gateway delay
            System.out.println("OTP Service: OTP Sent successfully!");
        } catch (InterruptedException e) {
            System.out.println("OTP Service: Failed to send OTP");
        }
    }
}

// ---------------- Main Login Application ----------------
public class LoginApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Mobile Number: ");
        String mobile = sc.nextLine();

        System.out.println("\nLogin Application: Validating credentials...");
        System.out.println("Login Application: Login successful");
        SendOTP otpThread = new SendOTP(mobile);
        otpThread.start();   // background execution
        System.out.println("Login Application: Please enter OTP to continue...");
        System.out.println("Login Application: Waiting for user input...");

        sc.close();
    }
}