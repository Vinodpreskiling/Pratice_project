// ------------------ Chat User Thread ------------------
package comC;

class ChatUser extends Thread {

    String name;

    ChatUser(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " sending message " + i);
            try {
                Thread.sleep(500); // simulate typing delay
            } catch (InterruptedException e) {
                System.out.println(name + " interrupted");
            }
        }
    }
}

// ------------------ Main Application ------------------
public class ChatApplication {

    public static void main(String[] args) {

        System.out.println("Chat Application Started\n");

        ChatUser user1 = new ChatUser("Alice");
        ChatUser user2 = new ChatUser("Bob");
        ChatUser user3 = new ChatUser("Charlie");

        // Start all users (threads)
        user1.start();
        user2.start();
        user3.start();
    }
}