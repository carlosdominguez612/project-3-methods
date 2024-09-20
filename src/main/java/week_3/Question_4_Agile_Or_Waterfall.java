package week_3;

import static input.InputUtils.positiveIntInput;
import static input.InputUtils.yesNoInput;

/**

 Write a program that can help decide if a particular programming project
 is best solved using a Waterfall or Agile methodology.

 Your program should ask the user:

 •	How many programmers will be on the team   [ More than 30 programmers -> Waterfall ]
 •	If there needs to be firm deadlines and a fixed schedule  [ Yes - > Waterfall ]
 •	If the programmers have experience in requirements, analysis and testing as well as coding [ Yes - > Agile ]
 •	If there are stringent quality control requirements   [ Yes -> Waterfall ]
 •	If early integration is desirable   [ Yes -> Agile ]
 •	If the customer will be requiring working models early in the process  [ Yes -> Agile ]
 
 There's a `yesNoInput` method in the InputUtils library that returns boolean values from yes/no user input.
 (If the user types 'n' or 'no', the method returns false. If the user types 'y' or 'yes' the method returns true.)
 
 Write a method called agileOrWaterfall,
 which takes this data as integer and boolean parameters.
 **The parameters should be provided in the order given above**.
 `agileOrWaterfall` will return a String, a suggestion on whether Agile, or Waterfall, or either, may be is best.
 
 To decide, check how many factors are in favor of Agile. If there are 4 or more factors in favor of Agile, then return `AGILE`.
 If there are 4 or more factors in favor of Waterfall, return `WATERFALL`.
 If there are an equal number of factors in favor of Agile and Waterfall, returns `EITHER`.
 
 Notice that there are three global constants AGILE, WATERFALL and EITHER.
 Your agileOrWaterfall method should return one of these Strings.
 
 Use your agileOrWaterfall method in your program to suggest which methodology to use.

 Your main method should do the task of asking questions and printing the result.
 Your agileOrWaterfall method should be given the relevant data, and do the processing,
 deciding, and returning the result.

 */
public class Question_4_Agile_Or_Waterfall {

    // You will use these constants in your program to represent the decision on methodology
    public static final String AGILE = "Agile";
    public static final String WATERFALL = "Waterfall";
    public static final String EITHER = "Either";

    public static void main(String[] args) {
        
        // Ask user the 6 questions
        // 1 int 4 boolean
        int numberOfProgrammers = positiveIntInput("How many programmers will be on the team?");
        boolean deadlinesSchedule = yesNoInput("Are there firm deadlines and a fixed schedule?");
        boolean experience = yesNoInput("Are programmers experienced in requirements, analysis and testing, " +
                " and coding?");
        boolean qualityControl = yesNoInput("Are there stringent quality control requirements?");
        boolean earlyIntegration = yesNoInput("Is early integration desirable?");
        boolean earlyModels = yesNoInput("Will customer require early working models in the process?");

        // Call agileOrWaterfall method, passing data obtained from the user as arguments
        // Storing return String value in String methodology variable
        String methodology = agileOrWaterfall(numberOfProgrammers, deadlinesSchedule,
                experience, qualityControl, earlyIntegration, earlyModels);
        // Use variable that stored method String return.
        System.out.println(methodology + " methodology is suggested.");

    }




    // public static agileOrWaterfall method.
    // the 6 parameters in the same order given as the calling method.
    // method returns a String - one of the three Strings AGILE, WATERFALL or EITHER.
    // For example, if your method determines that Agile is best, write a statement like
    //      return AGILE;  // return the value in the AGILE constant
    public static String agileOrWaterfall(int numberOfProgrammers, boolean deadlinesSchedule, boolean experience,
                                           boolean qualityControl, boolean earlyIntegration, boolean earlyModels) {
        // initializing local variables
        int agileMethodology = 0;
        int waterfallMethodology = 0;

        // 1-point to waterfall if more than 30
        if (numberOfProgrammers > 30) {
            waterfallMethodology++;
        } else { //else point goes to agile
            agileMethodology++;
        }

        // 1-point to waterfall if true
        if (deadlinesSchedule) {
            waterfallMethodology++;
        } else { //else point goes to agile
            agileMethodology++;
        }

        //1-point to agile if true
        if (experience) {
            agileMethodology++;
        } else {//else point goes to agile
            waterfallMethodology++;
        }

        //1-point to waterfall if true
        if (qualityControl) {
            waterfallMethodology++;
        } else { //else point goes to agile
            agileMethodology++;
        }

        //1-point to agile if true
        if (earlyIntegration) {
            agileMethodology++;
        } else {//else point goes to agile
            waterfallMethodology++;
        }

        //1-point to agile if true
        if (earlyModels) {
            agileMethodology++;
        } else { // else point goes to waterfall
            waterfallMethodology++;
        }


        //System.out.println(waterfallMethodology); //used to print number of points
        //System.out.println(agileMethodology); //used to print number of points

        // return statements
        if (agileMethodology < waterfallMethodology) {
            return WATERFALL;
        } else if (agileMethodology > waterfallMethodology) {
            return AGILE;
        } else {
            return EITHER;
        }
    }
    


}
