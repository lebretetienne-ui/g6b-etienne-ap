package org.example;

import java.util.ArrayList;
import java.util.List;

public class Passenger extends Person {

    private String passport;
    private List<Reservation> reservations = new ArrayList<>();   // 1 — *

    public Passenger(String id, String name, String address, String contact, String passport) {
        super(id, name, address, contact);
        this.passport = passport;
    }

    public String getPassport() { return passport; }
    public void setPassport(String passport) { this.passport = passport; }

    // Called by the Reservation constructor to keep both sides in sync
    void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    // Diagram method: reserverVol()
    // Returns the new reservation, or null if the flight cannot be booked.
    public Reservation bookFlight(Flight flight) {
        if (!flight.canBook()) {
            return null;
        }
        return new Reservation(this, flight);
    }

    // Diagram method: annulerReservation()
    public void cancelReservation(Reservation reservation) {
        if (reservations.contains(reservation)) {
            reservation.cancelReservation();
        }
    }

    // Diagram method: obtenirReservations()
    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " | Passport: " + passport;
    }
}
