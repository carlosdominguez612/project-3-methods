package week_3;

/**

 You have a client who likes to wear a hat when the temperature is at or below 40F.
 Write a method called doYouNeedAHat which takes one parameter, the current temperature in Fahrenheit, as a double.

 This method will return true if the temperature is at or below 40F.
 This method will return false if the temperature is above 40F.

 */

import static input.InputUtils.doubleInput;

public class Question_2_Wear_A_Hat {

    // You don't need to modify this.
    public static void main(String[] args) {
        
        double todayTemperature = doubleInput("Enter today's temperature, in fahrenheit.");

        // Call new doYouNeedAHat method with todayTemperature as the argument.
        boolean needHat = doYouNeedAHat(todayTemperature); // Storing return of method in new needHat variable
        // Use the return value from doYouNeedAHat to print a message to the user, telling them if they need a hat or not.
        if (needHat) { // if true, print this message
            System.out.println("You need a hat!");
        } else { // if false print this message
            System.out.println("No hat needed :(");
        }

    }



    // doYouNeedAHat should have one parameter, a double, representing the temperature.
    // doYouNeedAHat should return a boolean.
    // If the temperature is at or below 40F, return true.
    // If the temperature is above 40F, return false.
    // Don't print anything in your doYouNeedAHat method.

    public static boolean doYouNeedAHat(double todayTemperature) {
        if (todayTemperature <= 40){ // condition: if user input is <= 40, return true
            return true;
        } else { // else return false
        return false;}
    }


}
