package org.example;
import java.time.LocalDate;

public class Pilot extends Employee {

    private String license;
    private int flightHours;

    public Pilot(String id, String name, String address, String contact, String emplNo, LocalDate hiringDate) {
        super(id, name, address, contact, emplNo, hiringDate);
    }

    @Override
    public String getRole() {
        return "";
    }
}
