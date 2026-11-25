


import java.util.Scanner;

public class RailwayTicketReservation {

    static class Passenger {
        String name;
        int age;
        double ticketPrice;
        String status;

        Passenger(String name, int age, double ticketPrice) {
            this.name = name;
            this.age = age;
            this.ticketPrice = ticketPrice;
            this.status = "Booked";
        }

        void display() {
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Ticket Price: " + ticketPrice);
            System.out.println("Booking Status: " + status);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Exception 1: NullPointerException
        try {
            Passenger p = null;
            System.out.println(p.name);
        } catch (NullPointerException e) {
            System.out.println("Exception 1: Passenger reference is null.");
        }

        // Exception 2: NumberFormatException
        try {
            String price = "abc";
            double ticketPrice = Double.parseDouble(price);
            System.out.println(ticketPrice);
        } catch (NumberFormatException e) {
            System.out.println("Exception 2: Invalid ticket price.");
        }

        // Exception 3: NegativeArraySizeException
        try {
            Passenger arr[] = new Passenger[-5];
        } catch (NegativeArraySizeException e) {
            System.out.println("Exception 3: Array size cannot be negative.");
        }

        System.out.println("\n--- Railway Ticket Reservation ---");

        System.out.print("Enter number of passengers: ");
        int n = sc.nextInt();
        sc.nextLine();

        Passenger passengers[] = new Passenger[n];
        double totalAmount = 0;

        // Booking passengers
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Passenger " + (i + 1) + " Details:");

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            System.out.print("Enter ticket price: ");
            double price = sc.nextDouble();
            sc.nextLine();

            passengers[i] = new Passenger(name, age, price);

            totalAmount += price;
        }

        // Display passenger details
        System.out.println("\n--- Passenger Details ---");

        for (int i = 0; i < n; i++) {
            passengers[i].display();
            System.out.println("----------------------");
        }

        // Total booking amount
        System.out.println("Total Booking Amount: " + totalAmount);

        // Search passenger by name
        System.out.print("\nEnter passenger name to search: ");
        String searchName = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < n; i++) {

            if (passengers[i].name.equalsIgnoreCase(searchName)) {

                System.out.println("\nPassenger Found:");
                passengers[i].display();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Passenger not found.");
        }

        sc.close();
    }
}
