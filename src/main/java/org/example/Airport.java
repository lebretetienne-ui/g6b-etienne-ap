package org.example;

import java.util.ArrayList;
import java.util.List;

public class Airport {

    private String name;
    private String city;
    private String description;
    private List<Flight> flights = new ArrayList<>();   // departures and arrivals

    public Airport(String name, String city, String description) {
        this.name = name;
        this.city = city;
        this.description = description;
    }

    public String getName() { return name; }
    public String getCity() { return city; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    // Diagram method: affecterVol()
    public void assignFlight(Flight flight) {
        if (!flights.contains(flight)) {
            flights.add(flight);
        }
    }

    public List<Flight> getFlights() {
        return new ArrayList<>(flights);
    }

    @Override
    public String toString() {
        return name + " (" + city + ")";
    }
}
