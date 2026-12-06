package org.example;

import java.time.LocalDate;

public abstract class Employee extends Person {

    private String emplNo;
    private LocalDate hiringDate;

    public Employee(String id, String name, String address, String contact,
                    String emplNo, LocalDate hiringDate) {
        super(id, name, address, contact);
        this.emplNo = emplNo;
        this.hiringDate = hiringDate;
    }

    public String getEmplNo() {
        return emplNo;
    }

    public LocalDate getHiringDate() {
        return hiringDate;
    }

    // Diagram method: ObtenirRole()
    // Abstract: Pilot and CabinCrew each return their own role.
    public abstract String getRole();

    @Override
    public String getInfo() {
        return super.getInfo()
                + " | Employee no.: " + emplNo
                + " | Hired on: " + hiringDate
                + " | Role: " + getRole();
    }
}
