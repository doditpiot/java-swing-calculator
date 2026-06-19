package com.hamaili.calculator;

import com.hamaili.calculator.CalculatorEngine.Operation;

/**
 * Small dependency-free smoke test for the calculator engine.
 *
 * Author: HAMAILI Ahmed-Imad
 */
public final class CalculatorEngineSmokeTest {
    private CalculatorEngineSmokeTest() {
        // No instances required.
    }

    public static void main(String[] args) {
        testAddition();
        testSubtraction();
        testMultiplication();
        testDivision();
        testDivisionByZero();
        System.out.println("CalculatorEngine smoke tests passed.");
    }

    private static void testAddition() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit(1);
        engine.inputDigit(2);
        engine.chooseOperation(Operation.ADD);
        engine.inputDigit(3);
        assertEquals("15", engine.evaluate());
    }

    private static void testSubtraction() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit(9);
        engine.chooseOperation(Operation.SUBTRACT);
        engine.inputDigit(4);
        assertEquals("5", engine.evaluate());
    }

    private static void testMultiplication() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit(7);
        engine.chooseOperation(Operation.MULTIPLY);
        engine.inputDigit(6);
        assertEquals("42", engine.evaluate());
    }

    private static void testDivision() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit(8);
        engine.chooseOperation(Operation.DIVIDE);
        engine.inputDigit(2);
        assertEquals("4", engine.evaluate());
    }

    private static void testDivisionByZero() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit(8);
        engine.chooseOperation(Operation.DIVIDE);
        engine.inputDigit(0);
        assertEquals("Cannot divide by zero", engine.evaluate());
    }

    private static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected '" + expected + "' but got '" + actual + "'");
        }
    }
}
