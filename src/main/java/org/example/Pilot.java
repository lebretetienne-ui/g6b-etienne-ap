package org.example;
import java.time.LocalDate;

public class Pilot extends Employee {

    private String license;
    private int flightHours;
    private Flight flightAssigned;

    public Pilot(String id, String name, String address, String contact, String emplNo, LocalDate hiringDate) {
        super(id, name, address, contact, emplNo, hiringDate);
        this.license = license;
        this.flightHours = flightHours;
    }

    @Override
    public String getRole() {
        return "Pilot";
    }

    public String getLicense() {
        return license;
    }
    public int getFlightHours() {
        return flightHours;
    }

    public void setFlightHours(int flightHours) {
        this.flightHours = flightHours;
    }

    public void assignFlight(Flight flightAssigned) {
        this.flightAssigned = flightAssigned;
    }

    public Flight getFlight(){
        return this.flightAssigned;
    }

    @Override
    public String getInfo(){
        return super.getInfo()
                + " | License: " + license
                + " | Flight: " + flightHours;
    }
}
