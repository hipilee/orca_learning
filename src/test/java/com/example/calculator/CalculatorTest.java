package com.example.calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Calculator")
class CalculatorTest {

    // ---------- add ----------

    @ParameterizedTest(name = "add({0}, {1}) = {2}")
    @CsvSource({
            "1, 2, 3",
            "-1, -2, -3",
            "5, -3, 2",
            "0, 0, 0",
            "7, 0, 7",
            "0, 7, 7",
            "2147483647, 0, 2147483647",
            "-2147483648, 0, -2147483648",
            "2147483647, 1, -2147483648" // overflow wraps around per Java int semantics
    })
    void add_returnsSum(int a, int b, int expected) {
        assertEquals(expected, Calculator.add(a, b));
    }

    // ---------- subtract ----------

    @ParameterizedTest(name = "subtract({0}, {1}) = {2}")
    @CsvSource({
            "5, 3, 2",
            "3, 5, -2",
            "-3, -5, 2",
            "0, 7, -7",
            "7, 0, 7",
            "0, 0, 0",
            "-2147483648, 1, 2147483647", // overflow wraps around per Java int semantics
            "2147483647, 2147483647, 0"
    })
    void subtract_returnsDifference(int a, int b, int expected) {
        assertEquals(expected, Calculator.subtract(a, b));
    }

    // ---------- multiply ----------

    @ParameterizedTest(name = "multiply({0}, {1}) = {2}")
    @CsvSource({
            "2, 3, 6",
            "-2, 3, -6",
            "-2, -3, 6",
            "0, 5, 0",
            "5, 0, 0",
            "1, 2147483647, 2147483647",
            "-1, 2147483647, -2147483647"
    })
    void multiply_returnsProduct(int a, int b, int expected) {
        assertEquals(expected, Calculator.multiply(a, b));
    }

    // ---------- divide ----------

    @ParameterizedTest(name = "divide({0}, {1}) = {2}")
    @CsvSource({
            "6, 3, 2",
            "7, 2, 3",          // truncates toward zero
            "-7, 2, -3",        // truncates toward zero
            "7, -2, -3",
            "-6, -3, 2",
            "0, 5, 0",
            "4, 5, 0",
            "-2147483648, 1, -2147483648",
            "2147483647, -1, -2147483647"
    })
    void divide_returnsQuotient(int a, int b, int expected) {
        assertEquals(expected, Calculator.divide(a, b));
    }

    // ---------- divide by zero (exception cases) ----------

    @Test
    @DisplayName("divide(10, 0) throws ArithmeticException with a clear message")
    void divide_positiveByZero_throwsArithmeticException() {
        ArithmeticException exception = assertThrows(
                ArithmeticException.class, () -> Calculator.divide(10, 0));
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    @Test
    @DisplayName("divide(0, 0) throws ArithmeticException")
    void divide_zeroByZero_throwsArithmeticException() {
        ArithmeticException exception = assertThrows(
                ArithmeticException.class, () -> Calculator.divide(0, 0));
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    @Test
    @DisplayName("divide(-10, 0) throws ArithmeticException")
    void divide_negativeByZero_throwsArithmeticException() {
        ArithmeticException exception = assertThrows(
                ArithmeticException.class, () -> Calculator.divide(-10, 0));
        assertEquals("Cannot divide by zero", exception.getMessage());
    }
}
