package com.mycompany.airgateschedulingsystem;

import java.util.*;

/**
 *
 * @author hopem
 */
public class AirGateSchedulingSystem {

    public static void main(String[] args) {
        //This method will create objects needed by the system.
        Scanner input = new Scanner(System.in);
        FlightManger flightManger = new FlightManger();
        GateSchedule gateSchedule = new GateSchedule();
        AirportReports reports = new AirportReports(flightManger, gateSchedule);
        int choice;
        //This method will keep displaying the menu until the user exits.
        do {
            System.out.println("\n============= USA-AERO AIRPORT SYSTEM =============\n");
            System.out.println("1. Register Flight");
            System.out.println("2. Search Flight");
            System.out.println("3. Update Flight");
            System.out.println("4. Delete Flight");
            System.out.println("5. Display All Flights");
            System.out.println("6. Allocate Gate");
            System.out.println("7. Release Gate");
            System.out.println("8. Reschedule Flight");
            System.out.println("9. Display Gate Schedule");
            System.out.println("10. Display Available Slots");
            System.out.println("11. Display Occupied Slots");
            System.out.println("12. Display Reports");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                // This is for (REGISTER FLIGHT)
                case 1:
                    System.out.println("\n**************** REGISTER FLIGHT ****************\n");
                    System.out.print("Enter Flight ID: ");
                    String flightId = input.nextLine();
                    System.out.print("Enter Airline Name: ");
                    String airlineName = input.nextLine();
                    System.out.print("Enter Destination: ");
                    String destination = input.nextLine();
                    System.out.print("Enter Departure Time: ");
                    String dTime = input.nextLine();
                    System.out.print("Enter Passenger Capacity: ");
                    int passengerCapacity = input.nextInt();
                    System.out.print("Enter Booked Passengers: ");
                    int bookedPassengers = input.nextInt();
                    input.nextLine();
                    System.out.println("\nSelect Flight Category:");
                    System.out.println("1. Domestic");
                    System.out.println("2. International");
                    System.out.println("3. Cargo");
                    System.out.print("Enter choice: ");
                    int categoryChoice = input.nextInt();
                    input.nextLine();
                    FlightCategory flightCategory;
                    if (categoryChoice == 1) {
                        flightCategory = FlightCategory.DOMESTIC;
                    } else if (categoryChoice == 2) {
                        flightCategory = FlightCategory.INTERNATIONAL;
                    } else {
                        flightCategory = FlightCategory.CARGO;
                    }
                    System.out.println("\nSelect Flight Status:");
                    System.out.println("1. Scheduled");
                    System.out.println("2. Boarding");
                    System.out.println("3. Delayed");
                    System.out.println("4. Departed");
                    System.out.println("5. Cancelled");
                    System.out.print("Enter choice: ");
                    int statusChoice = input.nextInt();
                    input.nextLine();
                    FlightStatus flightStatus;
                    if (statusChoice == 1) {
                        flightStatus = FlightStatus.SCHEDULED;
                    } else if (statusChoice == 2) {
                        flightStatus = FlightStatus.BOARDING;
                    } else if (statusChoice == 3) {
                        flightStatus = FlightStatus.DELAYED;
                    } else if (statusChoice == 4) {
                        flightStatus = FlightStatus.DEPARTED;
                    } else {
                        flightStatus = FlightStatus.CANCELLED;
                    }
                    Flight newFlight;
                    if (flightCategory == FlightCategory.INTERNATIONAL) {
                        System.out.print("Enter Departure Terminal: ");
                        String departTerm = input.nextLine();
                        System.out.print("Enter Boarding Gate: ");
                        String boardGate = input.nextLine();
                        System.out.print("Is Customs Clearance Required?\n(Yes/No): ");
                        String customsAnswer = input.nextLine();
                        boolean customsClearReq = customsAnswer.equalsIgnoreCase("Yes");
                        newFlight = new InternationalFlight(flightId, airlineName, destination ,dTime, passengerCapacity, bookedPassengers, flightCategory, flightStatus, departTerm, boardGate, customsClearReq);
                    } else {
                        newFlight = new Flight(flightId, airlineName, destination, dTime, passengerCapacity, bookedPassengers, flightCategory, flightStatus);
                    }
                    flightManger.registerFlight(newFlight);
                    break;
                // This is for (SEARCH FLIGHT)
                case 2:
                    System.out.println("\n-------------- SEARCH FLIGHT --------------");
                    System.out.print("Enter Flight ID: ");
                    String searchId = input.nextLine();
                    Flight searchedFlight = flightManger.searchFlight(searchId);
                    if (searchedFlight != null) {
                        System.out.println("\nFlight found:");
                        searchedFlight.displayDetails();
                    } else {
                        System.out.println("Flight not found.");
                    }
                    break;
                // This is for (UPDATE FLIGHT)
                case 3:
                    System.out.println("\n-------------- UPDATE FLIGHT --------------");
                    System.out.print("Enter Flight ID to update: ");
                    String updateId = input.nextLine();
                    Flight existingFlight = flightManger.searchFlight(updateId);
                    if (existingFlight == null) {
                        System.out.println("Flight not found.");
                    } else {
                        System.out.print("Enter Airline Name: ");
                        String updatedAirline = input.nextLine();
                        System.out.print("Enter Destination: ");
                        String updatedDestination = input.nextLine();
                        System.out.print("Enter Departure Time: ");
                        String updatedTime = input.nextLine();
                        System.out.print("Enter Passenger Capacity: ");
                        int updatedCapacity = input.nextInt();
                        System.out.print("Enter Booked Passengers: ");
                        int updatedBooked = input.nextInt();
                        input.nextLine();
                        // Keep the existing category and status.
                        Flight updatedFlight = new Flight(updateId, updatedAirline,updatedDestination, updatedTime, updatedCapacity,
                                updatedBooked, existingFlight.getFlightCat(), existingFlight.getFlightStat());
                        flightManger.updateFlightschedule(updateId, updatedFlight);
                    }
                    break;
                // This will (DELETE FLIGHT)
                case 4:
                    System.out.println("\n-------------- DELETE FLIGHT --------------");
                    System.out.print("Enter Flight ID to delete: ");
                    String deleteId = input.nextLine();
                    flightManger.deleteFlight(deleteId);
                    break;
                // This will (DISPLAY ALL FLIGHTS)
                case 5:
                    System.out.println("\n-------------- ALL FLIGHTS --------------");
                    flightManger.displayAllFlights();
                    break;
                // This will (ALLOCATE GATE)
                case 6:
                    System.out.println("\n-------------- ALLOCATE GATE --------------");
                    System.out.print("Enter Flight ID: ");
                    String allocateId = input.nextLine();
                    Flight flightToAllocate
                            = flightManger.searchFlight(allocateId);
                    if (flightToAllocate == null) {
                        System.out.println("Flight not found.");
                    } else {
                        System.out.print("Enter Gate Number (1-5): ");
                        int gate = input.nextInt();
                        System.out.print("Enter Time Slot (1-8): ");
                        int timeSlot = input.nextInt();
                        input.nextLine();
                        gateSchedule.allocateFlight(
                                flightToAllocate,
                                gate,
                                timeSlot
                        );
                    }
                    break;
                // This is for the (RELEASE GATE)
                case 7:
                    System.out.println("\n-------------- RELEASE GATE --------------");
                    System.out.println(
                            "The release operation is currently handled "
                            + "inside the GateSchedule class."
                    );
                    break;
                // This is for the (RESCHEDULE FLIGHT)
                case 8:
                    System.out.println("\n-------------- RESCHEDULE FLIGHT --------------");
                    System.out.print("Enter Flight ID: ");
                    String rescheduleId = input.nextLine();
                    Flight flightToReschedule
                            = flightManger.searchFlight(rescheduleId);
                    if (flightToReschedule == null) {
                        System.out.println("Flight not found.");
                    } else {
                        System.out.print("Enter New Gate Number (1-5): ");
                        int newGate = input.nextInt();
                        System.out.print("Enter New Time Slot (1-8): ");
                        int newSlot = input.nextInt();
                        input.nextLine();
                        gateSchedule.reskedFlight(
                                flightToReschedule,
                                newGate,
                                newSlot
                        );
                    }
                    break;
                // This will (DISPLAY GATE SCHEDULE)
                case 9:
                    gateSchedule.displaySked();
                    break;
                // This will (DISPLAY AVAILABLE SLOTS)
                case 10:
                    gateSchedule.displayAvaiableSlot();
                    break;
                // This will (DISPLAY OCCUPIED SLOTS)
                case 11:
                    gateSchedule.displayOccupiedSlots();
                    break;
                // This will (DISPLAY REPORTS)
                case 12:
                    int reportChoice;
                    do {
                        System.out.println(
                                "\n-------------- AIRPORT REPORTS --------------"
                        );
                        System.out.println("1. Display Scheduled Flights");
                        System.out.println("2. Display Delayed Flights");
                        System.out.println("3. Display Highest Passenger Load");
                        System.out.println("4. Calculate Average Passenger Load");
                        System.out.println("5. Display Busiest Gate");
                        System.out.println("6. Display Busiest Time Slot");
                        System.out.println("7. Sort Flights by Flight ID");
                        System.out.println("8. Sort Flights by Departure Time");
                        System.out.println("0. Return to Main Menu");
                        System.out.print("Enter your choice: ");
                        reportChoice = input.nextInt();
                        input.nextLine();
                        switch (reportChoice) {
                            case 1:
                                reports.displayScheduledFlights();
                                break;
                            case 2:
                                reports.displayDelayedFlights();
                                break;
                            case 3:
                                reports.displayHighestPassengerLoad();
                                break;
                            case 4:
                                double averageLoad
                                        = reports.calculateAveragePassengerLoad();
                                System.out.printf(
                                        "Average Passenger Load: %.2f%%%n",
                                        averageLoad
                                );
                                break;
                            case 5:
                                reports.displayBusiestGate();
                                break;
                            case 6:
                                reports.displayBusiestTimeSlot();
                                break;
                            case 7:
                                reports.sortFlightsById();
                                break;
                            case 8:
                                reports.sortFlightsByDepartureTime();
                                break;
                            case 0:
                                System.out.println(
                                        "Returning to main menu..."
                                );
                                break;
                            default:
                                System.out.println(
                                        "Invalid report choice."
                                );
                        }
                    } while (reportChoice != 0);
                    break;
                // The method to (EXIT) the application.
                case 0:
                    System.out.println(
                            "Exiting the system. \nGoodbye!"
                    );
                    break;
                default:
                    System.out.println(
                            "Invalid choice. Please try again."
                    );
            }
        } while (choice != 0);
    }
}
