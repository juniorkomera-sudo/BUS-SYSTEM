package corestructure;

public class TouristBus extends BusManager {

    private boolean guideAvailable; // specific attribute

    public TouristBus(String vehicleId,int capacity, String vehicleName,
                      String fuelType, String location, String status,
                      String driverName, String busNumber, String route,
                      boolean guideAvailable) {

        super(vehicleId,capacity, vehicleName,  fuelType, location, status,
                driverName, busNumber, route);
        this.guideAvailable = guideAvailable;
    }

    @Override
    public void startVehicle() {
        System.out.println("Tourist Bus starting with guide briefing...");
    }

    @Override
    public double calculateFuelConsumption() {
        return 11.0;
    }

    @Override
    public void generateVehicleReport() {
        System.out.println("TouristBus Report: " + this);
    }

    @Override
    public String toString() {
        return super.toString() + ", Guide Available: " + guideAvailable;
    }
    @Override
    public String displayInfo() {
        return super.displayInfo() +
                "\nType: TouristBus" +
                "\nTour Guide Available: " + guideAvailable +
                "\n====================================";
    }
}

