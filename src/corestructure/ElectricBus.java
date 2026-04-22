package corestructure;

public class ElectricBus extends BusManager {

    private int batteryCapacity;

    public ElectricBus(String vehicleId,int capacity, String vehicleName,
                       String fuelType, String location, String status,
                       String driverName, String busNumber, String route,
                       int batteryCapacity) {

        super(vehicleId,capacity, vehicleName,  fuelType, location, status,
                driverName, busNumber, route);
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public double calculateFuelConsumption() {
        return 0; // electric
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println("Battery check completed.");
    }

    @Override
    public String toString() {
        return super.toString() + ", Battery: " + batteryCapacity;
    }
    @Override
    public String displayInfo() {
        return super.displayInfo() +
                "\nType: ElectricBus" +
                "\nBattery Capacity: " + batteryCapacity + " kWh" +
                "\n====================================";
    }

}
