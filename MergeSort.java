package com.example.algorithms;

public class MergeSort {
    private static final int INSERTION_SORT_THRESHOLD = 16;

    public static <T extends Comparable<T>> void sort(T[] array) {
        Metrics.reset();
        if (array == null || array.length <= 1) return;
        
        @SuppressWarnings("unchecked")
        T[] buffer = (T[]) new Comparable[array.length];
        Metrics.recordAllocation();
        
        mergeSort(array, buffer, 0, array.length - 1);
    }

    private static <T extends Comparable<T>> void mergeSort(T[] array, T[] buffer, int left, int right) {
        Metrics.enterRecursion();
        try {
            if (right - left + 1 <= INSERTION_SORT_THRESHOLD) {
                insertionSort(array, left, right);
                return;
            }

            int mid = left + (right - left) / 2;
            mergeSort(array, buffer, left, mid);
            mergeSort(array, buffer, mid + 1, right);
            merge(array, buffer, left, mid, right);
        } finally {
            Metrics.exitRecursion();
        }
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

    private static <T extends Comparable<T>> void merge(T[] array, T[] buffer, int left, int mid, int right) {
        System.arraycopy(array, left, buffer, left, right - left + 1);

        int i = left, j = mid + 1, k = left;
        
        while (i <= mid && j <= right) {
            Metrics.recordComparison();
            if (buffer[i].compareTo(buffer[j]) <= 0) {
                array[k++] = buffer[i++];
            } else {
                array[k++] = buffer[j++];
            }
        }

        while (i <= mid) {
            array[k++] = buffer[i++];
        }
        
        while (j <= right) {
            array[k++] = buffer[j++];
        }
    }

    public static Metrics.MetricsSnapshot getMetrics() {
        return Metrics.snapshot();
    }
}