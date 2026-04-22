package corestructure;

public class Booking {
    private String bookingId;
    private Passenger passenger;
    private Ticket ticket;
    private String status;

    public Booking(String bookingId, Passenger passenger, Ticket ticket) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.ticket = ticket;
        this.status = "Pending";
    }

    public void confirmBooking() {
        status = "Confirmed";
    }

    public void cancelBooking() {
        status = "Cancelled";
    }
}
