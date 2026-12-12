package com.booking.train;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TrainTest {
    private ReservationSystem system;

    @BeforeEach
    void setUp() {
        system = new ReservationSystem();
        system.addTrain(new Train("12001", "Shatabdi Express", "Delhi", "Jaipur", 100));
    }

    @Test
    void rejectsBlankTrainFields() {
        assertThrows(IllegalArgumentException.class,
                () -> new Train("", "Shatabdi", "Delhi", "Jaipur", 100));
    }

    @Test
    void rejectsInvalidSeatCount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Train("12001", "Shatabdi", "Delhi", "Jaipur", 0));
    }

    @Test
    void rejectsDuplicateTrainNumberIgnoringCase() {
        assertThrows(IllegalArgumentException.class,
                () -> system.addTrain(
                        new Train("12001", "Duplicate", "Delhi", "Jaipur", 50)));
    }

    @Test
    void searchesTrainsByRouteIgnoringCase() {
        List<Train> matches = system.searchTrains("delhi", "JAIPUR");

        assertEquals(1, matches.size());
        assertEquals("12001", matches.get(0).getNumber());
    }

    @Test
    void booksTicketAndUpdatesSeatAvailability() {
        Ticket ticket = system.bookTicket(
                "12001",
                new Passenger("Asha Rao", 30, "Female"),
                3);

        assertTrue(ticket.getPnr().startsWith("PNR"));
        assertEquals(97, system.getTrain("12001").orElseThrow().getAvailableSeats());
        assertEquals(Ticket.Status.CONFIRMED, ticket.getStatus());
    }

    @Test
    void rejectsBookingWhenSeatsAreUnavailable() {
        assertThrows(IllegalStateException.class,
                () -> system.bookTicket(
                        "12001",
                        new Passenger("Asha Rao", 30, "Female"),
                        101));
    }

    @Test
    void verifiesAndCancelsTicket() {
        Ticket ticket = system.bookTicket(
                "12001",
                new Passenger("Asha Rao", 30, "Female"),
                2);

        Optional<Ticket> found = system.findTicket(ticket.getPnr());
        assertTrue(found.isPresent());
        assertTrue(system.cancelTicket(ticket.getPnr()));
        assertEquals(Ticket.Status.CANCELLED, ticket.getStatus());
        assertEquals(100, system.getTrain("12001").orElseThrow().getAvailableSeats());
        assertThrows(IllegalStateException.class, () -> system.cancelTicket(ticket.getPnr()));
    }

    @Test
    void rejectsPassengerWithInvalidAge() {
        assertThrows(IllegalArgumentException.class,
                () -> new Passenger("Asha Rao", 0, "Female"));
    }

    @Test
    void rejectsUnknownTrain() {
        assertThrows(IllegalArgumentException.class,
                () -> system.bookTicket(
                        "99999",
                        new Passenger("Asha Rao", 30, "Female"),
                        1));
    }

    @Test
    void cannotSearchWithBlankRoute() {
        assertThrows(IllegalArgumentException.class,
                () -> system.searchTrains("", "Jaipur"));
    }

    @Test
    void canCancelMultipleSeatBooking() {
        Ticket ticket = system.bookTicket(
                "12001",
                new Passenger("Asha Rao", 30, "Female"),
                40);

        assertTrue(system.cancelTicket(ticket.getPnr()));
        assertEquals(Ticket.Status.CANCELLED, ticket.getStatus());
        assertEquals(100, system.getTrain("12001").orElseThrow().getAvailableSeats());
    }

    @Test
    void findsTicketWithoutCaseSensitivity() {
        Ticket ticket = system.bookTicket(
                "12001",
                new Passenger("Asha Rao", 30, "Female"),
                1);

        Optional<Ticket> found = system.findTicket(ticket.getPnr().toLowerCase());
        assertTrue(found.isPresent());
        assertEquals(ticket.getPnr(), found.get().getPnr());
    }

    @Test
    void ticketBookingUsesUniquePnrValues() {
        Ticket first = system.bookTicket(
                "12001",
                new Passenger("Aarav Sharma", 28, "Male"),
                1);
        Ticket second = system.bookTicket(
                "12001",
                new Passenger("Priya Mehta", 34, "Female"),
                1);

        assertTrue(first.getPnr().startsWith("PNR"));
        assertTrue(second.getPnr().startsWith("PNR"));
        assertTrue(!first.getPnr().equals(second.getPnr()));
    }
}
