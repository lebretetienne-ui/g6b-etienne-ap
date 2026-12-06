
package org.example;

import java.time.LocalDate;

public class CabinCrew extends Employee {

    private String qualification;
    private Flight assignedFlight;   // null until a flight is assigned

    public CabinCrew(String id, String name, String address, String contact,
                     String emplNo, LocalDate hiringDate, String qualification) {
        super(id, name, address, contact, emplNo, hiringDate);
        this.qualification = qualification;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    // Diagram method: affecterVol()
    public void assignFlight(Flight flight) {
        this.assignedFlight = flight;
    }

    // Diagram method: obtenirVol()
    public Flight getFlight() {
        return assignedFlight;
    }

    @Override
    public String getRole() {
        return "Cabin crew";
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " | Qualification: " + qualification;
    }
}
