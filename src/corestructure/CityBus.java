package corestructure;

public class CityBus extends BusManager {

    private boolean hasWifi;

    public CityBus(String vehicleId,int capacity, String vehicleName,
                   String fuelType, String location, String status,
                   String driverName, String busNumber, String route,
                   boolean hasWifi) {

        super(vehicleId,capacity, vehicleName,  fuelType, location, status,
                driverName, busNumber, route);
        this.hasWifi = hasWifi;
    }

    @Override
    public void startVehicle() {
        System.out.println("City Bus starting...");
    }

    @Override
    public double calculateFuelConsumption() {
        return 8.0;
    }

    @Override
    public void generateVehicleReport() {
        System.out.println("CityBus Report: " + this);
    }

    @Override
    public String toString() {
        return super.toString() + ", Wifi: " + hasWifi;
    }
    @Override
    public String displayInfo() {
        return super.displayInfo() +
                "\nType: CityBus" +
                "\nWiFi: " + hasWifi +
                "\n====================================";
    }
}