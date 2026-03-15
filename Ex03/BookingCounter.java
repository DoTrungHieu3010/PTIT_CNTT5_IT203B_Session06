package Ex03;

public class BookingCounter implements Runnable {
    private String counterName;
    private TicketPool roomA;
    private TicketPool roomB;
    private boolean lockAFirst;
    public BookingCounter(String counterName,
                          TicketPool roomA,
                          TicketPool roomB,
                          boolean lockAFirst) {

        this.counterName = counterName;
        this.roomA = roomA;
        this.roomB = roomB;
        this.lockAFirst = lockAFirst;
    }

    @Override
    public void run() {
        while (true) {

            if (lockAFirst) {
                sellCombo(roomA, roomB);
            } else {
                sellCombo(roomB, roomA);
            }
        }
    }

    private void sellCombo(TicketPool first, TicketPool second) {
        synchronized (first) {
            System.out.println(counterName + " đã khóa phòng đầu");

            try {
                Thread.sleep(500);
            } catch (Exception e) {
            }
            synchronized (second) {
                Ticket t1 = first.getAvailableTicket();
                Ticket t2 = second.getAvailableTicket();

                if (t1 != null && t2 != null) {
                    t1.setSold(true);
                    t2.setSold(true);

                    System.out.println(counterName +
                            " bán combo thành công: " + t1.getTicketId() + " & " + t2.getTicketId());
                } else {
                    System.out.println(counterName + " bán combo thất bại");
                }
            }
        }
    }
}
