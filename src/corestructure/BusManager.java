package corestructure;


public class BusManager extends Vehicle implements Bookable, Trackable {

    private String driverName;
    private String busNumber;
    private String routeAssigned;

    public BusManager() {}

    public BusManager(String vehicleId,int capacity, String vehicleName,
                      String fuelType, String currentLocation, String status,
                      String driverName, String busNumber, String routeAssigned) {

        super(vehicleId,capacity, vehicleName,  fuelType, currentLocation, status);
        this.driverName = driverName;
        this.busNumber = busNumber;
        this.routeAssigned = routeAssigned;
    }


    @Override
    public void startVehicle() {
        System.out.println("Bus started");
    }

    @Override
    public void stopVehicle() {
        System.out.println("Bus stopped");
    }

    @Override
    public double calculateFuelConsumption() {
        return 10.5; // example
    }

    @Override
    public boolean checkAvailability() {
        return true;
    }

    @Override
    public void assignRoute(String route) {
        this.routeAssigned = route;
    }

    @Override
    public void updateLocation(String location) {
        setCurrentLocation(location);
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println("Maintenance checked");
    }

    @Override
    public void generateVehicleReport() {
        System.out.println(this.toString());
    }


    @Override
    public void bookSeat(int seatNumber) {
        System.out.println("Seat " + seatNumber + " booked.");
    }

    @Override
    public void cancelBooking(int seatNumber) {
        System.out.println("Seat " + seatNumber + " cancelled.");
    }

    @Override
    public double calculateFare(double distance) {
        return distance * 50;
    }

    @Override
    public void trackLocation() {
        System.out.println("Current location: " + getCurrentLocation());
    }

    @Override
    public void updateStatus(String status) {
        setStatus(status);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Driver: " + driverName +
                ", Bus No: " + busNumber +
                ", Route: " + routeAssigned;
    }
    public String displayInfo() {
        return "====================================\n" +
                "BUS INFORMATION\n" +
                "ID: " + getVehicleId() + "\n" +
                "Name: " + getVehicleName() + "\n" +
                "Capacity: " + getCapacity() + "\n" +
                "Fuel Type: " + getFuelType() + "\n" +
                "Location: " + getCurrentLocation() + "\n" +
                "Status: " + getStatus() + "\n" +
                "Driver Info Included\n" +
                "====================================";
    }
}