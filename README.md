# Airline Management Application

A Java console application for managing an airline: customers, crew, flights, and flight bookings and cancellations. It is built with object-oriented programming (inheritance, encapsulation, association and composition) and follows the UML class diagram provided with the assignment.

## Features

### Implemented
- **People hierarchy**
    - `Person` (base class), with `Passenger` and `Employee` as subclasses.
    - `Employee` is abstract, with `Pilot` and `CabinCrew` as concrete subclasses. Each one defines its own `getRole()`.
- **Flights**
    - Create a flight with a flight number, plane, origin and destination airports, and departure and arrival times.
    - `planFlight()` reserves the plane and registers the flight at both airports.
    - `modifyFlight()` changes the schedule and keeps the old one if the plane is not available.
    - `cancelFlight()` frees the plane and cancels all of its reservations.
    - `listPassengers()` returns the passengers with active (not cancelled) reservations.
- **Plane availability**
    - `Airplane.checkAvailability()` rejects a flight that overlaps in time with another flight of the same plane.
- **Reservations**
    - A passenger can book a flight with `bookFlight()`. Booking is refused if the flight is not planned or the plane is full.
    - A reservation can be confirmed, cancelled, or moved to another flight.
    - A passenger can list all their reservations.
- **Crew assignment**
    - Pilots and cabin crew can be assigned to a flight with `assignFlight()` and queried with `getFlight()`.
- **Status enums**
    - `FlightStatus` (NOT_PLANNED, PLANNED, CANCELLED) and `ReservationStatus` (PENDING, CONFIRMED, CANCELLED).
- **Demo**
    - `Main` runs a scenario that exercises the features above.

## Project structure

All classes are in the package `org.example`.

| File | Role |
|---|---|
| `Person`, `Passenger`, `Employee`, `Pilot`, `CabinCrew` | People hierarchy |
| `Airplane`, `Airport` | Aircraft and airports |
| `Flight`, `FlightStatus` | Flights and their status |
| `Reservation`, `ReservationStatus` | Bookings and their status |
| `Main` | Demo scenario |

## Requirements

- Java JDK 17 or later (the code uses `java.time`, so Java 8 or later is the minimum)

## Compile and run

### From the command line

From the root of the repository, with the sources in `src/main/java/org/example/`:

```bash
# Compile
javac -d out src/main/java/org/example/*.java

# Run
java -cp out org.example.Main
```

If your sources are in a different folder, change the path in the `javac` command.

### With an IDE (IntelliJ IDEA)

1. Open the project folder.
2. Open `Main.java`.
3. Click the green arrow next to `main` and choose **Run 'Main.main()'**.

## Group members

- _Name 1_ (student number)
- _Name 2_ (student number)
- _Name 3_ (student number)

## Known limitations and unfinished features

- **No persistence.** All data lives in memory and is lost when the program ends. There is no file or database storage.
- **No user interface.** The program only runs the scripted scenario in `Main`. There are no menus or user input.
- **One flight per crew member.** A pilot or cabin crew member holds a single assigned flight. There is no check for overlapping flights or rest time.
- **No crew requirements.** A flight can be planned without any pilot or cabin crew assigned.
- **No seat numbers.** Capacity is a simple count, so seats are not individually assigned.
- **Simple validation.** Inputs such as passport numbers, contact details and dates are not validated, and `null` arguments are not handled everywhere.
- **Reservation numbers are not persistent.** They are generated from a counter that restarts at each run.
- **No automated tests.** Behaviour is only checked by the scenario in `Main`.

_Update this section with anything that is still unfinished before you submit._