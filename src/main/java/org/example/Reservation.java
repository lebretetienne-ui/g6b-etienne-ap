package org.example;

import java.time.LocalDate;

public class Reservation {

    private static int counter = 0;

    private String reservationNumber;
    private LocalDate reservationDate;
    private ReservationStatus status;

    private Passenger passenger;   // 1
    private Flight flight;         // 1

    // Registers itself on both sides of the association.
    public Reservation(Passenger passenger, Flight flight) {
        counter++;
        this.reservationNumber = "R" + counter;
        this.reservationDate = LocalDate.now();
        this.status = ReservationStatus.PENDING;
        this.passenger = passenger;
        this.flight = flight;
        passenger.addReservation(this);
        flight.addReservation(this);
    }

    public String getReservationNumber() { return reservationNumber; }
    public LocalDate getReservationDate() { return reservationDate; }
    public ReservationStatus getStatus() { return status; }
    public Passenger getPassenger() { return passenger; }
    public Flight getFlight() { return flight; }

    // Diagram method: confirmerReservation()
    public boolean confirmReservation() {
        if (status == ReservationStatus.PENDING) {
            status = ReservationStatus.CONFIRMED;
            return true;
        }
        return false;
    }

    // Diagram method: annulerReservation()
    public void cancelReservation() {
        status = ReservationStatus.CANCELLED;
    }

    // Diagram method: modifierReservation() - move the booking to another flight
    public boolean modifyReservation(Flight newFlight) {
        if (status == ReservationStatus.CANCELLED || !newFlight.canBook()) {
            return false;
        }
        flight.removeReservation(this);
        flight = newFlight;
        flight.addReservation(this);
        return true;
    }

    @Override
    public String toString() {
        return reservationNumber + " - " + passenger.getName() + " on " + flight.getFlightNumber()
                + " [" + status + "]";
    }
}
