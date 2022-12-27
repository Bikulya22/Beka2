package com.junit.class01;

//Test Case for division
//1. a=1, b=2, expected outcome=0
//2. a=10, b=10, expected outcome=1
//3. a=10, b=0, expected outcome=Exception
//4. a=0, b=10, expected outcome=0
//5. a=20, b=10, expected outcome=2
//6. a=-20, b=10, expected outcome=-2
//7. a=-20, b=-10, expected outcome=2
//8. a=20, b=-10, expected outcome=-2
//9. a=0, b=0, expected outcome=Exception
//10. a=5, b=1, expected outcome=5
//6. a=10000, b=2500, expected outcome=4

import org.junit.Assert;
import org.junit.Test;

public class DivisionTest {
    Calculator c = new Calculator();

    // @Test //Annotation this is special symbol to tell Java this is not method but this is the test case
    @Test
    public void verifyFirstNumberGreaterThenSecondNumber() {
        int expectedResult = 2;
        int a = 10, b = 5;                                                          //Testing number 5
        int actualResult = c.div(a, b);
        String message = "expected=" + expectedResult + ":Actual=" + actualResult;
        Assert.assertTrue(message, expectedResult == actualResult);

    }

    @Test
    public void verifyWhenBothNumbersAreEqual2() {
        int expectedResult = 1;
        int a = 10, b = 10;                                                          //Testing number 5
        int actualResult = c.div(b, a);
        String message = "expected=" + expectedResult + ":Actual=" + actualResult;
        Assert.assertTrue(message, expectedResult == actualResult);
    }
    @Test
    public void verifyFirstNumberLessThenSecondNumber1 () {
        int expectedResult = 0;
        int a = 1, b = 2;                                                          //Testing number 5
        int actualResult = c.div(a,b);
        String message = "expected=" + expectedResult + ":Actual=" + actualResult;
        Assert.assertTrue(message, expectedResult == actualResult);
    }
}