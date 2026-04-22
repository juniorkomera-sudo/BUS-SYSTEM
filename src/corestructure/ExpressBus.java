package corestructure;


public class ExpressBus extends BusManager {

    private int maxSpeed;


    public ExpressBus(String vehicleId,int capacity, String vehicleName,
                      String fuelType, String location, String status,
                      String driverName, String busNumber, String route,
                      int maxSpeed) {

        super(vehicleId,capacity, vehicleName,  fuelType, location, status,
                driverName, busNumber, route);
        this.maxSpeed = maxSpeed;
    }


    @Override
    public void startVehicle() {
        System.out.println("Express Bus starting at high speed...");
    }

    @Override
    public double calculateFuelConsumption() {
        return 15.0;
    }

    @Override
    public void generateVehicleReport() {
        System.out.println("ExpressBus Report: " + this);
    }

    @Override
    public String toString() {
        return super.toString() + ", Max Speed: " + maxSpeed + " km/h";
    }
    @Override
    public String displayInfo() {
        return super.displayInfo() +
                "\nType: ExpressBus" +
                "\nMax Speed: " + maxSpeed + " km/h" +
                "\n====================================";
    }
}


