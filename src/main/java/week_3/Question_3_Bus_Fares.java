package week_3;

import static input.InputUtils.*;

/**
 *
 * The fare to ride the bus during regular (not rush) hours is $2.00.
 * The fare to ride the bus during rush hours is $2.50.
 *
 * Create a program to calculate the total spent on bus rides,
 * from the number of regular and number of rush hour trips taken.
 */


public class Question_3_Bus_Fares {

    public static void main(String[] args) {
    
        int regularFareBusRides = positiveIntInput("How many times did you ride the bus during regular hours?");
        int rushFareBusRides = positiveIntInput("How many times did you ride the bus during rush hours?");
    
        // call new method with the arguments regularFareBusRides and rushFareBusRides
        //  to calculate the total amount spent on bus rides.
        double total = fareTotal(regularFareBusRides,rushFareBusRides); // storing the return of method in total variable
        // print the total amount spent on all bus rides.
        //System.out.println("You spent a total of $" + total + " on all bus fares");
        System.out.printf("You spent a total of $%.2f on all bus fares.", total); // printing with formatting
    }

    //  create a new public static method called fareTotal
    // The fareTotal method will have two parameters in this order:
    //    regularRides, an int, for the number of regular bus rides the user made
    //    rushRides, an int, for the number of rush hour bus rides the user made
    //
    // The fareTotal method should calculate the total amount spent of bus rides.
    // A regular bus fare is $2, a rush hour bus fare is $2.50.
    //
    // The fareTotal method will return the total amount spent on bus rides
    // The return value from the fareTotal method will be a double.

    // The fareTotal method should not print anything.

    // method that returns a double value.
    // gets int arguments from main method.
    public static double fareTotal(int regularRides, int rushRides) {
        //maths that do store regular and rush fare totals in separate variables
        double regularTotal = 2 * regularRides;
        double rushTotal = 2.50 * rushRides;

        // returns both double variables added together
        return regularTotal + rushTotal;
    }

}

