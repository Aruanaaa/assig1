// src/test/java/com/example/algorithms/QuickSortTest.java
package com.example.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

public class QuickSortTest {

    @Test
    void testEmptyArray() {
        Integer[] array = {};
        QuickSort.sort(array);
        assertEquals(0, array.length);
    }

    @Test
    void testSingleElement() {
        Integer[] array = {5};
        QuickSort.sort(array);
        assertArrayEquals(new Integer[]{5}, array);
    }

    @Test
    void testSortedArray() {
        Integer[] array = {1, 2, 3, 4, 5};
        QuickSort.sort(array);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, array);
    }

    @Test
    void testReverseSortedArray() {
        Integer[] array = {5, 4, 3, 2, 1};
        QuickSort.sort(array);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, array);
    }

    @Test
    void testRandomArray() {
        Random random = new Random(42);
        Integer[] array = new Integer[1000];
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(10000);
        }

        Integer[] copy = Arrays.copyOf(array, array.length);
        QuickSort.sort(array);
        Arrays.sort(copy);

        assertArrayEquals(copy, array);

        // Test recursion depth is bounded
        Metrics.MetricsSnapshot metrics = QuickSort.getMetrics();
        int maxExpectedDepth = (int) (2 * (Math.log(array.length) / Math.log(2))) + 10;
        assertTrue(metrics.maxRecursionDepth <= maxExpectedDepth,
                "Recursion depth should be O(log n), got: " + metrics.maxRecursionDepth);
    }

    @Test
    void testAllEqual() {
        Integer[] array = {5, 5, 5, 5, 5};
        QuickSort.sort(array);
        assertArrayEquals(new Integer[]{5, 5, 5, 5, 5}, array);
    }
}