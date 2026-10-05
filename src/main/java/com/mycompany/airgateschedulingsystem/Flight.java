package com.mycompany.airgateschedulingsystem;

/**
 *
 * @author hopem
 */

//This class will be responsuble for storing the normal flight information
public class Flight {

//These are the private attributes of the Flight class.
//They store the information about each flight.
    private String flightId;
    private String airlineName;
    private String destination;
    private String dTime;
    private int passangerCapacity;
    private int bookedPassangers;
    private FlightCategory flightCat;
    private FlightStatus flightStat;

//Constructor
//Those method is automatically callled when a new Flight object is created.
//It recieves values for all the flight information and stores them in the object attributes.
    
    public Flight(String flightId, String airlineName, String destination,String dTime,int passangerCapacity, int bookedPassangers, FlightCategory flightCat, FlightStatus flightStat) {

        //"this" refers to the current flight object.
        //The value stored in the parameter is stored in the attributes.
        this.flightId = flightId;
        this.airlineName = airlineName;
        this.destination = destination;
        this.dTime = dTime;
        this.passangerCapacity = passangerCapacity;
        this.bookedPassangers = bookedPassangers;
        this.flightCat = flightCat;
        this.flightStat = flightStat;

    }

//The getter will retrive/read the value of a private attribute, whereas the setter changes the value of each private field. 
    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public void setAirlineName(String airlineName) {
        this.airlineName = airlineName;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDTime() {
        return dTime;
    }

    public void setDTime(String dTime) {
        this.dTime = dTime;
    }

    public int getPassangerCapacity() {
        return passangerCapacity;
    }

    public void setPassangerCapacity(int passangerCapacity) {
        this.passangerCapacity = passangerCapacity;
    }

    public int getBookedPassangers() {
        return bookedPassangers;
    }

    public void setBookedPassangers(int bookedPassangers) {
        this.bookedPassangers = bookedPassangers;
    }

    public FlightCategory getFlightCat() {
        return flightCat;
    }

    public void setFlightCat(FlightCategory flightCat) {
        this.flightCat = flightCat;
    }

    public FlightStatus getFlightStat() {
        return flightStat;
    }

    public void setFlightStat(FlightStatus flightStat) {
        this.flightStat = flightStat;
    }

    public double getPassangerLoadPercent() {
        if (passangerCapacity == 0) {
            return 0;
        }
        return ((double) bookedPassangers / passangerCapacity) * 100;
    }

    public void displayDetails() {
        System.out.println("Flight ID: " + flightId);
        System.out.println("Airline: " + airlineName);
        System.out.println("Destination: " + destination);
        System.out.println("Departure Time: " + dTime);
        System.out.println("Passanger Capacity: " + passangerCapacity);
        System.out.println("Booked Passangers: " + bookedPassangers);
        System.out.println("Flight Category: " + flightCat);
        System.out.println("Fligt Status: " + flightStat);

    }
}
