import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private boolean[] seats = new boolean[10];

    void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > seats.length) {
            throw new IllegalArgumentException("Invalid seat number. Choose 1 to 10.");
        }
        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked.");
        }
        seats[seatNumber - 1] = true;
        System.out.println("Seat " + seatNumber + " booked successfully.");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation reservation = new Reservation();

        System.out.println("RAILWAY RESERVATION SYSTEM (Seats 1-10)");
        System.out.print("How many booking attempts? ");
        int attempts;
        try {
            attempts = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Incorrect input. Enter a whole number.");
            System.out.println("Transaction setup completed.");
            sc.close();
            return;
        }

        for (int i = 1; i <= attempts; i++) {
            System.out.print("\nEnter seat number for attempt " + i + ": ");
            try {
                int seat = sc.nextInt();
                reservation.reserveSeat(seat);
            } catch (SeatAlreadyBookedException e) {
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Incorrect user input. Please enter a number.");
                sc.next();
            } finally {
                System.out.println("Transaction attempt completed.");
            }
        }
        sc.close();
    }
}
