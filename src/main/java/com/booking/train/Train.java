package com.booking.train;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

public class Train {
    private final String number;
    private final String name;
    private final String source;
    private final String destination;
    private final int totalSeats;
    private int availableSeats;

    public Train(String number, String name, String source, String destination, int totalSeats) {
        this.number = requireText(number, "Train number");
        this.name = requireText(name, "Train name");
        this.source = requireText(source, "Source");
        this.destination = requireText(destination, "Destination");
        if (totalSeats <= 0) {
            throw new IllegalArgumentException("Total seats must be greater than zero.");
        }
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public String getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public synchronized void reserveSeats(int seatCount) {
        if (seatCount <= 0) {
            throw new IllegalArgumentException("Seat count must be greater than zero.");
        }
        if (seatCount > availableSeats) {
            throw new IllegalStateException("Not enough seats available.");
        }
        availableSeats -= seatCount;
    }

    public synchronized void cancelSeats(int seatCount) {
        if (seatCount <= 0) {
            throw new IllegalArgumentException("Seat count must be greater than zero.");
        }
        if (seatCount > totalSeats - availableSeats) {
            throw new IllegalArgumentException("Cannot cancel more seats than were booked.");
        }
        availableSeats += seatCount;
    }

    public boolean matchesRoute(String routeSource, String routeDestination) {
        return source.equalsIgnoreCase(requireText(routeSource, "Source"))
                && destination.equalsIgnoreCase(requireText(routeDestination, "Destination"));
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank.");
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Train other)) {
            return false;
        }
        return number.equalsIgnoreCase(other.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number.toLowerCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return number + " | " + name + " | " + source + " -> " + destination
                + " | Available seats: " + availableSeats;
    }

    public static void main(String[] args) {
        ReservationSystem system = createDefaultSystem();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            printWelcome();

            while (running) {
                printMenu();
                if (!scanner.hasNextLine()) {
                    System.out.println();
                    System.out.println("Input closed. Exiting the application.");
                    running = false;
                    continue;
                }
                String choice = scanner.nextLine().trim();

                try {
                    switch (choice) {
                        case "1" -> listTrains(system);
                        case "2" -> searchTrains(system, scanner);
                        case "3" -> addTrain(system, scanner);
                        case "4" -> bookTicket(system, scanner);
                        case "5" -> verifyTicket(system, scanner);
                        case "6" -> cancelTicket(system, scanner);
                        case "0" -> {
                            System.out.println("Thank you for using the Train Ticket Reservation System.");
                            running = false;
                        }
                        default -> System.out.println("Invalid option. Please choose a number from 0 to 6.");
                    }
                } catch (IllegalArgumentException | IllegalStateException exception) {
                    System.out.println("Error: " + exception.getMessage());
                }
            }
        }
    }

    private static ReservationSystem createDefaultSystem() {
        ReservationSystem system = new ReservationSystem();
        system.addTrain(new Train("12001", "Shatabdi Express", "Delhi", "Jaipur", 120));
        system.addTrain(new Train("12621", "Tamil Nadu Express", "Chennai", "Delhi", 180));
        system.addTrain(new Train("12951", "Mumbai Rajdhani", "Delhi", "Mumbai", 150));
        system.addTrain(new Train("12259", "Sealdah Duronto", "Delhi", "Kolkata", 160));
        system.addTrain(new Train("12301", "Howrah Rajdhani", "Howrah", "New Delhi", 140));
        system.addTrain(new Train("12618", "Mangala Lakshadweep Express", "Nagercoil", "Mumbai", 200));
        system.addTrain(new Train("22435", "Vande Bharat Express", "Varanasi", "New Delhi", 100));

        system.bookTicket(
                "12001",
                new Passenger("Aarav Sharma", 28, "Male"),
                2);
        system.bookTicket(
                "12951",
                new Passenger("Priya Mehta", 34, "Female"),
                3);
        return system;
    }

    private static void printWelcome() {
        System.out.println("==============================================");
        System.out.println(" Train Ticket Reservation System");
        System.out.println("==============================================");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. List trains");
        System.out.println("2. Search trains");
        System.out.println("3. Add train");
        System.out.println("4. Book ticket");
        System.out.println("5. Verify PNR");
        System.out.println("6. Cancel ticket");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void listTrains(ReservationSystem system) {
        List<Train> trains = system.getTrains();
        if (trains.isEmpty()) {
            System.out.println("No trains are available.");
            return;
        }
        System.out.println("\nAvailable trains:");
        trains.forEach(train -> System.out.println("- " + train));
    }

    private static void searchTrains(ReservationSystem system, Scanner scanner) {
        String source = readRequiredText(scanner, "Source");
        String destination = readRequiredText(scanner, "Destination");
        List<Train> matches = system.searchTrains(source, destination);

        if (matches.isEmpty()) {
            System.out.println("No trains found for " + source + " -> " + destination + ".");
            return;
        }

        System.out.println("\nMatching trains:");
        matches.forEach(train -> System.out.println("- " + train));
    }

    private static void addTrain(ReservationSystem system, Scanner scanner) {
        String number = readRequiredText(scanner, "Train number");
        String name = readRequiredText(scanner, "Train name");
        String source = readRequiredText(scanner, "Source");
        String destination = readRequiredText(scanner, "Destination");
        int seats = readPositiveInt(scanner, "Total seats");

        Train train = new Train(number, name, source, destination, seats);
        system.addTrain(train);
        System.out.println("Train added successfully.");
        System.out.println(train);
    }

    private static void bookTicket(ReservationSystem system, Scanner scanner) {
        String number = readRequiredText(scanner, "Train number");
        if (system.getTrain(number).isEmpty()) {
            throw new IllegalArgumentException("Train not found: " + number);
        }

        String name = readRequiredText(scanner, "Passenger name");
        int age = readInt(scanner, "Passenger age");
        String gender = readRequiredText(scanner, "Gender");
        int seats = readPositiveInt(scanner, "Number of seats");

        Passenger passenger = new Passenger(name, age, gender);
        Ticket ticket = system.bookTicket(number, passenger, seats);
        System.out.println("\nBooking confirmed.");
        System.out.println(ticket);
    }

    private static void verifyTicket(ReservationSystem system, Scanner scanner) {
        String pnr = readRequiredText(scanner, "PNR").toUpperCase(Locale.ROOT);
        Ticket ticket = system.findTicket(pnr)
                .orElseThrow(() -> new IllegalArgumentException("Ticket not found for PNR: " + pnr));
        System.out.println();
        System.out.println(ticket);
    }

    private static void cancelTicket(ReservationSystem system, Scanner scanner) {
        String pnr = readRequiredText(scanner, "PNR").toUpperCase(Locale.ROOT);
        system.cancelTicket(pnr);
        System.out.println("Ticket " + pnr + " cancelled successfully.");
    }

    private static String readRequiredText(Scanner scanner, String fieldName) {
        System.out.print(fieldName + ": ");
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank.");
        }
        return value;
    }

    private static int readPositiveInt(Scanner scanner, String fieldName) {
        int value = readInt(scanner, fieldName);
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " must be greater than zero.");
        }
        return value;
    }

    private static int readInt(Scanner scanner, String fieldName) {
        System.out.print(fieldName + ": ");
        String value = scanner.nextLine().trim();
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " must be a whole number.");
        }
    }
}
