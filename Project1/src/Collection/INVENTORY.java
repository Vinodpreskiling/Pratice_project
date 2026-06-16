package Collection;

import java.util.*;

// -------- MODEL CLASS --------
class Item {
    int itemId;
    String name;
    int stock;

    Item(int itemId, String name, int stock) {
        this.itemId = itemId;
        this.name = name;
        this.stock = stock;
    }

    void display() {
        System.out.println("----------------------------");
        System.out.println("Item ID : " + itemId);
        System.out.println("Name    : " + name);
        System.out.println("Stock   : " + stock);
        System.out.println("----------------------------");
    }
}

// -------- MAIN CLASS --------
public class INVENTORY {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // HashMap to store inventory
        HashMap<Integer, Item> inventory = new HashMap<>();

        int choice;

        do {
            System.out.println("\n==== INVENTORY MANAGEMENT SYSTEM ====");
            System.out.println("1. Add Stock");
            System.out.println("2. Reduce Stock");
            System.out.println("3. Low Stock Alert");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: // ADD STOCK
                    System.out.print("Enter Item ID: ");
                    int id = sc.nextInt();

                    if (inventory.containsKey(id)) {
                        System.out.print("Enter Stock to Add: ");
                        int addStock = sc.nextInt();
                        inventory.get(id).stock += addStock;
                        System.out.println("Stock Updated.");
                    } else {
                        System.out.print("Enter Item Name: ");
                        String name = sc.next();
                        System.out.print("Enter Initial Stock: ");
                        int stock = sc.nextInt();

                        inventory.put(id, new Item(id, name, stock));
                        System.out.println("Item Added.");
                    }
                    break;

                case 2: // REDUCE STOCK
                    System.out.print("Enter Item ID: ");
                    int rid = sc.nextInt();

                    if (inventory.containsKey(rid)) {
                        System.out.print("Enter Stock to Reduce: ");
                        int reduce = sc.nextInt();

                        Item item = inventory.get(rid);
                        if (reduce <= item.stock) {
                            item.stock -= reduce;
                            System.out.println("Stock Reduced.");
                        } else {
                            System.out.println("Not enough stock available.");
                        }
                    } else {
                        System.out.println("Item not found.");
                    }
                    break;

                case 3: // LOW STOCK ALERT
                    System.out.print("Enter Stock Limit: ");
                    int limit = sc.nextInt();

                    boolean lowFound = false;
                    for (Item item : inventory.values()) {
                        if (item.stock <= limit) {
                            item.display();
                            lowFound = true;
                        }
                    }

                    if (!lowFound) {
                        System.out.println("No low-stock items.");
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