package org.example;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        // --- Airports and plane (capacity 2 so we can test a full flight) ---
        Airport cdg = new Airport("Charles de Gaulle", "Paris", "Main hub");
        Airport lhr = new Airport("Heathrow", "London", "Main London airport");
        Airplane plane = new Airplane("F-ABCD", "Airbus A320", 2);

        // --- Two flights that overlap in time, using the same plane ---
        Flight f1 = new Flight("AF100", plane, cdg, lhr,
                LocalDateTime.of(2026, 12, 20, 8, 0),
                LocalDateTime.of(2026, 12, 20, 9, 30));
        Flight f2 = new Flight("AF200", plane, cdg, lhr,
                LocalDateTime.of(2026, 12, 20, 9, 0),
                LocalDateTime.of(2026, 12, 20, 10, 30));

        System.out.println("=== Planning ===");
        System.out.println("Plan AF100: " + f1.planFlight());   // true
        System.out.println("Plan AF200: " + f2.planFlight());   // false: plane busy

        // --- Crew ---
        Pilot pilot = new Pilot("E1", "Martin", "Lyon", "martin@air.fr",
                "EMP001", LocalDate.of(2018, 5, 10), "ATPL-123", 4500);
        CabinCrew steward = new CabinCrew("E2", "Durand", "Nice", "durand@air.fr",
                "EMP002", LocalDate.of(2021, 3, 1), "First aid");
        pilot.assignFlight(f1);
        steward.assignFlight(f1);

        System.out.println("\n=== Crew ===");
        System.out.println(pilot.getInfo());
        System.out.println(steward.getInfo());
        System.out.println("Pilot's flight: " + pilot.getFlight());

        // --- Passengers and bookings ---
        Passenger alice = new Passenger("P1", "Alice", "Paris", "alice@mail.fr", "PA111");
        Passenger bob = new Passenger("P2", "Bob", "Lille", "bob@mail.fr", "PB222");
        Passenger carol = new Passenger("P3", "Carol", "Nantes", "carol@mail.fr", "PC333");

        System.out.println("\n=== Booking ===");
        Reservation r1 = alice.bookFlight(f1);
        Reservation r2 = bob.bookFlight(f1);
        Reservation r3 = carol.bookFlight(f1);   // null: plane is full (capacity 2)
        System.out.println(r1);
        System.out.println(r2);
        System.out.println("Carol's booking: " + r3);

        r1.confirmReservation();
        System.out.println("After confirm: " + r1);

        System.out.println("\nPassengers on AF100:");
        for (Passenger p : f1.listPassengers()) {
            System.out.println(" - " + p.getInfo());
        }

        // --- Cancel one reservation: a seat frees up ---
        System.out.println("\n=== Cancel a reservation ===");
        bob.cancelReservation(r2);
        System.out.println(r2);
        System.out.println("Passengers now: " + f1.listPassengers().size());   // 1
        Reservation r4 = carol.bookFlight(f1);
        System.out.println("Carol retries: " + r4);

        // --- Modify the flight schedule ---
        System.out.println("\n=== Modify flight ===");
        boolean moved = f1.modifyFlight(
                LocalDateTime.of(2026, 12, 20, 12, 0),
                LocalDateTime.of(2026, 12, 20, 13, 30));
        System.out.println("AF100 rescheduled: " + moved);
        System.out.println(f1);
        System.out.println("Plan AF200 now: " + f2.planFlight());   // true: plane is free at 9:00

        // --- Cancel a whole flight ---
        System.out.println("\n=== Cancel flight ===");
        f1.cancelFlight();
        System.out.println(f1);
        for (Reservation r : f1.getReservations()) {
            System.out.println(" " + r);   // all CANCELLED
        }

        // --- Reservation history for a passenger ---
        System.out.println("\n=== Alice's reservations ===");
        for (Reservation r : alice.getReservations()) {
            System.out.println(r);
        }
    }
}
