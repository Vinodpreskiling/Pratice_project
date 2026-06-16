package Collection;

import java.util.*;

// -------- MODEL CLASS --------
class Contact {
    String name;
    String phone;
    String email;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    void display() {
        System.out.println("--------------------------");
        System.out.println("Name  : " + name);
        System.out.println("Phone : " + phone);
        System.out.println("Email : " + email);
        System.out.println("--------------------------");
    }
}

// -------- MAIN CLASS --------
public class Contact_details {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // TreeMap for alphabetical order
        TreeMap<String, Contact> contacts = new TreeMap<>();

        int choice;

        do {
            System.out.println("\n==== CONTACT MANAGEMENT SYSTEM ====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // ADD
                    System.out.print("Enter Name  : ");
                    String name = sc.next();

                    System.out.print("Enter Phone : ");
                    String phone = sc.next();

                    System.out.print("Enter Email : ");
                    String email = sc.next();

                    contacts.put(name, new Contact(name, phone, email));
                    System.out.println("Contact Added Successfully.");
                    break;

                case 2: // SEARCH
                    System.out.print("Enter Name to Search: ");
                    String searchName = sc.next();

                    Contact found = contacts.get(searchName);
                    if (found != null) {
                        found.display();
                    } else {
                        System.out.println("Contact not found.");
                    }
                    break;

                case 3: // DELETE
                    System.out.print("Enter Name to Delete: ");
                    String deleteName = sc.next();

                    if (contacts.remove(deleteName) != null) {
                        System.out.println("Contact Deleted.");
                    } else {
                        System.out.println("Contact not found.");
                    }
                    break;

                case 4: // DISPLAY
                    if (contacts.isEmpty()) {
                        System.out.println("No contacts available.");
                    } else {
                        for (Contact c : contacts.values()) {
                            c.display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}