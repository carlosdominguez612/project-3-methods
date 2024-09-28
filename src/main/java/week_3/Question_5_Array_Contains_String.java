package week_3;

import java.util.Arrays;

/**

 Write a program that can check if a String array contains a String. So, the program
 will check if one of the elements in the array matches a search String.

 As with all lab questions, you should COMMENT YOUR CODE. As well as the tests, the instructor will also read your comments
 to verify that you understand and can describe the code you've written.
 
 */


public class Question_5_Array_Contains_String {

    public static void main(String[] args) {


//        String[] animals = { "cat", "bird", "fish" };

        // call your new doesArrayContainString with these example arrays and print the modified array to check it works.
        //  For example, you can uncomment these statements,

//        boolean animalsContainsCat = doesArrayContainString(animals, "cat");
//        System.out.println(animalsContainsCat);  // expect this to be true
//        boolean animalsContainsZebra = doesArrayContainString(animals, "zebra");
//        System.out.println(animalsContainsZebra);  // expect this to be false

//        if (animalsContainsCat) {
//            System.out.println("Found in array.");
//        } else {
//            System.out.println("Not found in array.");
//        }



        // Array with some example strings
        String[] cars = {"Ferrari", "BMW", "Audi", "Volkswagen", "Honda"};

        // Calling doesArrayContainString with a String that is not in my example array
        boolean containsCar = doesArrayContainString(cars, "audi");
        System.out.println(containsCar); // expect this to be false, because case-sensitive. Lowercase 'a'

        // Calling doesArrayContainString with a String that is in my example array
        boolean containsCar2 = doesArrayContainString(cars, "Audi");
        System.out.println(containsCar2); // expect this to be true, because it is exact match. Uppercase 'A'

        // Other example array. This time with a "" in the array
        String[] tools = {"hammer", "", "nails"};
        boolean containsTool = doesArrayContainString(tools, "");
        System.out.println(containsTool); //expected true because matches

    }

//     public static method called doesArrayContainString that takes two parameters,
//     a String[] array and a String to search for.
public static boolean doesArrayContainString(String[] array, String searchString) {

//  If the String array is null or empty, return false.
//  Do this before even analyzing array with for loop.
    if (array == null || array.length == 0) {
        return false;
    }

    // Initialize boolean variable
    boolean found = true;


    // loop through each element of array
    // If the String[] array contains the exact search String, return true.
    // If the String[] array does not contain the exact search String, return false.
    for ( int element = 0 ; element < array.length ; element++ ) {
        if (array[element].equals(searchString)) {
            found = true;
            break; // Break as soon as String is found.
                    //Does not continue to look for String, once found.
        } else found = false;

    }

    // Method returns boolean value.
    return found;

}

}
