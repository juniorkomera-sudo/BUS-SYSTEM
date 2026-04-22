package corestructure;


public class SchoolBus extends BusManager {

    private String schoolName; // specific attribute

    public SchoolBus(String vehicleId,int capacity, String vehicleName,
                     String fuelType, String location, String status,
                     String driverName, String busNumber, String route,
                     String schoolName) {

        super(vehicleId, capacity, vehicleName, fuelType, location, status,
                driverName, busNumber, route);
        this.schoolName = schoolName;
    }

    @Override
    public void startVehicle() {
        System.out.println("School Bus starting with safety checks...");
    }

    @Override
    public boolean checkAvailability() {
        return true; // always available for school schedule
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println("Ensuring safety standards for students...");
    }

    @Override
    public String toString() {
        return super.toString() + ", School: " + schoolName;
    }
    @Override
    public String displayInfo() {
        return super.displayInfo() +
                "\nType: SchoolBus" +
                "\nSchool Name: " + schoolName +
                "\n====================================";
    }
}


