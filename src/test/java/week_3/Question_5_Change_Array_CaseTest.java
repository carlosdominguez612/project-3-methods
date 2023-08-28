package week_3;

import org.junit.Test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

import static org.junit.Assert.*;
import static test_utils.MethodUtil.findMethod;

public class Question_5_Change_Array_CaseTest {

    @Test(timeout = 3000)
    public void doesArrayContainStringMethodDeclared() {
        Method convertMethod = findMethod("week_3.Question_5_Array_Contains_String", "doesArrayContainString", new Class[]{String[].class, String.class});
        assertEquals("Your doesArrayContainString method should return boolean.", boolean.class, convertMethod.getReturnType());
    }

    @Test(timeout=3000)
    public void testDoesArrayContainString() {
        invokeDoesArrayContainString(new String[]{"a", "b", "c"}, "a", true);
        invokeDoesArrayContainString(new String[]{"a", "a", "c"}, "a", true);
        invokeDoesArrayContainString(new String[]{"a", "B", "c"}, "B", true);
        invokeDoesArrayContainString(new String[]{"Pizza", "taco", "sushi", "omelette"}, "Pizza", true);
        invokeDoesArrayContainString(new String[]{"Pizza", "taco", "sushi", "omelette"}, "taco", true);
        invokeDoesArrayContainString(new String[]{"Pizza", "taco", "sushi", "omelette"}, "sushi", true);
        invokeDoesArrayContainString(new String[]{"Pizza", "taco", "sushi", "omelette"}, "omelette", true);
    }


    @Test(timeout=3000)
    public void testDoesArrayNOTContainString() {
        invokeDoesArrayContainString(new String[]{"a", "b", "c"}, "A", false);
        invokeDoesArrayContainString(new String[]{"a", "B", "c"}, "b", false);
        invokeDoesArrayContainString(new String[]{"Pizza", "taco", "sushi", "omelette"}, "burrito", false);
        invokeDoesArrayContainString(new String[]{"Pizza", "taco", "sushi", "omelette"}, "SUSHI", false);
        invokeDoesArrayContainString(new String[]{ }, "omelette", false);
        invokeDoesArrayContainString(new String[]{ }, "pizza", false);
        invokeDoesArrayContainString(new String[]{ }, "sushi", false);
    }

    @Test(timeout = 3000)
    public void testNullArrayDoesNotContainAnyStrings(){
        invokeDoesArrayContainString(null, "sushi", false);
        invokeDoesArrayContainString(null, "", false);
        invokeDoesArrayContainString(null, "a", false);
    }

    @Test(timeout = 3000)
    public void testDoesArrayContainEmptyString(){
        invokeDoesArrayContainString(new String[]{"a", "b", "c"}, "", false);
        invokeDoesArrayContainString(new String[]{"a", "", "c"}, "", true);
    }


    private void invokeDoesArrayContainString(String[] inputArray, String search, boolean expectedOut) {

        Method method = findMethod("week_3.Question_5_Array_Contains_String", "doesArrayContainString", new Class[]{String[].class, String.class});

        try {

            Object returnValue = method.invoke(null, inputArray, search);
            boolean booleanReturn = (boolean) returnValue;

            
            assertEquals("Your doesArrayContainString method, called with the Array '"
                            + Arrays.toString(inputArray)
                            + "\n and the search string " + search
                            + "\n is expected to return " + booleanReturn,
                    expectedOut, booleanReturn);

        } catch (InvocationTargetException ie) {
            String message = "When called with the Array '" + Arrays.toString(inputArray) + "' your method threw a " + ie.getTargetException().getClass().toString() + ", " + ie.getTargetException().getMessage();
            fail(message);
        } catch (ClassCastException e) {
            fail("Is your method returning something? The return type should be boolean (lowercase b), not Boolean (uppercase B).");
        } catch (Exception e) {
            fail("This exception was thrown: " + e.getMessage());
        }
        
    }
    
    
}