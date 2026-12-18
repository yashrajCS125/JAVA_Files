// Abstract base class EnergySource
abstract class EnergySource {
    protected String sourceId;
    protected String sourceName;
    protected double energyGenerated; // in kWh

    // Constructor to initialize members
    public EnergySource(String sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    // Abstract method to be implemented by subclasses
    public abstract double calculateEfficiency();

    // Concrete method to display common source details
    public void displayDetails() {
        System.out.println("\n--- Energy Source Details ---");
        System.out.println("Source ID        : " + sourceId);
        System.out.println("Source Name      : " + sourceName);
        System.out.println("Energy Generated : " + energyGenerated + " kWh");
        System.out.println("Efficiency       : " + String.format("%.2f", calculateEfficiency()) + "%");
    }
}

// Derived class SolarEnergy
class SolarEnergy extends EnergySource {
    
    public SolarEnergy(String sourceId, double energyGenerated) {
        super(sourceId, "Solar Power Station", energyGenerated);
    }

    // Implement efficiency: (Energy Generated / 5000) * 100
    @Override
    public double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100;
    }
}

// Derived class WindEnergy
class WindEnergy extends EnergySource {
    
    public WindEnergy(String sourceId, double energyGenerated) {
        super(sourceId, "Wind Turbine Farm", energyGenerated);
    }

    // Implement efficiency: (Energy Generated / 8000) * 100
    @Override
    public double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100;
    }
}

// Main class to demonstrate Dynamic Method Dispatch
public class EnergySystemDemo {
    public static void main(String[] args) {
        // Declare a reference of the abstract class EnergySource
        EnergySource sourceRef;

        // Dynamic Method Dispatch: Assign SolarEnergy object to the reference
        sourceRef = new SolarEnergy("SOL-401", 3500.0);
        // Overridden method calculateEfficiency() called inside displayDetails() 
        // resolves to SolarEnergy's version at runtime
        sourceRef.displayDetails();

        // Dynamic Method Dispatch: Assign WindEnergy object to the same reference
        sourceRef = new WindEnergy("WND-802", 5200.0);
        // Overridden method calculateEfficiency() now resolves to WindEnergy's version
        sourceRef.displayDetails();
    }
}
