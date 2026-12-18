
package com.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AverageCalculatorTest {

    AverageCalculator calculator = new AverageCalculator();

    @Test
    public void testAverageOfTwoNumbers() {

        double result = calculator.averageOfTwo(10, 20);

        assertEquals(15.0, result, 0.001);
    }

    @Test
    public void testAverageOfThreeNumbers() {

        double result = calculator.averageOfThree(10, 20, 30);

        assertEquals(20.0, result, 0.001);
    }
}
