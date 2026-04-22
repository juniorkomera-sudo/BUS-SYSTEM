package corestructure;

public class Payment {
    private String paymentId;
    private double amount;
    private String method;
    private String status;

    public Payment(String paymentId, double amount, String method) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.method = method;
        this.status = "Pending";
    }

    public void processPayment() {
        status = "Completed";
        System.out.println("Payment successful");
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId +
                ", Amount: " + amount + " RWF" +
                ", Method: " + method +
                ", Status: " + status;
    }
}
