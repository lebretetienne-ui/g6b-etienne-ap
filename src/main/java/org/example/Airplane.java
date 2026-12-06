package org.example;

import java.util.ArrayList;
import java.util.List;

public class Airplane {

    private String registration;
    private String model;
    private int capacity;
    private List<Flight> assignedFlights = new ArrayList<>();

    public Airplane(String registration, String model, int capacity) {
        this.registration = registration;
        this.model = model;
        this.capacity = capacity;
    }

    public String getRegistration() { return registration; }
    public String getModel() { return model; }
    public int getCapacity() { return capacity; }

    // Diagram method: verifierDisponibilite()
    // Available if no already-assigned flight overlaps the new flight's time window.
    public boolean checkAvailability(Flight newFlight) {
        for (Flight existing : assignedFlights) {
            boolean overlap =
                    newFlight.getDepartureDateTime().isBefore(existing.getArrivalDateTime())
                            && existing.getDepartureDateTime().isBefore(newFlight.getArrivalDateTime());
            if (overlap) {
                return false;
            }
        }
        return true;
    }

    // Diagram method: affecterVol()
    // Returns true if the assignment succeeded, false if the plane is not available.
    public boolean assignFlight(Flight flight) {
        if (checkAvailability(flight)) {
            assignedFlights.add(flight);
            return true;
        }
        return false;
    }

    // Frees the plane (used when a flight is cancelled or rescheduled)
    void removeFlight(Flight flight) {
        assignedFlights.remove(flight);
    }

    public List<Flight> getAssignedFlights() {
        return new ArrayList<>(assignedFlights);
    }

    @Override
    public String toString() {
        return model + " [" + registration + "], " + capacity + " seats";
    }
}
