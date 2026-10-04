package com.mycompany.airgateschedulingsystem;

/**
 *
 * @author hopem
 */
public class FlightManger {

    // This stores the registered flights.
    private Flight[] flights;
    //This method keeps track of how many flight have been registered.
    private int numOfFlights;

    //Constuctor
    //This will create an array that is able to store more that 100 Flights.
    public FlightManger() {
        flights = new Flight[100];
        numOfFlights = 0;
    }

    //This method will register a new flight.
    //Checks for duplicate Ids, passanger capacity, and wheter the array has space.
    public boolean registerFlight(Flight flight) {
        if (flights == null) {
            System.out.println("Invalid Flight.");
            return false;
        }
        if (searchFlight(flight.getFlightId()) != null) {
            System.out.println("This flight ID already exits.");
            return false;
        }
        if (flight.getPassangerCapacity() < 0 || flight.getBookedPassangers() < 0 || flight.getBookedPassangers() > flight.getPassangerCapacity()) {
            System.out.println("Invaid passanger number.");
            return false;
        }
        if (numOfFlights >= flights.length) {
            System.out.println("Flight storage is full.");
            return false;
        }
        //Stores the flight in an array
        flights[numOfFlights] = flight;
        //This method will increase the number oif flights registered.
        numOfFlights++;
        System.out.println("Flight register successfully.");
        return true;
    }
    //This method searches for flights using its ID.
    //Return the flight object if found or nullif it is not found

    public Flight searchFlight(String flightId) {
        for (int i = 0; i < numOfFlights; i++) {
            if (flights[i].getFlightId().equalsIgnoreCase(flightId)) {
                return flights[i];
            }

        }
        return null;
    }
//Update an existing flight using its ID.
    //The new flight information replaces the old information.

    public boolean updateFlightschedule(String flightId, Flight updatedFlight) {
        for (int i = 0; i < numOfFlights; i++) {
            if (flights[i].getFlightId().equalsIgnoreCase(flightId)) {
                if (updatedFlight == null) {
                    System.out.println("Invaild flight information.");
                    return false;

                }
                if (!flightId.equalsIgnoreCase(updatedFlight.getFlightId())) {
                    System.out.println("The flight ID cannot be changed.");
                    return false;

                }
                if (updatedFlight.getPassangerCapacity() < 0 || updatedFlight.getBookedPassangers() < 0 || updatedFlight.getBookedPassangers() > updatedFlight.getPassangerCapacity()) {
                    System.out.println("Invaild passanger number.");
                    return false;

                }

                flights[i] = updatedFlight;
                System.out.println("Flight has been updated.");
                return true;
            }
        }
        System.out.println("Flight not found.");
        return false;

    }

    //This method will be used in order to delet a flight using it's ID.
    //Moves the remaing flight foward to fill the empty postion.
    public boolean deleteFlight(String flightId) {
        for (int i = 0; i < numOfFlights; i++) {
            if (flights[i].getFlightId().equalsIgnoreCase(flightId)) {
                for (int j = 0; j < numOfFlights; j++) {
                    flights[j] = flights[j + 1];
                }
                numOfFlights--;
                flights[numOfFlights] = null;
                System.out.println("Flight has been deleted successfully.");
                return true;

            }

        }
        System.out.println("Flight has not been found.");
        return false;
    }
    //This method displays all registered flights. 

    public void displayAllFlights() {
        if (numOfFlights == 0) {
            System.out.println("No flight has been registered.");
            return;

        }
        for (int i = 0; i < numOfFlights; i++) {
            System.out.println("\nFlight " + (i + 1));
            flights[i].displayDetails();
        }
    }

    //This method will return register flights.
    public Flight[] getAllFlights() {
        Flight[] registeredFlights = new Flight[numOfFlights];
        for (int i = 0; i < numOfFlights; i++) {
            registeredFlights[i] = flights[i];

        }
        return registeredFlights;
    }
}
