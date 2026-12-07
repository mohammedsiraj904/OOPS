class BusReservation {
    private boolean booked = false;

    public void bookSeat(String name, boolean useSync) {
        if (useSync) {
            synchronized (this) { processBooking(name); }
        } else {
            processBooking(name);
        }
    }

    private void processBooking(String name) {
        if (!booked) {
            try { Thread.sleep(100); } catch (InterruptedException e) {}
            booked = true;
            System.out.println(name + " booked the seat!");
        } else {
            System.out.println(name + " failed: Seat already booked.");
        }
    }

    public void reset() { booked = false; }
}

public class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {
        BusReservation bus = new BusReservation();

        System.out.println("--- Unsafe (Race Condition) ---");
        Thread t1 = new Thread(() -> bus.bookSeat("Rahul", false));
        Thread t2 = new Thread(() -> bus.bookSeat("Priya", false));
        t1.start(); t2.start();
        t1.join(); t2.join();

        bus.reset();

        System.out.println("\n--- Safe (Synchronized) ---");
        Thread t3 = new Thread(() -> bus.bookSeat("Rahul", true));
        Thread t4 = new Thread(() -> bus.bookSeat("Priya", true));
        t3.start(); t4.start();
    }
}
