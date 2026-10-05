package com.mycompany.airgateschedulingsystem;

/**
 *
 * @author hopem
 */
public class InternationalFlight extends Flight {
    //There are additional attributes that are only needed for international flights

    private String departTerm;
    private String boardGate;
    private boolean customsClearReq;

    //Constructor
    //This construtor creates an InternationalFlight object.
    //as well as the addituonal international flight information.
    public InternationalFlight(String flightId, String airlineName, String destination,String dTime, int passengerCapacity, int bookedPassangers,
            FlightCategory flightCat, FlightStatus flightStat, String departTerm, String boardGate, boolean customsClearReq) {

//super() calls the constructor of the parent class Flight class.
        //It sends the common flight information to flight.
        super(flightId, airlineName, destination,dTime, passengerCapacity, bookedPassangers, flightCat, flightStat);

        //These valies are specific to the InternationalFlight class.
        this.departTerm = departTerm;
        this.boardGate = boardGate;
        this.customsClearReq = customsClearReq;

    }

    public String getDepartTerm() {
        return departTerm;
    }

    public void setDepartTerm(String departTerm) {
        this.departTerm = departTerm;
    }

    public String getBoardGate() {
        return boardGate;
    }

    public void setBoardGate(String boardGate) {
        this.boardGate = boardGate;
    }
//It returns true if custom clearance is required and false if it is not required.

    public boolean isCustomsClearReq() {
        return customsClearReq;
    }
//It allow the custom clearance requirment to be changed.

    public void setCustomsClearReq(boolean customsClearReq) {
        this.customsClearReq = customsClearReq;
    }

    public void displayDitails() {
        //Calls displayDetails from the Fligt class
        super.displayDetails();
    }

}
