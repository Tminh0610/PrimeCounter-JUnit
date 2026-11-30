
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositiveCounterTest {

    // Test 1: Tat ca cac phan tu deu la so duong
    @Test
    void testPositiveNumbers() {
        int[] numbers = {1, 2, 3};

        assertEquals(3,
                PositiveCounter.countPositive(numbers));
    }

    // Test 2: Tat ca cac phan tu deu khong duong
    @Test
    void testNonPositiveNumbers() {
        int[] numbers = {-1, 0, -5};

        assertEquals(0,
                PositiveCounter.countPositive(numbers));
    }

    // Test 3: Mang rong
    @Test
    void testEmptyArray() {
        int[] numbers = {};

        assertEquals(0,
                PositiveCounter.countPositive(numbers));
    }
}

