import java.util.concurrent.CountDownLatch;

class BusReservation {
    boolean seatBooked = false;

    // Without synchronization
    void bookSeatWithoutSync(String name, CountDownLatch latch) {
        if (!seatBooked) {
            System.out.println(name + " found the seat available.");

            latch.countDown();

            try {
                latch.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            seatBooked = true;
            System.out.println(name + " successfully booked the seat.");
        } else {
            System.out.println(name + " could not book the seat.");
        }
    }

    // With synchronization
    synchronized void bookSeatWithSync(String name) {
        if (!seatBooked) {
            seatBooked = true;
            System.out.println(name + " successfully booked the seat.");
        } else {
            System.out.println(name + " could not book the seat. Already booked!");
        }
    }
}

public class BusReservationDemo {
    public static void main(String[] args) {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        CountDownLatch latch = new CountDownLatch(2);

        Thread t1 = new Thread(() ->
            bus1.bookSeatWithoutSync("Customer 1", latch)
        );

        Thread t2 = new Thread(() ->
            bus1.bookSeatWithoutSync("Customer 2", latch)
        );

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Thread t3 = new Thread(() ->
            bus2.bookSeatWithSync("Customer 1")
        );

        Thread t4 = new Thread(() ->
            bus2.bookSeatWithSync("Customer 2")
        );

        t3.start();
        t4.start();
    }
}



