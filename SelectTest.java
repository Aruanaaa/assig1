// src/test/java/com/example/algorithms/SelectTest.java
package com.example.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

public class SelectTest {

    @Test
    void testEmptyArray() {
        Integer[] array = {};
        assertThrows(IllegalArgumentException.class, () -> Select.select(array, 0));
    }

    @Test
    void testSingleElement() {
        Integer[] array = {5};
        assertEquals(5, Select.select(array, 0));
    }

    @Test
    void testKthSmallest() {
        Integer[] array = {7, 3, 1, 9, 5};
        assertEquals(1, Select.select(array, 0)); // smallest
        assertEquals(3, Select.select(array, 1)); // second smallest
        assertEquals(5, Select.select(array, 2)); // median
        assertEquals(7, Select.select(array, 3)); // second largest
        assertEquals(9, Select.select(array, 4)); // largest
    }

    @Test
    void testCompareWithArraysSort() {
        Random random = new Random(42);
        for (int trial = 0; trial < 100; trial++) {
            int n = 10 + random.nextInt(100);
            Integer[] array = new Integer[n];
            for (int i = 0; i < n; i++) {
                array[i] = random.nextInt(1000);
            }

            int k = random.nextInt(n);
            Integer result = Select.select(array, k);

            Integer[] copy = Arrays.copyOf(array, array.length);
            Arrays.sort(copy);

            assertEquals(copy[k], result,
                    String.format("Failed for k=%d in trial %d", k, trial));
        }
    }

    @Test
    void testDuplicates() {
        Integer[] array = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3};
        assertEquals(1, Select.select(array, 0));
        assertEquals(1, Select.select(array, 1));
        assertEquals(2, Select.select(array, 2));
        assertEquals(3, Select.select(array, 3));
    }
}