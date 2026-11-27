package org.example;
import java.util.ArrayList;
import java.util.List;

public class Passenger extends Person{

    private String passport;
    private List<Reservation> reservations =  new ArrayList<>(); // Association 1-*

    // Constructor
    public Passenger(String id, String name, String address, String contact, String passport) {
        super(id, name, address, contact);
        this.passport = passport;
    }

    public String getPassport() {
        return passport;
    }
    public void setPassport(String passport) {
        this.passport = passport;
    }

    // Called by Reservation constructor
    void addReservation(Reservation reservation){
        reservations.add(reservation);
    }


    public Reservation reserveFlight(Flight flight){
        return new Reservation(this, flight);
    }
    public void cancelReservation(Reservation reservation){
        if (reservations.contains(reservation)){
            reservation.cancelReservation();
        }
    }

    public List<Reservation> getReservations(){
        return new ArrayList<>(reservations); // copy
    }

    @Override
    public String getInfo(){
        return super.getInfo() + " |Passport: " + passport;
    }

}
