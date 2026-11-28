abstract class EnergySource {
    protected int sourceID;
    protected String sourceName;
    protected double energyGenerated;

    EnergySource(int id, String name, double energy) {
        sourceID = id;
        sourceName = name;
        energyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("Source ID: " + sourceID);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.printf("Efficiency: %.2f%%%n", calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }
    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }
    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100;
    }
}

public class Main {
    public static void main(String[] args) {
        EnergySource source;

        source = new SolarEnergy(101, "Solar Energy", 4000);
        System.out.println("SOLAR ENERGY DETAILS");
        source.display();

        System.out.println();
        source = new WindEnergy(102, "Wind Energy", 6000);
        System.out.println("WIND ENERGY DETAILS");
        source.display();
    }
}
