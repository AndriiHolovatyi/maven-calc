package org.holovatyi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for simple App.
 */
public class CalculatorTest {

    private static final double DELTA = 0.0001; // можлива похибка

    //додавання
    @Test
    void testAddPositiveNumbers() {
        assertEquals(5.0, Calculator.add(2.0, 3.0), DELTA, "2.0 + 3.0 має дорівнювати 5.0");
    }
    @Test
    void testAddNegativeNumbers() {
        assertEquals(-5.0, Calculator.add(-2.0, -3.0), DELTA, "-2.0 + (-3.0) має дорівнювати -5.0");
    }
    @Test
    void testAddZero() {
        assertEquals(10.5, Calculator.add(10.5, 0.0), DELTA, "Додавання нуля не повинно змінювати число");
    }
    //віднімання
    @Test
    void testSubtractPositiveNumbers() {
        assertEquals(1.0, Calculator.subtract(4.0, 3.0), DELTA, "4.0 - 3.0 має дорівнювати 1.0");
    }
    @Test
    void testSubtractNegativeResult() {
        assertEquals(-5.0, Calculator.subtract(5.0, 10.0), DELTA, "5.0 - 10.0 має дорівнювати -5.0");
    }
    @Test
    void testSubtractZero() {
        assertEquals(15.0, Calculator.subtract(15.0, 0.0), DELTA, "Віднімання нуля не повинно змінювати число");
    }
    //множення
    @Test
    void testMultiplyPositiveNumbers() {
        assertEquals(12.0, Calculator.multiply(4.0, 3.0), DELTA, "4.0 * 3.0 має дорівнювати 12.0");
    }
    @Test
    void testMultiplyByZero() {
        assertEquals(0.0, Calculator.multiply(100.0, 0.0), DELTA, "Множення на нуль має давати 0");
    }
    @Test
    void testMultiplyNegativeNumbers() {
        assertEquals(15.0, Calculator.multiply(-5.0, -3.0), DELTA, "(-5.0) * (-3.0) має дорівнювати 15.0");
    }
    //ділення
    @Test
    void testDividePositiveNumbers() {
        assertEquals(2.0, Calculator.divide(10.0, 5.0), DELTA, "10.0 / 5.0 має дорівнювати 2.0");
    }
    @Test
    void testDivideNegativeResult() {
        assertEquals(-5.0, Calculator.divide(25.0, -5.0), DELTA, "25.0 / (-5.0) має дорівнювати -5.0");
    }
    @Test
    void testDivideFloatResult() {
        assertEquals(0.5, Calculator.divide(1.0, 2.0), DELTA, "1.0 / 2.0 має дорівнювати 0.5");
    }
    @Test
    void testDivideByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Calculator.divide(10.0, 0.0);
        });
        String expectedMessage = "Не можна ділити на 0.";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage), "Повідомлення про помилку ділення на нуль");
    }
}