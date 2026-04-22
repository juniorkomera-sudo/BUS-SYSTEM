package corestructure;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        ArrayList<BusManager> buses = new ArrayList<>();
        ArrayList<Ticket> tickets = new ArrayList<>();
        ArrayList<Payment> payments = new ArrayList<>();

        int choice;

        System.out.println("=================================");
        System.out.println("   WELCOME TO BUS SYSTEM");
        System.out.println("=================================");

        do {
            System.out.println("\n1. Create Bus");
            System.out.println("2. Book Ticket");
            System.out.println("3. View bus info");
            System.out.println("4. Make Payment");
            System.out.println("5. View Tickets");
            System.out.println("6. Track Bus");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {


                case 1:

                    System.out.print("Enter bus type:(city/electric/express/luxury/school/tourist): ");
                    String type = sc.nextLine();

                    try {
                        BusManager bus = BusFactory.createBus(type);
                        buses.add(bus);

                        System.out.println("Bus created successfully!");
                        System.out.println(bus.displayInfo());

                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;


                case 2:

                    if (buses.isEmpty()) {
                        System.out.println("No buses available.");
                        break;
                    }

                    System.out.print("Enter passenger name: ");
                    String name = sc.nextLine();

                    Passenger passenger = new Passenger(
                            "P" + (tickets.size() + 1),
                            name,
                            "0780000000",
                            "email@test.com"
                    );

                    System.out.print("Enter seat number: ");
                    int seat = sc.nextInt();
                    sc.nextLine();

                    BusManager bus = buses.get(0);

                    bus.bookSeat(seat);

                    double price = bus.calculateFare(10); // example distance

                    Ticket ticket = new Ticket(
                            "T" + (tickets.size() + 1),
                            passenger,
                            bus,
                            seat,
                            price
                    );

                    tickets.add(ticket);

                    System.out.println("\nTicket created successfully!");
                    System.out.println(ticket);

                    break;


                case 3:

                    System.out.println("\n========= ALL BUSES =========\n");

                    if (buses.isEmpty()) {
                        System.out.println("No buses registered.");
                    } else {
                        for (BusManager b : buses) {
                            System.out.println(b.displayInfo());
                        }
                    }

                    break;


                case 4:
                    if (buses.isEmpty()) {
                        System.out.println("No buses available. Create a bus first.");
                        break;
                    }

                    System.out.print("Enter amount to pay: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter payment method (Cash/MobileMoney/Card): ");
                    String method = sc.nextLine();

                    Payment payment = new Payment(
                            "PAY" + (payments.size() + 1),
                            amount,
                            method
                    );

                    payment.processPayment();

                    payments.add(payment);

                    System.out.println("\nPayment completed successfully!");
                    System.out.println(payment);

                    break;




                case 5:

                    System.out.println("\n========= ALL TICKETS =========\n");

                    if (tickets.isEmpty()) {
                        System.out.println("No tickets available.");
                    } else {
                        for (Ticket t : tickets) {
                            System.out.println(t);
                        }
                    }

                    break;


                case 6:

                    if (buses.isEmpty()) {
                        System.out.println("No buses available.");
                        break;
                    }

                    buses.get(0).trackLocation();

                    break;


                case 7:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}