package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Flight {

    private String flightNumber;
    private Airport origin;
    private Airport destination;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private FlightStatus status = FlightStatus.NOT_PLANNED;

    private Airplane airplane;                                  // 1
    private List<Reservation> reservations = new ArrayList<>(); // *

    public Flight(String flightNumber, Airplane airplane, Airport origin, Airport destination,
                  LocalDateTime departureDateTime, LocalDateTime arrivalDateTime) {
        this.flightNumber = flightNumber;
        this.airplane = airplane;
        this.origin = origin;
        this.destination = destination;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
    }

    public String getFlightNumber() { return flightNumber; }
    public Airport getOrigin() { return origin; }
    public Airport getDestination() { return destination; }
    public LocalDateTime getDepartureDateTime() { return departureDateTime; }
    public LocalDateTime getArrivalDateTime() { return arrivalDateTime; }
    public FlightStatus getStatus() { return status; }
    public Airplane getAirplane() { return airplane; }

    // Diagram method: planifierVol()
    // Reserves the plane and registers the flight at both airports.
    public boolean planFlight() {
        if (status == FlightStatus.PLANNED || !arrivalDateTime.isAfter(departureDateTime)) {
            return false;
        }
        if (!airplane.assignFlight(this)) {
            return false;   // plane not available
        }
        origin.assignFlight(this);
        destination.assignFlight(this);
        status = FlightStatus.PLANNED;
        return true;
    }

    // Diagram method: annulerVol()
    public void cancelFlight() {
        if (status == FlightStatus.CANCELLED) {
            return;
        }
        status = FlightStatus.CANCELLED;
        airplane.removeFlight(this);
        for (Reservation r : getReservations()) {
            r.cancelReservation();
        }
    }

    // Diagram method: modifierVol()
    // Changes the schedule; if the flight is planned, the plane must still be free.
    public boolean modifyFlight(LocalDateTime newDeparture, LocalDateTime newArrival) {
        if (status == FlightStatus.CANCELLED || !newArrival.isAfter(newDeparture)) {
            return false;
        }
        LocalDateTime oldDeparture = departureDateTime;
        LocalDateTime oldArrival = arrivalDateTime;

        if (status == FlightStatus.PLANNED) {
            airplane.removeFlight(this);
            departureDateTime = newDeparture;
            arrivalDateTime = newArrival;
            if (!airplane.assignFlight(this)) {   // conflict: restore the old schedule
                departureDateTime = oldDeparture;
                arrivalDateTime = oldArrival;
                airplane.assignFlight(this);
                return false;
            }
        } else {
            departureDateTime = newDeparture;
            arrivalDateTime = newArrival;
        }
        return true;
    }

    // Diagram method: ListingPassager()
    public List<Passenger> listPassengers() {
        List<Passenger> passengers = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getStatus() != ReservationStatus.CANCELLED) {
                passengers.add(r.getPassenger());
            }
        }
        return passengers;
    }

    private int activeReservationCount() {
        int count = 0;
        for (Reservation r : reservations) {
            if (r.getStatus() != ReservationStatus.CANCELLED) {
                count++;
            }
        }
        return count;
    }

    // A flight can be booked if it is planned and still has free seats.
    public boolean canBook() {
        return status == FlightStatus.PLANNED && activeReservationCount() < airplane.getCapacity();
    }

    void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    void removeReservation(Reservation reservation) {
        reservations.remove(reservation);
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    @Override
    public String toString() {
        return flightNumber + ": " + origin + " -> " + destination
                + " (" + departureDateTime + " - " + arrivalDateTime + ") [" + status + "]";
    }
}
