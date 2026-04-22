package corestructure;

public interface Bookable {
    void bookSeat(int seatNumber);
    void cancelBooking(int seatNumber);
    double calculateFare(double distance);
}
