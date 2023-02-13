package week_3;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import static test_utils.MethodUtil.findMethod;

import java.lang.reflect.Method;

public class Question_4_Agile_Or_WaterfallTest {
    
    private Method agileOrWaterfall;
    
    @Before
    public void findAgileOrWaterfallMethod(){
        Class[] params = { int.class, boolean.class, boolean.class, boolean.class, boolean.class, boolean.class } ;
        agileOrWaterfall = findMethod("week_3.Question_4_Agile_Or_Waterfall", "agileOrWaterfall", params);
    }


    @Test(timeout = 3000)
    public void testEveryCombo() {

        // How many programmers will be on the team   [ More than 30 programmers -> Waterfall ]
        // If there needs to be firm deadlines and a fixed schedule  [ Yes - > Waterfall ]
        // If the programmers have experience in requirements, analysis and testing as well as coding [ Yes - > Agile ]
        // If there are stringent quality control requirements   [ Yes -> Waterfall ]
        // If early integration is desirable   [ Yes -> Agile ]
        // If the customer will be requiring working models early in the process  [ Yes -> Agile ]

        // generate every combination
        // every binary number from 0-2^6
        for (int bin = 0b0 ; bin < 0b111111; bin++) {
            String binString = Integer.toBinaryString(bin);
            String binStringLeadingZero = leftPad(binString, "0", 6);
            char[] digits = binStringLeadingZero.toCharArray();

            // expected output Agile/Waterfall/Either

            int agileCount = 0;
            int progOnTeam = digits[0] == '1' ? 31 : 30;   // 30 is agiley, 31 is waterfally
            agileCount += (progOnTeam <= 30) ? 1 : 0;

            boolean deadlines = digits[1] == '1';
            agileCount += (deadlines) ? 0 : 1;

            boolean requirements = digits[2] == '1';
            agileCount += (requirements) ? 1 : 0;

            boolean qualityControl = digits[3] == '1';
            agileCount += (qualityControl) ? 0 : 1;

            boolean earlyIntegration = digits[4] == '1';
            agileCount += (earlyIntegration) ? 1 : 0;

            boolean earlyWorkingModels = digits[5] == '1';
            agileCount += (earlyWorkingModels) ? 1 : 0;

            String actualReturn = null;
            String expectedReturn = Question_4_Agile_Or_Waterfall.AGILE;
            if (agileCount == 3) expectedReturn = Question_4_Agile_Or_Waterfall.EITHER;
            if (agileCount < 3) expectedReturn = Question_4_Agile_Or_Waterfall.WATERFALL;

            try {
                actualReturn = (String) agileOrWaterfall.invoke(null, progOnTeam, deadlines, requirements, qualityControl, earlyIntegration, earlyWorkingModels);
                // The first argument to invoke is the object that the method is called for, but if the method is static then first arg is null.
            } catch (Exception e) {
                System.out.println(e);
                fail("Error calling agileOrWaterfall method and saving the return type. \nEnsure your method returns a String.");
            }

            String message = String.format("When the method is called with \n" +
                    "Number of programmers %d\n" +
                    "Firm deadlines %s\n" +
                    "Programmers have experience in requirements, testing %s\n" +
                    "Quality control %s\n" +
                    "Early integration %s\n" +
                    "Early working models %s\n" +
                    "The method is expected to return %s but it returned %s",

                    progOnTeam, deadlines, requirements, qualityControl, earlyIntegration, earlyWorkingModels,
                    expectedReturn, actualReturn

            );
            assertEquals(message, expectedReturn, actualReturn);
        }
    }

    private static String leftPad(String string, String padChar, int maxLength) {

        StringBuilder builder = new StringBuilder(string);
        while (builder.length() < maxLength) {
            builder.append(padChar);
        }
        return builder.toString();
    }


    @Test(timeout=3000)
    public void testAgileOrWaterfallMethodology_Agile() {
        
        try {
            // Combos that should return Agile
            String decision = (String) agileOrWaterfall.invoke(null, 10, false, true, false, true, true);  // All for agile
            assertEquals("Team of 10, false, true, false, true, true should return Agile (all factors in favor of agile).", Question_4_Agile_Or_Waterfall.AGILE, decision);
            
            decision = (String) agileOrWaterfall.invoke(null, 40, true, true, false, true, true);  // 4 out of 6 for agile
            assertEquals("Team of 40, true, true, false, true, true should return Agile (4 out of 6 factors in favor of agile).", Question_4_Agile_Or_Waterfall.AGILE, decision);
            
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
            fail("Check you have the correct method name, and the method is public and static, and returns the correct type of variable. " +
                    "\nAnd check for errors in your agileOrWaterfall method");
        }
        
        
    }
    
    
    @Test(timeout=3000)
    public void testAgileOrWaterfallMethodology_Waterfall() {
        
        try {
            // Example combos that should return Waterfall
            String decision = (String) agileOrWaterfall.invoke(null, 50, true, false, true, false, false);  // All for waterfall
            assertEquals("Team of 50, true, false, true, false, false should return Waterfall (all factors in favor of waterfall).", Question_4_Agile_Or_Waterfall.WATERFALL, decision);
            
            decision = (String) agileOrWaterfall.invoke(null, 50, true, false, true, true, true);  // 4 out of 6 for waterfall
            assertEquals("Team of 50, true, false, true, true, true should return Waterfall (4 out of 5 factors in favor of waterfall).", Question_4_Agile_Or_Waterfall.WATERFALL, decision);
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
            //Either error in agileOrWaterfall method or wrong parameters or not static
            fail("Check you have the correct method name, and the method is public and static, and returns the correct type of variable. " +
                    "\nAnd check for errors in your agileOrWaterfall method");
        }
    }
    
    
    @Test(timeout=3000)
    public void testAgileOrWaterfallMethodology_Either() {

        try {
            // Combos that should return Either
            String decision = (String) agileOrWaterfall.invoke(null, 10, true, false, true, true, true);   // 3 for each
            assertEquals("Team of 10, true, false, true, true, true should return either (3 factors for waterfall, 3 for agile).", Question_4_Agile_Or_Waterfall.EITHER, decision);
            
            decision = (String) agileOrWaterfall.invoke(null, 50, false, true, true, false, true);  // 3 for each
            assertEquals("Team of 50, false, true, true, false, true should return either (3 factors for waterfall, 3 for agile).", Question_4_Agile_Or_Waterfall.EITHER, decision);
            
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
            fail("Check you have the correct method name, and the method is public and static, and returns the correct type of variable. " +
                    "\nAnd check for errors in your agileOrWaterfall method");
        }
        
        
    }
    
}