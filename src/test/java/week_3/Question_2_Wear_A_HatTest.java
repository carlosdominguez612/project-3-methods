package week_3;

import org.junit.Test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.Assert.*;
import static test_utils.MethodUtil.findMethod;
import static test_utils.PrintUtils.catchStandardOut;
import static test_utils.PrintUtils.resetStandardOut;

public class Question_2_Wear_A_HatTest {
    
    @Test(timeout = 3000)
    public void createdDoYouNeedAHatMethod() {
        Method findHat = findMethod("week_3.Question_2_Wear_A_Hat", "doYouNeedAHat", new Class[]{double.class});
    }
        
        
        @Test(timeout = 3000)
    public void doYouNeedAHatTodayAbove40() {
        findAndInvokeHatMethod(40.0000001, false);
        findAndInvokeHatMethod(70.0, false);
    }
    
    
    @Test(timeout = 3000)
    public void doYouNeedAHatTodayAt40() {
        findAndInvokeHatMethod(40.0, true);
    }
    
    
    @Test(timeout = 3000)
    public void doYouNeedAHatTodayBelow40() {
        findAndInvokeHatMethod(39.9999, true);
        findAndInvokeHatMethod(20, true);
        findAndInvokeHatMethod(-10, true);
    }


    @Test(timeout = 3000)
    public void hatMethodDoesNotPrint() {

        catchStandardOut();
        // call method with both possible parameters.
        findAndInvokeHatMethod(100, false);
        findAndInvokeHatMethod(0, true);
        String output = resetStandardOut();
        assertTrue("Don't print the result (or anything else) in the doYouNeedAHat method. Return the boolean value to main. " +
                "\nThe main method should print the result to the user.", output.isEmpty());

    }

    private void findAndInvokeHatMethod(double tempIn, boolean expectedOut) {

        Method findHat = findMethod("week_3.Question_2_Wear_A_Hat", "doYouNeedAHat", new Class[]{double.class});
        
        try {

            boolean wearHat = (boolean) findHat.invoke(null, tempIn);
            assertEquals("Your doYouNeedAHat method, called with the temperature '"
                            + tempIn
                            + "' is expected to return "
                            + expectedOut
                            + ".\n",
                    expectedOut, wearHat);

        }
        catch (NullPointerException e) {
            fail("Make sure the doYouNeedAHat method is static. The method header should start public static... ");
        }
        catch (InvocationTargetException ie) {
            String message = "When called with the double '" + tempIn + "' your method threw a " + ie.getTargetException().getClass().toString() + ", " + ie.getTargetException().getMessage();
            fail(message);
        } catch (ClassCastException e) {
            fail("Is your method returning the correct type of data? It should return a boolean.");
        } catch (Exception e) {
            fail("This exception was thrown: " + e.getMessage());
        }

    }
}
