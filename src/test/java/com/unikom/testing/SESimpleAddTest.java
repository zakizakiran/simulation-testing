package com.unikom.testing;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UNIT TESTING
 * Menguji setiap method di SESimpleAdd secara terisolasi (independen),
 * tanpa melibatkan class lain.
 */
public class SESimpleAddTest {

    @Test
    @DisplayName("add() - dua bilangan positif")
    void testAdd_positiveNumbers() {
        assertEquals(5, SESimpleAdd.add(2, 3));
    }

    @Test
    @DisplayName("add() - dua bilangan negatif")
    void testAdd_negativeNumbers() {
        assertEquals(-5, SESimpleAdd.add(-2, -3));
    }

    @Test
    @DisplayName("add() - salah satu bilangan nol")
    void testAdd_withZero() {
        assertEquals(7, SESimpleAdd.add(7, 0));
    }

    @Test
    @DisplayName("multiply() - dua bilangan positif")
    void testMultiply_positiveNumbers() {
        assertEquals(6, SESimpleAdd.multiply(2, 3));
    }

    @Test
    @DisplayName("multiply() - dikali nol")
    void testMultiply_byZero() {
        assertEquals(0, SESimpleAdd.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply() - bilangan negatif")
    void testMultiply_negativeNumbers() {
        assertEquals(-6, SESimpleAdd.multiply(-2, 3));
    }

    @Test
    @DisplayName("subtract() - hasil positif")
    void testSubtract_positiveResult() {
        assertEquals(2, SESimpleAdd.subtract(5, 3));
    }

    @Test
    @DisplayName("subtract() - hasil negatif")
    void testSubtract_negativeResult() {
        assertEquals(-2, SESimpleAdd.subtract(3, 5));
    }

    @Test
    @DisplayName("AddString() - input angka valid")
    void testAddString_validNumbers() {
        SESimpleAdd calc = new SESimpleAdd();
        assertEquals(30, calc.AddString("10", "20"));
    }

    @Test
    @DisplayName("AddString() - input bukan angka, harus melempar exception")
    void testAddString_invalidFormat_throwsException() {
        SESimpleAdd calc = new SESimpleAdd();
        assertThrows(NumberFormatException.class, () -> calc.AddString("abc", "20"));
    }
}
