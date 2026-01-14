package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    @DisplayName("Add numbers")
    void add() {
        assertEquals(4, Calculator.add(2, 2));
        assertEquals(-4, Calculator.add(4, -8));
        assertEquals(0, Calculator.add(0, 0, 0));
        assertEquals(-10, Calculator.add(-5, 0, -2, -2, -1));
    }

    @Test
    @DisplayName("Multiply numbers")
    void multiply() {
        assertEquals(4, Calculator.multiply(2, 2));
        assertEquals(8, Calculator.multiply(4, 2));
        assertEquals(16, Calculator.multiply(4, 4));
        assertEquals(4, Calculator.multiply(4));
        assertEquals(0, Calculator.multiply(0));
        assertEquals(0, Calculator.multiply(0, 5));
        assertEquals(-25, Calculator.multiply(5, -5));
        assertEquals(-2, Calculator.multiply(-2));
    }

    @Test
    @DisplayName("Abs of number")
    void abs() {
        assertEquals(2, Calculator.abs(2));
        assertEquals(4, Calculator.abs(4));
        assertEquals(0, Calculator.abs(0));
        assertEquals(1, Calculator.abs(-1));
        assertEquals(25, Calculator.abs(-25));
    }

    @Test
    @DisplayName("Power of number")
    void pow() {
        assertEquals(1, Calculator.pow(2, 0));
        assertEquals(4, Calculator.pow(4, 1));
        assertEquals(16, Calculator.pow(2, 4));
        assertEquals(27, Calculator.pow(3, 3));
    }

    @Test
    @DisplayName("Square root of number")
    void sqrt() {
        assertEquals(2, Calculator.sqrt(4));
        assertEquals(4, Calculator.sqrt(16));
        assertEquals(1.41, Calculator.sqrt(2));
        assertEquals(1.73, Calculator.sqrt(3));
    }

    @Test
    @DisplayName("Factorial of number")
    void factorial() {
        assertEquals(1, Calculator.factorial(1));
        assertEquals(120, Calculator.factorial(5));
        assertEquals(5040, Calculator.factorial(7));
        assertEquals(2, Calculator.factorial(2));
    }
}