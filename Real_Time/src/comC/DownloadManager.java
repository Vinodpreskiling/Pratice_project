// ------------------ Background Download Task ------------------
package comC;

class DownloadFile extends Thread {
    public void run() {
        for (int i = 1; i <= 100; i += 20) {
            System.out.println("Download: " + i + "%");
            try {
                Thread.sleep(1000); // simulate download delay
            } catch (InterruptedException e) {
                System.out.println("Download interrupted");
            }
        }
        System.out.println("Download completed!");
    }
}

public class DownloadManager {

    public static void main(String[] args) {

        System.out.println("User clicked Download button");

        // Start download in background
        DownloadFile downloadThread = new DownloadFile();
        downloadThread.start();

        // Main application continues
        System.out.println("User can continue using the application...");
    }
}