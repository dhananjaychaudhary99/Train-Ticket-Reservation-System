package com.booking.train;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ticket {
    public enum Status {
        CONFIRMED,
        CANCELLED
    }

    private final String pnr;
    private final Passenger passenger;
    private final Train train;
    private final int seatCount;
    private final LocalDateTime bookedAt;
    private Status status;

    public Ticket(String pnr, Passenger passenger, Train train, int seatCount) {
        if (pnr == null || pnr.trim().isEmpty()) {
            throw new IllegalArgumentException("PNR cannot be blank.");
        }
        if (passenger == null) {
            throw new IllegalArgumentException("Passenger is required.");
        }
        if (train == null) {
            throw new IllegalArgumentException("Train is required.");
        }
        if (seatCount <= 0) {
            throw new IllegalArgumentException("Seat count must be greater than zero.");
        }
        this.pnr = pnr.trim();
        this.passenger = passenger;
        this.train = train;
        this.seatCount = seatCount;
        this.bookedAt = LocalDateTime.now();
        this.status = Status.CONFIRMED;
    }

    public String getPnr() {
        return pnr;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Train getTrain() {
        return train;
    }

    public int getSeatCount() {
        return seatCount;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    public Status getStatus() {
        return status;
    }

    public void cancel() {
        if (status == Status.CANCELLED) {
            throw new IllegalStateException("Ticket is already cancelled.");
        }
        status = Status.CANCELLED;
    }

    @Override
    public String toString() {
        String bookedTime = bookedAt.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
        return "PNR: " + pnr
                + "\nStatus: " + status
                + "\nPassenger: " + passenger
                + "\nTrain: " + train
                + "\nSeats booked: " + seatCount
                + "\nBooked at: " + bookedTime;
    }
}
