package com.example.algorithms;

import java.util.Random;

public class QuickSort {
    private static final Random random = new Random();

    public static <T extends Comparable<T>> void sort(T[] array) {
        Metrics.reset();
        if (array == null || array.length <= 1) return;
        quickSort(array, 0, array.length - 1);
    }

    private static <T extends Comparable<T>> void quickSort(T[] array, int left, int right) {
        while (left < right) {
            Metrics.enterRecursion();
            try {
                if (right - left < 16) {
                    insertionSort(array, left, right);
                    return;
                }

                int pivotIndex = partition(array, left, right);
                
                // Recurse on smaller partition, iterate on larger
                if (pivotIndex - left < right - pivotIndex) {
                    quickSort(array, left, pivotIndex - 1);
                    left = pivotIndex + 1;
                } else {
                    quickSort(array, pivotIndex + 1, right);
                    right = pivotIndex - 1;
                }
            } finally {
                Metrics.exitRecursion();
            }
        }
    }

    private static <T extends Comparable<T>> int partition(T[] array, int left, int right) {
        // Randomized pivot
        int pivotIndex = left + random.nextInt(right - left + 1);
        swap(array, pivotIndex, right);
        
        T pivot = array[right];
        int i = left - 1;
        
        for (int j = left; j < right; j++) {
            Metrics.recordComparison();
            if (array[j].compareTo(pivot) <= 0) {
                i++;
                swap(array, i, j);
            }
        }
        
        swap(array, i + 1, right);
        return i + 1;
    }

    private static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    private static <T extends Comparable<T>> void insertionSort(T[] array, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            T key = array[i];
            int j = i - 1;
            
            while (j >= left) {
                Metrics.recordComparison();
                if (array[j].compareTo(key) <= 0) break;
                
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    public static Metrics.MetricsSnapshot getMetrics() {
        return Metrics.snapshot();
    }
}