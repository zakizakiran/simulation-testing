package com.unikom.testing;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * INTEGRATION TESTING
 * Menguji apakah CalculatorService dan SESimpleAdd bekerja dengan benar
 * ketika digabungkan/berinteraksi satu sama lain.
 */
public class CalculatorServiceTest {

    private final CalculatorService service = new CalculatorService();

    @Test
    @DisplayName("Integrasi add() + multiply(): (2+3)*4 = 20")
    void testAddThenMultiply_integration() {
        int result = service.addThenMultiply(2, 3, 4);
        assertEquals(20, result);
    }

    @Test
    @DisplayName("Integrasi subtract() + add(): (10-4)+5 = 11")
    void testSubtractThenAdd_integration() {
        int result = service.subtractThenAdd(10, 4, 5);
        assertEquals(11, result);
    }

    @Test
    @DisplayName("Integrasi AddString() + multiply(): (\"10\"+\"5\")*2 = 30")
    void testProcessStringOperation_integration() {
        int result = service.processStringOperation("10", "5", 2);
        assertEquals(30, result);
    }

    @Test
    @DisplayName("Integrasi: input string tidak valid tetap melempar exception ke pemanggil")
    void testProcessStringOperation_invalidInput_propagatesException() {
        assertThrows(NumberFormatException.class,
                () -> service.processStringOperation("abc", "5", 2));
    }
}
