package corestructure;

public class LuxuryBus extends BusManager {

    private boolean hasAC;

    public LuxuryBus(String vehicleId,int capacity, String vehicleName,
                     String fuelType, String location, String status,
                     String driverName, String busNumber, String route,
                     boolean hasAC) {

        super(vehicleId,capacity, vehicleName,  fuelType, location, status,
                driverName, busNumber, route);
        this.hasAC = hasAC;
    }

    @Override
    public void startVehicle() {
        System.out.println("Luxury Bus starting smoothly...");
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println("Checking AC system and comfort features...");
    }

    @Override
    public double calculateFuelConsumption() {
        return 12.5;
    }

    @Override
    public String toString() {
        return super.toString() + ", AC Available: " + hasAC;
    }
    @Override
    public String displayInfo() {
        return super.displayInfo() +
                "\nType: LuxuryBus" +
                "\nAir Conditioning: " + hasAC +
                "\n====================================";
    }
}

