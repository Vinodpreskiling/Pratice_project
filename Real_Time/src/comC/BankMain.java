package comC;
class BankAccount {

    int balance = 10000;

    synchronized void withdraw(int amount) {
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName()
                    + " withdrawing " + amount);

            balance -= amount;

            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " : Insufficient balance");
        }
    }
}
public class BankMain {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        Thread user1 = new Thread(() -> account.withdraw(6000), "User-1");
        Thread user2 = new Thread(() -> account.withdraw(4000), "User-2");

        user1.start();
        user2.start();
    }
}