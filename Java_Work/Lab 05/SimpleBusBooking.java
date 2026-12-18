//develop a a java program to simulate a bus reservation system where multiple customers attempt to book same seat simultaneously. create a class BusReservation to maintain seat details and demonstrate the occurrence of arrays condition when synchronization is not used and how synchronization ensures safe access to the shared resources. 

class BusReservation {
    // Shared resource: Only 1 ticket is left for the last seat
    int availableSeats = 1;

    // 1. UNSYNCHRONIZED: Causes a Race Condition (Double Booking)
    void bookUnsafe(String name) {
        if (availableSeats > 0) {
            System.out.println(name + ": Seat available! Booking...");
            try { Thread.sleep(500); } catch (Exception e) {} // Delay to show race condition
            availableSeats--;
            System.out.println(name + ": Booked! Seats left = " + availableSeats);
        } else {
            System.out.println(name + ": Sorry, seat already booked.");
        }
    }

    // 2. SYNCHRONIZED: Prevents Race Condition (Safe Booking)
    synchronized void bookSafe(String name) {
        if (availableSeats > 0) {
            System.out.println(name + ": Seat available! Booking...");
            try { Thread.sleep(500); } catch (Exception e) {}
            availableSeats--;
            System.out.println(name + ": Booked! Seats left = " + availableSeats);
        } else {
            System.out.println(name + ": Sorry, seat already booked.");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    String name;
    boolean isSafe;

    Customer(BusReservation bus, String name, boolean isSafe) {
        this.bus = bus;
        this.name = name;
        this.isSafe = isSafe;
    }

    public void run() {
        if (isSafe) {
            bus.bookSafe(name);
        } else {
            bus.bookUnsafe(name);
        }
    }
}

public class SimpleBusBooking {
    public static void main(String[] args) throws Exception {
        System.out.println("--- WITHOUT SYNCHRONIZATION (Race Condition) ---");
        BusReservation bus1 = new BusReservation();
        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);
        c1.start();
        c2.start();

        Thread.sleep(1500); // Wait 1.5 seconds before running the second test

        System.out.println("\n--- WITH SYNCHRONIZATION (Safe) ---");
        BusReservation bus2 = new BusReservation();
        Customer c3 = new Customer(bus2, "Customer 1", true);
        Customer c4 = new Customer(bus2, "Customer 2", true);
        c3.start();
        c4.start();
    }
}
