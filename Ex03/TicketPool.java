package Ex03;

import java.util.ArrayList;
import java.util.List;

public class TicketPool {
    private String roomName;
    private List<Ticket> tickets = new ArrayList<>();
    public TicketPool(String roomName, int quantity) {
        this.roomName = roomName;

        for (int i = 1; i <= quantity; i++) {

            String id = roomName + "-" + String.format("%03d", i);

            tickets.add(new Ticket(id, roomName));
        }
    }

    public Ticket getAvailableTicket() {
        for (Ticket t : tickets) {
            if (!t.isSold()) {
                return t;
            }
        }

        return null;
    }
}
