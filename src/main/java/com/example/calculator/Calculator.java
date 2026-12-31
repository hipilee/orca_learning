package com.example.calculator;

/**
 * A simple integer calculator supporting the four basic arithmetic operations.
 */
public final class Calculator {

    private Calculator() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Adds two integers.
     *
     * @param a first operand
     * @param b second operand
     * @return {@code a + b}
     */
    public static int add(int a, int b) {
        return a + b;
    }

    /**
     * Subtracts {@code b} from {@code a}.
     *
     * @param a minuend
     * @param b subtrahend
     * @return {@code a - b}
     */
    public static int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Multiplies two integers.
     *
     * @param a first factor
     * @param b second factor
     * @return {@code a * b}
     */
    public static int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divides {@code a} by {@code b} using integer division (truncating toward zero).
     *
     * @param a dividend
     * @param b divisor, must not be zero
     * @return {@code a / b}
     * @throws ArithmeticException if {@code b} is zero
     */
    public static int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}
