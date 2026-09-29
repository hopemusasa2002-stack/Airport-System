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
}
