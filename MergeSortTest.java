$testCode = @'
        package com.example.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

        import java.util.Arrays;
import java.util.Random;

public class MergeSortTest {

    @Test
    void testEmptyArray() {
        Integer[] array = {};
        MergeSort.sort(array);
        assertEquals(0, array.length);
    }

    @Test
    void testSingleElement() {
        Integer[] array = {5};
        MergeSort.sort(array);
        assertArrayEquals(new Integer[]{5}, array);
    }

    @Test
    void testSortedArray() {
        Integer[] array = {1, 2, 3, 4, 5};
        MergeSort.sort(array);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, array);
    }

    @Test
    void testReverseSortedArray() {
        Integer[] array = {5, 4, 3, 2, 1};
        MergeSort.sort(array);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, array);
    }

    @Test
    void testRandomArray() {
        Random random = new Random(42);
        Integer[] array = new Integer[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(1000);
        }

        Integer[] copy = Arrays.copyOf(array, array.length);
        MergeSort.sort(array);
        Arrays.sort(copy);

        assertArrayEquals(copy, array);
    }

    @Test
    void testDuplicates() {
        Integer[] array = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3};
        MergeSort.sort(array);
        assertArrayEquals(new Integer[]{1, 1, 2, 3, 3, 4, 5, 5, 6, 9}, array);
    }
}
'@

        [System.IO.File]::WriteAllText("src/test/java/com/example/algorithms/MergeSortTest.java", $testCode, [System.Text.UTF8Encoding]::new($false))