package Ex04;

import java.util.Random;

public class BookingCounter implements Runnable {
    private TicketPool roomA;
    private TicketPool roomB;

    private Random random = new Random();

    public BookingCounter(TicketPool roomA, TicketPool roomB) {
        this.roomA = roomA;
        this.roomB = roomB;
    }

    @Override
    public void run() {
        while (true) {
            Ticket ticket;

            if (random.nextBoolean()) {
                ticket = roomA.sellTicket();
            } else {
                ticket = roomB.sellTicket();
            }

            System.out.println(
                    Thread.currentThread().getName() + " bán vé " + ticket.getTicketId());
        }
    }
}
