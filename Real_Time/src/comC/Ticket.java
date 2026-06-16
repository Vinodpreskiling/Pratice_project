package comC;

class TicketBooking {
    int seats = 3;

    synchronized void bookSeat(int reqSeats) {
        if (seats >= reqSeats) {
            System.out.println(Thread.currentThread().getName() +
                               " booked " + reqSeats + " seat(s)");
            seats -= reqSeats;
        } else {
            System.out.println(Thread.currentThread().getName() +
                               " : Not enough seats");
        }
    }
}

public class Ticket {

    public static void main(String[] args) {

        TicketBooking tb = new TicketBooking();

        Thread t1 = new Thread(() -> tb.bookSeat(2), "Thread‑1");
        Thread t2 = new Thread(() -> tb.bookSeat(2), "Thread‑2");

        t1.start();
        t2.start();
    }
}