package corestructure;

public class Ticket {
    private String ticketId;
    private Passenger passenger;
    private BusManager bus;
    private int seatNumber;
    private double price;

    public Ticket(String ticketId, Passenger passenger, BusManager bus,
                  int seatNumber, double price) {
        this.ticketId = ticketId;
        this.passenger = passenger;
        this.bus = bus;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    public double calculatePrice(double distance) {
        return distance * 100;
    }

    @Override
    public String toString() {
        return "Ticket: " + ticketId + ", Seat: " + seatNumber + ", Price: " + price;
    }
}