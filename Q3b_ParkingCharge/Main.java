interface ParkingCharge {
    void calculateCharge();
    void displayParkingDetails();
}

abstract class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected int parkingHours;

    VehicleParking(String number, String type, int hours) {
        vehicleNumber = number;
        vehicleType = type;
        parkingHours = hours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    @Override
    public void calculateCharge() {
        int charge = (parkingHours <= 2)
                ? parkingHours * 20
                : 40 + (parkingHours - 2) * 10;
        System.out.println("Total Parking Charge: Rs. " + charge);
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        calculateCharge();
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    @Override
    public void calculateCharge() {
        int charge = (parkingHours <= 2)
                ? parkingHours * 50
                : 100 + (parkingHours - 2) * 30;
        System.out.println("Total Parking Charge: Rs. " + charge);
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        calculateCharge();
    }
}

public class Main {
    public static void main(String[] args) {
        ParkingCharge parking;

        parking = new TwoWheeler("KA01AB1234", 4);
        System.out.println("TWO WHEELER PARKING DETAILS");
        parking.displayParkingDetails();

        System.out.println();
        parking = new FourWheeler("KA02CD5678", 5);
        System.out.println("FOUR WHEELER PARKING DETAILS");
        parking.displayParkingDetails();
    }
}
