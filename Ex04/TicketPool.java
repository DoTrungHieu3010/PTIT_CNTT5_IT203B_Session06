package Ex04;

import java.util.ArrayList;
import java.util.List;

public class TicketPool {
    private String roomName;
    private List<Ticket> tickets = new ArrayList<>();
    private int counter = 0;
    public TicketPool(String roomName, int quantity) {
        this.roomName = roomName;

        for (int i = 0; i < quantity; i++) {
            addTickets(1);
        }
    }

    public synchronized Ticket sellTicket() {
        while (true) {
            for (Ticket t : tickets) {

                if (!t.isSold()) {
                    t.setSold(true);
                    return t;
                }
            }

            try {

                System.out.println(
                        Thread.currentThread().getName()
                                + ": Hết vé phòng " + roomName + ", đang chờ...");

                wait();

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public synchronized void addTickets(int count) {
        for (int i = 0; i < count; i++) {
            counter++;

            String id = roomName + "-" + String.format("%03d", counter);

            tickets.add(new Ticket(id, roomName));
        }

        System.out.println(
                "Nhà cung cấp: Đã thêm "
                        + count + " vé vào phòng " + roomName);

        notifyAll();
    }
}
