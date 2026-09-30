package com.mycompany.airgateschedulingsystem;

/**
 *
 * @author hopem
 */
public class GateSchedule {

    //The airport has 5 gates. 
    private static final int numGate = 5;

    //The airport has 8 departure time slots.
    private static final int numSlots = 8;

    //A 2D array is used to store the gate schedule. 
    //Rows represents gates and colums represents time slots.
    //A null value means that the gate and time slots are avaliable.
    private Flight[][] schedule;

//Constructors
    //Creates the 5 x 8 gate schedule
    //At the beginning , all positions in the array are empty
    public GateSchedule() {
        schedule = new Flight[numGate][numSlots];
    }
//This method allocates a flight to a specific gate and time slot.
    //It returns true if the flight was successfully allocted.
    //It returns false if the allocation could not be made.

    public boolean allocateFlight(Flight flight, int gate, int timeSlot) {
        //Check that the gate number is between 1 or 5.
        if (gate < 1 || gate > numGate) {
            System.out.println("Invalid gate number has been entered!!");
            return false;

        }
        //check the time slot is between 1 and 8.
        if (timeSlot < 1 || timeSlot > numSlots) {
            System.out.println("Invalid time slot!!");
            return false;

        }
        //Check if the gate and time slots are occupied.
        if (schedule[gate - 1][timeSlot - 1] != null) {
            System.out.println("The gate and time slot you have select are occupied.");
            return false;

        }
        //Check if the fligt has been scheduled somewhere else.
        if (isFlightScheduled(flight)) {
            System.out.println("The following flight has already been scheduled.");
        }
        //Method to store the flight the selected position of a 2D array 
        schedule [gate - 1][timeSlot - 1] = flight;
        System.out.println("Flight has been allocated successfully.");
        return true;
    }

    private boolean isFlightScheduled(Flight flight) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
