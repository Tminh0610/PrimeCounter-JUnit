
package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PositiveCounterTest {

    // TEST STATEMENT COVERAGE

    @Test
    void testPositiveNumbers() {
        int[] numbers = {1, 2, 3};

        assertEquals(3,
                PositiveCounter.countPositive(numbers));
    }

    @Test
    void testNonPositiveNumbers() {
        int[] numbers = {-1, 0, -5};

        assertEquals(0,
                PositiveCounter.countPositive(numbers));
    }

    @Test
    void testEmptyArray() {
        int[] numbers = {};

        assertEquals(0,
                PositiveCounter.countPositive(numbers));
    }

    // TEST PATH COVERAGE

    @Test
    void testPathCoverage() {

        // T T T
        assertEquals(3,
                PositiveCounter.countPositive(
                        new int[]{1, 2, 3}));

        // T T F
        assertEquals(2,
                PositiveCounter.countPositive(
                        new int[]{1, 2, 0}));

        // T F T
        assertEquals(2,
                PositiveCounter.countPositive(
                        new int[]{1, 0, 3}));

        // T F F
        assertEquals(1,
                PositiveCounter.countPositive(
                        new int[]{1, 0, 0}));

        // F T T
        assertEquals(2,
                PositiveCounter.countPositive(
                        new int[]{0, 2, 3}));

        // F T F
        assertEquals(1,
                PositiveCounter.countPositive(
                        new int[]{0, 2, 0}));

        // F F T
        assertEquals(1,
                PositiveCounter.countPositive(
                        new int[]{0, 0, 3}));

        // F F F
        assertEquals(0,
                PositiveCounter.countPositive(
                        new int[]{0, 0, 0}));
    }
}
