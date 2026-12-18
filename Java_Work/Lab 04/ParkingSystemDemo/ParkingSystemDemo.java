// 1. Define the ParkingCharge interface
interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

// 2. Define the base class VehicleParking
class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;

    // Constructor to initialize members
    public VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

// 3. Derive TwoWheeler from VehicleParking and implement ParkingCharge
class TwoWheeler extends VehicleParking implements ParkingCharge {
    
    public TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two-Wheeler", parkingHours);
    }

    // Charge: Rs. 20/hr for first 2 hours, Rs. 10/hr for additional hours
    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {
            return (2 * 20) + ((parkingHours - 2) * 10);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("--- Vehicle Parking Receipt ---");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours + " hours");
        System.out.println("Total Charge   : Rs. " + calculateCharge());
        System.out.println("--------------------------------");
    }
}

// 4. Derive FourWheeler from VehicleParking and implement ParkingCharge
class FourWheeler extends VehicleParking implements ParkingCharge {
    
    public FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four-Wheeler", parkingHours);
    }

    // Charge: Rs. 50/hr for first 2 hours, Rs. 30/hr for additional hours
    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {
            return (2 * 50) + ((parkingHours - 2) * 30);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("--- Vehicle Parking Receipt ---");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type   : " + vehicleType);
        System.out.println("Parking Hours  : " + parkingHours + " hours");
        System.out.println("Total Charge   : Rs. " + calculateCharge());
        System.out.println("--------------------------------");
    }
}

// 5. Main class to demonstrate Runtime Polymorphism
public class ParkingSystemDemo {
    public static void main(String[] args) {
        // Declare reference of interface ParkingCharge
        ParkingCharge parkingRef;

        System.out.println("Demonstrating Runtime Polymorphism:\n");

        // Point interface reference to a TwoWheeler object (5 hours)
        // Expected: (2 * 20) + (3 * 10) = 40 + 30 = Rs. 70
        parkingRef = new TwoWheeler("MH-12-AB-1234", 5);
        parkingRef.displayParkingDetails(); // Dynamic method dispatch resolved at runtime

        System.out.println(); // Space for cleaner output

        // Point the SAME interface reference to a FourWheeler object (4 hours)
        // Expected: (2 * 50) + (2 * 30) = 100 + 60 = Rs. 160
        parkingRef = new FourWheeler("DL-01-XY-5678", 4);
        parkingRef.displayParkingDetails(); // Dynamic method dispatch resolved at runtime
    }
}
