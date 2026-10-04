package com.mycompany.airgateschedulingsystem;

import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author hopem
 */
public class AirportReports {

    // This method stores FlightManager so reports can access registered flights.
    private FlightManger flightManger;

    // This  method stores GateSchedule so reports can inspect gate allocations.
    private GateSchedule gateSchedule;

    // Constructor receives the flight manager and gate schedule.
    public AirportReports(FlightManger flightManager, GateSchedule gateSchedule) {
        this.flightManger = flightManager;
        this.gateSchedule = gateSchedule;
    }

    // Displays all flights with SCHEDULED status.
    public void displayScheduledFlights() {

        Flight[] registeredFlights = flightManger.getAllFlights();
        boolean found = false;

        for (int i = 0; i < registeredFlights.length; i++) {
            if (registeredFlights[i].getFlightStat() == FlightStatus.SCHEDULED) {

                registeredFlights[i].displayDetails();
                System.out.println("-------------------------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No scheduled flights have been found.");
        }
    }

    // Displays all flights with DELAYED status.
    public void displayDelayedFlights() {

        Flight[] registeredFlights = flightManger.getAllFlights();
        boolean found = false;

        for (int i = 0; i < registeredFlights.length; i++) {
            if (registeredFlights[i].getFlightStat() == FlightStatus.DELAYED) {

                registeredFlights[i].displayDetails();
                System.out.println("-------------------------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No delayed flights have been found.");
        }
    }

    // Displays the flight with the highest passenger load percentage.
    public void displayHighestPassengerLoad() {

        Flight[] registeredFlights = flightManger.getAllFlights();

        if (registeredFlights.length == 0) {
            System.out.println("No registered flights have been found.");
            return;
        }

        Flight highestLoadFlight = null;

        for (int i = 0; i < registeredFlights.length; i++) {

            if (registeredFlights[i].getPassangerCapacity() == 0) {
                continue;
            }

            if (highestLoadFlight == null || registeredFlights[i].getPassangerLoadPercent() > highestLoadFlight.getPassangerLoadPercent()) {

                highestLoadFlight = registeredFlights[i];
            }
        }

        if (highestLoadFlight == null) {
            System.out.println("No flights have a positive passenger capacity.");
        } else {
            System.out.println("Flight with the highest passenger load:");
            highestLoadFlight.displayDetails();
            System.out.printf("Passenger Load: %.2f%%%n", highestLoadFlight.getPassangerLoadPercent());
        }
    }

    // Calculates the average passenger load percentage.
    public double calculateAveragePassengerLoad() {

        Flight[] registeredFlights = flightManger.getAllFlights();

        if (registeredFlights.length == 0) {
            return 0;
        }

        double totalLoad = 0;
        int flightsWithCapacity = 0;

        for (int i = 0; i < registeredFlights.length; i++) {

            // Skip flights with zero capacity to avoid invalid calculations.
            if (registeredFlights[i].getPassangerCapacity() > 0) {
                totalLoad += registeredFlights[i].getPassangerLoadPercent();
                flightsWithCapacity++;
            }
        }

        if (flightsWithCapacity == 0) {
            return 0;
        }

        return totalLoad / flightsWithCapacity;
    }

    // Displays the busiest gate based on the number of allocated slots.
    public void displayBusiestGate() {

        Flight[][] schedule = gateSchedule.getSchedule();

        int busiestGate = -1;
        int highestCount = 0;

        for (int i = 0; i < schedule.length; i++) {

            int count = 0;

            for (int j = 0; j < schedule[i].length; j++) {
                if (schedule[i][j] != null) {
                    count++;
                }
            }

            if (count > highestCount) {
                highestCount = count;
                busiestGate = i;
            }
        }

        if (busiestGate == -1) {
            System.out.println("No flights are allocated to any gate.");
        } else {
            System.out.println("Busiest Gate: " + (busiestGate + 1));
            System.out.println("Allocated time slots: " + highestCount);
        }
    }

    // Displays the busiest time slot based on allocated flights.
    public void displayBusiestTimeSlot() {

        Flight[][] schedule = gateSchedule.getSchedule();

        int busiestTimeSlot = -1;
        int highestCount = 0;

        for (int j = 0; j < schedule[0].length; j++) {

            int count = 0;

            for (int i = 0; i < schedule.length; i++) {
                if (schedule[i][j] != null) {
                    count++;
                }
            }

            if (count > highestCount) {
                highestCount = count;
                busiestTimeSlot = j;
            }
        }

        if (busiestTimeSlot == -1) {
            System.out.println("No flights are allocated to any time slot.");
        } else {
            System.out.println("Busiest Time Slot: "
                    + (busiestTimeSlot + 1));
            System.out.println("Allocated gates: " + highestCount);
        }
    }

    // Sorts the registered flights by Flight ID.
    public void sortFlightsById() {

        Flight[] registeredFlights = flightManger.getAllFlights();

        Arrays.sort(registeredFlights, Comparator.comparing(Flight::getFlightId, String.CASE_INSENSITIVE_ORDER));

        System.out.println("Flights sorted by Flight ID:");

        for (int i = 0; i < registeredFlights.length; i++) {
            registeredFlights[i].displayDetails();
            System.out.println("-------------------------------------------");
        }
    }

    // Sorts the registered flights by departure time.
    // This assumes departure times use the same HH:mm format,
    // for example 09:30 and 14:45.
    public void sortFlightsByDepartureTime() {

        Flight[] registeredFlights = flightManger.getAllFlights();

        Arrays.sort(registeredFlights, Comparator.comparing(Flight::getDTime));

        System.out.println("Flights sorted by departure time:");

        for (int i = 0; i < registeredFlights.length; i++) {
            registeredFlights[i].displayDetails();
            System.out.println("-------------------------------------------");
        }
    }
}
