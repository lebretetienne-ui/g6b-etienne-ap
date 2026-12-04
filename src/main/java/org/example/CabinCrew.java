package org.example;

import java.time.LocalDate;

public class CabinCrew extends Employee{

    public CabinCrew(String id, String name, String address, String contact, String emplNo, LocalDate hiringDate) {
        super(id, name, address, contact, emplNo, hiringDate);
    }

    @Override
    public String getRole() {
        return "";
    }
}
