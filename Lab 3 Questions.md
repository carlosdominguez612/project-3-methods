# Lab 3

**For every question: write comments in your code! Lab work with missing or inadequate comments will have points deducted.**


### Question 1 MPG

 Write a program to calculate the MPG for a car journey.
 (MPG = Miles per gallon, calculate by dividing number of miles, by number of gallons of gas used).

 Write a method called mpg that has two parameters, in the following order:
 - a double to represent the number of miles driven, and
 - a double to represent the number of gallons of gas used on a car journey
 And returns a double value, representing the MPG for the journey.

 Your method should calculate and return the MPG for the car journey.  Your main method should
 -	Ask the user for the miles and gas used
 -	Call your method
 -	Use the returned value to display the MPG
 
 
Make sure you use the name `mpg` for your method, since the test expects to find a method with that name.
The method takes two parameters, miles driven and gas used, in that order.


### Question 2 Do You Need A Hat?

You have a client who likes to wear a hat when the temperature is at or below 40F.
Write a method called doYouNeedAHat which takes one parameter, the current temperature in Fahrenheit, as a double.

This method will return true if the temperature is at or below 40F.
This method will return false if the temperature is above 40F.

As before, make sure you use the name `doYouNeedAHat` for your method, and make sure you use the correct parameter, and return type.


### Question 3 Bus Fares 

Write a program that calculates the total amount spent on bus fares.

Create a new public static method called `fareTotal`
The fareTotal method takes two parameters in this order:
 - regularRides, an int, for the number of regular bus rides the user made
 - rushRides, an int, for the number of rush hour bus rides the user made
    
 The `fareTotal` method should calculate the total amount spent of bus rides.
 - A regular bus fare is $2
 - A rush hour bus fare is $2.50.
 
The `fareTotal` method will return the total amount spent on bus rides
The return value from the `fareTotal` method will be a double.
    
Call the `fareTotal` method from main, and print out the total amount spent on bus fares.


### Question 4 Agile or Waterfall?

Write a program that can help decide if a particular programming project
is best solved using a Waterfall or Agile methodology.

Your program should ask the user:

*	How many programmers will be on the team.  More than 30 programmers -> Waterfall
*	If there needs to be firm deadlines and a fixed schedule. Yes - > Waterfall
*	If the programmers have experience in requirements, analysis and testing as well as coding. Yes - > Agile
*	If there are stringent quality control requirements. Yes -> Waterfall 
*	If early integration is desirable.    Yes -> Agile
*	If the customer will be requiring working models early in the process. Yes -> Agile 

There's a `yesNoInput` method in the InputUtils library that returns boolean values from yes/no user input.
(If the user types 'n' or 'no', the method returns false. If the user types 'y' or 'yes' the method returns true.)

Write a method called agileOrWaterfall, which takes this data as integer and boolean parameters.
**The parameters should be provided in the order given above**.
`agileOrWaterfall` will return a String, a suggestion on whether Agile, or Waterfall, or either, may be best.

To decide, check how many factors are in favor of Agile. If there are 4 or more factors in favor of Agile, then return `AGILE`.
If there are 4 or more factors in favor of Waterfall, return `WATERFALL`.
If there are an equal number of factors in favor of Agile and Waterfall, returns `EITHER`.

Notice that there are three global constants `AGILE`, `WATERFALL` and `EITHER`. Your `agileOrWaterfall` method should return one of these Strings. 

Use your `agileOrWaterfall` method in your program to suggest which methodology to use.

Your main method should do all the asking questions and printing the result.
Your agileOrWaterfall method should be given the relevant data, and do the processing,
deciding, and returning the result.

 
### Question 5 Does Array Contain a String? 

Write a method that can decide if a String array contains a String literal.

For example, given this array,

`String[] animals = { "cat", "bird", "fish" };`

Your program should be able to tell that this array contains "cat" and that it does not contain "zebra".
This array also does not contain "CAT" or "cAt" since these are different Strings to "cat"

Write a public static method called `doesArrayContainString` that takes two parameters,
a String[] array and a String to search for.

Your method should return a boolean value (not a Boolean).

If the String array is null or empty, return false.
If the String[] array contains the exact search String, return true.
If the String[] array does not contain the exact search String, return false.
