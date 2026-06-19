package com.hamaili.calculator;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/**
 * Keeps the calculator state and executes the arithmetic operations.
 *
 * The UI does not manipulate numbers directly. It sends user actions to this
 * class, and the engine returns the text that should be shown on the display.
 * This keeps the Swing code simple and makes the calculation rules easier to
 * test or change later.
 *
 * Author: HAMAILI Ahmed-Imad
 */
public class CalculatorEngine {
    private static final MathContext DIVISION_CONTEXT = new MathContext(12, RoundingMode.HALF_UP);

    private String currentInput = "0";
    private BigDecimal storedOperand;
    private Operation pendingOperation;
    private boolean startNewInput = true;
    private boolean errorState = false;

    /**
     * Adds a digit to the current number.
     *
     * @param digit digit from 0 to 9
     * @return display text after the update
     */
    public String inputDigit(int digit) {
        if (digit < 0 || digit > 9) {
            throw new IllegalArgumentException("Digit must be between 0 and 9");
        }

        resetErrorIfNeeded();

        if (startNewInput || "0".equals(currentInput)) {
            currentInput = Integer.toString(digit);
            startNewInput = false;
        } else {
            currentInput += digit;
        }

        return currentInput;
    }

    /**
     * Adds a decimal separator to the current input.
     *
     * @return display text after the update
     */
    public String inputDecimalPoint() {
        resetErrorIfNeeded();

        if (startNewInput) {
            currentInput = "0.";
            startNewInput = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }

        return currentInput;
    }

    /**
     * Stores the selected operation and prepares the second operand input.
     *
     * @param operation selected arithmetic operation
     * @return display text after the update
     */
    public String chooseOperation(Operation operation) {
        resetErrorIfNeeded();

        if (pendingOperation != null && !startNewInput) {
            evaluate();
        }

        storedOperand = parseCurrentInput();
        pendingOperation = operation;
        startNewInput = true;
        return format(storedOperand);
    }

    /**
     * Runs the pending operation when the user presses equals.
     *
     * @return display text after the operation
     */
    public String evaluate() {
        resetErrorIfNeeded();

        if (pendingOperation == null || storedOperand == null) {
            return currentInput;
        }

        BigDecimal rightOperand = parseCurrentInput();
        BigDecimal result;

        try {
            result = pendingOperation.apply(storedOperand, rightOperand);
        } catch (ArithmeticException exception) {
            currentInput = "Cannot divide by zero";
            storedOperand = null;
            pendingOperation = null;
            startNewInput = true;
            errorState = true;
            return currentInput;
        }

        currentInput = format(result);
        storedOperand = result;
        pendingOperation = null;
        startNewInput = true;
        return currentInput;
    }

    /**
     * Removes the last character from the current input.
     *
     * @return display text after the update
     */
    public String backspace() {
        resetErrorIfNeeded();

        if (startNewInput || currentInput.length() <= 1) {
            currentInput = "0";
            startNewInput = true;
        } else {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
            if ("-".equals(currentInput) || currentInput.isBlank()) {
                currentInput = "0";
                startNewInput = true;
            }
        }

        return currentInput;
    }

    /**
     * Clears the full calculator state.
     *
     * @return display text after reset
     */
    public String clear() {
        currentInput = "0";
        storedOperand = null;
        pendingOperation = null;
        startNewInput = true;
        errorState = false;
        return currentInput;
    }

    public String getDisplayText() {
        return currentInput;
    }

    public Operation getPendingOperation() {
        return pendingOperation;
    }

    private void resetErrorIfNeeded() {
        if (errorState) {
            clear();
        }
    }

    private BigDecimal parseCurrentInput() {
        return new BigDecimal(currentInput);
    }

    private String format(BigDecimal value) {
        BigDecimal normalized = value.stripTrailingZeros();
        if (normalized.scale() < 0) {
            normalized = normalized.setScale(0);
        }
        return normalized.toPlainString();
    }

    /**
     * Arithmetic operations supported by the calculator.
     */
    public enum Operation {
        ADD("+") {
            @Override
            BigDecimal apply(BigDecimal left, BigDecimal right) {
                return left.add(right);
            }
        },
        SUBTRACT("-") {
            @Override
            BigDecimal apply(BigDecimal left, BigDecimal right) {
                return left.subtract(right);
            }
        },
        MULTIPLY("*") {
            @Override
            BigDecimal apply(BigDecimal left, BigDecimal right) {
                return left.multiply(right);
            }
        },
        DIVIDE("/") {
            @Override
            BigDecimal apply(BigDecimal left, BigDecimal right) {
                if (BigDecimal.ZERO.compareTo(right) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return left.divide(right, DIVISION_CONTEXT);
            }
        };

        private final String symbol;

        Operation(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }

        abstract BigDecimal apply(BigDecimal left, BigDecimal right);
    }
}
