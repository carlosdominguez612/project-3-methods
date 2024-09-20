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

        // TODO call your new doesArrayContainString with these example arrays and print the modified array to check it works.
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

        // TODO create another example array with some example strings
        // TODO call your new method with a String that is in your example array and print the result
        // TODO call your new method with a String that is not in your example array and print the result

        String[] cars = {"Ferrari", "BMW", "Audi", "Volkswagen", "Honda"};

        boolean containsCar = doesArrayContainString(cars, "audi");
        System.out.println(containsCar); // expect this to be false, because case-sensitive. Lowercase 'a'

        boolean containsCar2 = doesArrayContainString(cars, "Audi");
        System.out.println(containsCar2); // expect this to be true, because it is exact match. Uppercase 'A'

        String[] tools = {"hammer", "", "nails"};
        boolean containsTool = doesArrayContainString(tools, " "); //expect true?
        System.out.println(containsTool);



        // You don't need any user input in this program.

    }




//    TODO write a public static method called doesArrayContainString that takes two parameters,
//     a String[] array and a String to search for.
//
//     Your method should return a boolean value (not a Boolean).
//
//     If the String array is null or empty, return false.
//     If the String[] array contains the exact search String, return true.
//     If the String[] array does not contain the exact search String, return false.

public static boolean doesArrayContainString(String[] array, String element) {

    //System.out.println(Arrays.toString(array));   // used to check array is being constructed as String.

    if (array == null || array.length == 0) {
        return false;
    }

    if (Arrays.toString(array).contains(element)) {
        return true;
    } else {
        return false;
    }






//    } else if (Arrays.toString(array).isEmpty() || Arrays.toString(array).isBlank()) {
//        return false;
//    } else {
//        return false;
//    }

}

}
