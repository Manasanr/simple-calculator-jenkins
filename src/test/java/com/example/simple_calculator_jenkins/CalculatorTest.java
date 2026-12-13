package com.example.simple_calculator_jenkins;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    public void testAdd() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    public void testSubtract() {
        assertEquals(3, calc.subtract(5, 2));
    }

    @Test
    public void testMultiply() {
        assertEquals(10, calc.multiply(5, 2));
    }

    @Test
    public void testDivide() {
        assertEquals(5, calc.divide(10, 2));
    }
}