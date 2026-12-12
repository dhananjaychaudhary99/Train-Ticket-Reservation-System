package com.booking.train;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class ReservationSystem {
    private final Map<String, Train> trains = new LinkedHashMap<>();
    private final Map<String, Ticket> tickets = new LinkedHashMap<>();
    private final AtomicLong pnrSequence = new AtomicLong(1000000001L);

    public void addTrain(Train train) {
        if (train == null) {
            throw new IllegalArgumentException("Train is required.");
        }
        String key = train.getNumber().toUpperCase(Locale.ROOT);
        if (trains.containsKey(key)) {
            throw new IllegalArgumentException("A train with number " + train.getNumber() + " already exists.");
        }
        trains.put(key, train);
    }

    public List<Train> getTrains() {
        return Collections.unmodifiableList(new ArrayList<>(trains.values()));
    }

    public Optional<Train> getTrain(String trainNumber) {
        if (trainNumber == null || trainNumber.trim().isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(trains.get(trainNumber.trim().toUpperCase(Locale.ROOT)));
    }

    public List<Train> searchTrains(String source, String destination) {
        if (source == null || source.trim().isEmpty()) {
            throw new IllegalArgumentException("Source cannot be blank.");
        }
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination cannot be blank.");
        }

        List<Train> matches = new ArrayList<>();
        for (Train train : trains.values()) {
            if (train.matchesRoute(source, destination)) {
                matches.add(train);
            }
        }
        return Collections.unmodifiableList(matches);
    }

    public synchronized Ticket bookTicket(String trainNumber, Passenger passenger, int seatCount) {
        Train train = getTrain(trainNumber)
                .orElseThrow(() -> new IllegalArgumentException("Train not found: " + trainNumber));
        if (passenger == null) {
            throw new IllegalArgumentException("Passenger is required.");
        }
        train.reserveSeats(seatCount);

        String pnr = "PNR" + pnrSequence.getAndIncrement();
        Ticket ticket = new Ticket(pnr, passenger, train, seatCount);
        tickets.put(pnr, ticket);
        return ticket;
    }

    public Optional<Ticket> findTicket(String pnr) {
        if (pnr == null || pnr.trim().isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(tickets.get(pnr.trim().toUpperCase(Locale.ROOT)));
    }

    public synchronized boolean cancelTicket(String pnr) {
        Ticket ticket = findTicket(pnr)
                .orElseThrow(() -> new IllegalArgumentException("Ticket not found for PNR: " + pnr));
        if (ticket.getStatus() == Ticket.Status.CANCELLED) {
            throw new IllegalStateException("Ticket is already cancelled.");
        }
        ticket.cancel();
        ticket.getTrain().cancelSeats(ticket.getSeatCount());
        return true;
    }

    public List<Ticket> getTickets() {
        return Collections.unmodifiableList(new ArrayList<>(tickets.values()));
    }
}
