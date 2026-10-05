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
        schedule[gate - 1][timeSlot - 1] = flight;
        System.out.println("Flight has been allocated successfully.");
        return true;
    }
//This method checks wether a particular flight is already scheduled in the gate schedule.

    private boolean isFlightScheduled(Flight flight) {
//loop through evry gate
        for (int i = 0; i < numGate; i++) {
            //loops through evry slot
            for (int j = 0; j < numSlots; j++) {
//This method checks if the current postion contains the same flight
                if (schedule[i][j] == flight) {
                    //This method will remove the flight by setting the postion to null.
                    schedule[i][j] = null;
                    System.out.println("Flight resleased successfully.");
                    return true;
                }
            }

        }
        System.out.println("Flight has not been found in the schedule.");
        return true;
    }

    //This method moves a flight from it's current postion to a new gate and time slot.
    public boolean reskedFlight(Flight flight, int newGate, int newSlot) {
        //This method checks if the new time slot is valid.
        if (newSlot < 1 || newSlot > numSlots) {
            System.out.println("The following time Slot is invaild!");
            return false;

        }
        //This method will check if the new gate and time slots are avaliable.
        if (schedule[newGate - 1][newSlot - 1] != null) {
            System.out.println("The new gate and new time slots are currently occupied.");
            return false;

        }
        //This method will check where the flight are currently scheduled.
        for (int i = 0; i < numGate; i++) {
            for (int j = 0; j < numSlots; j++) {
                if (schedule[i][j] == flight) {
                    //This method removes the flight from it current postion.
                    schedule[i][j] = null;
                    //This method places the flight in a new postion.
                    schedule[newGate - 1][newSlot - 1] = flight;
                    System.out.println("Ths flight has been resheduled successfully.");
                    return true;
                }

            }

        }
        //The flight could not be found.
        System.out.println("This flight is not in the system.");
        return false;
    }

    //This method will display the complete 5x8 gate schedule.
    // A nested loop will be used to go through every gate and time slot.
    public void displaySked() {
        System.out.println("\n************* GATE SCHEDULE *************");
        //Loop through each gate.
        for (int i = 0; i < numGate; i++) {
            System.out.println("Gate " + (i + 1) + ":");
            //Loops through each time slotb for the current gate.
            for (int j = 0; j < numSlots; j++) {
                //Checks if current postion is empty.
                if (schedule[i][j] == null) {
                    //If it is empty it show which gate and time slot are avaliable.
                    System.out.println("Time Slot " + (j + 1) + ": Avaiable");
                } else {
                    //This method is for when there is flight stored there, the flightID will be displayed.
                    System.out.println(" Time Slot " + (j + 1) + ":" + schedule[i][j].getFlightId());
                }

            }
        }
    }
//This method will dispaly only the avaliable gate and time sllts in combination.

    public void displayAvaiableSlot() {
        System.out.println("\n************** AVAIABLE GATE AND TIME SLOTS **************");

        //Loops through every gate
        for (int i = 0; i < numGate; i++) {
            //Loops through every time slots
            for (int j = 0; j < numSlots; j++) {
//if the postion is null, that means that it is avaiable.
                if (schedule[i][j] == null) {
                    System.out.println("Gate " + (i + 1) + "- Time Slot " + (j + 1));

                }
            }
        }
    }

    //This method display only the occupied gates and time slots.
    public void displayOccupiedSlots() {
        System.out.println("************** OCCUPIED GATE AND TIME SLOTS **************");
        //Loop through every gate.
        for (int i = 0; i < numGate; i++) {
            //Loops through  every Time slot.
            for (int j = 0; j < numSlots; j++) {
                //if the postion is null that means that it is occupied.
                if (schedule[i][j] != null) {
                    System.out.println("Gate " + (i + 1) + "- Time Slot " + (j + 1) + "- Flight: " + schedule[i][j].getFlightId());

                }

            }

        }
    }

    //This method will be reponsible for returning the schedule for the reports class.
    public Flight[][] getSchedule() {
        return schedule;
    }
}
