import java.util.InputMismatchException;
import java.util.Scanner;

// 3. Custom Exception class
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

// Reservation class
class Reservation {
    // Array to track 5 seats (false = available, true = booked)
    boolean[] seats = new boolean[5]; 

    // Method to reserve a seat
    void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        // 1. Handle invalid seat numbers (valid range: 1 to 5)
        if (seatNumber < 1 || seatNumber > 5) {
            throw new ArrayIndexOutOfBoundsException("Invalid seat number! Choose between 1 and 5.");
        }

        // 3. Throw custom exception if seat is already booked
        if (seats[seatNumber - 1] == true) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked!");
        }

        // Book the seat
        seats[seatNumber - 1] = true;
        System.out.println("Success: Seat " + seatNumber + " has been reserved.");
    }
}

// Main class
public class RailwaySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation res = new Reservation();

        // Pre-booking Seat 2 so you can easily test the custom exception
        res.seats[1] = true; 

        try {
            System.out.println("Note: Seat 2 is already booked.");
            System.out.print("Enter seat number to book (1-5): ");
            
            // 2. Throws InputMismatchException if user enters text/symbols
            int seatNo = sc.nextInt(); 

            // Call method to reserve seat
            res.reserveSeat(seatNo);

        // 4. Multiple catch clauses
        } catch (InputMismatchException e) {
            System.out.println("Error: Incorrect input! Please enter a valid number.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (SeatAlreadyBookedException e) {
            System.out.println("Error: " + e.getMessage());
            
        // 5. Finally block for transaction completion status
        } finally {
            System.out.println("Transaction completed.");
            sc.close();
        }
    }
}
