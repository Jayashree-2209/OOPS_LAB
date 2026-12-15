import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] seats = new boolean[6];

    void reserveSeat(int seatNumber)
            throws SeatAlreadyBookedException {

        if (seatNumber < 1 || seatNumber > 5) {
            throw new IllegalArgumentException("Invalid seat number!");
        }

        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException(
                "Seat is already booked!"
            );
        }

        seats[seatNumber] = true;

        System.out.println("Seat " + seatNumber +
                           " booked successfully!");
    }
}

public class ReservationDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.println("RAILWAY RESERVATION SYSTEM");
            System.out.println("Available seats: 1 to 5");

            System.out.print("Enter seat number: ");
            int seat = sc.nextInt();

            r.reserveSeat(seat);

        }
        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (java.util.InputMismatchException e) {
            System.out.println("Incorrect input! Enter a number.");
        }
        catch (Exception e) {
            System.out.println("An error occurred: " + e);
        }
        finally {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}

