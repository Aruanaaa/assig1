package com.example.algorithms;

public class Select {

    public static <T extends Comparable<T>> T select(T[] array, int k) {
        Metrics.reset();
        if (array == null || k < 0 || k >= array.length) {
            throw new IllegalArgumentException("Invalid input");
        }
        return quickSelect(array, 0, array.length - 1, k);
    }

    private static <T extends Comparable<T>> T quickSelect(T[] array, int left, int right, int k) {
        Metrics.enterRecursion();
        try {
            while (true) {
                if (left == right) return array[left];

                int pivotIndex = medianOfMediansPartition(array, left, right);
                
                if (k == pivotIndex) {
                    return array[k];
                } else if (k < pivotIndex) {
                    right = pivotIndex - 1;
                } else {
                    left = pivotIndex + 1;
                }
            }
        } finally {
            Metrics.exitRecursion();
        }
    }

    private static <T extends Comparable<T>> int medianOfMediansPartition(T[] array, int left, int right) {
        T pivot = medianOfMedians(array, left, right);
        
        // Find pivot index and swap to end
        int pivotIndex = left;
        for (int i = left; i <= right; i++) {
            Metrics.recordComparison();
            if (array[i].equals(pivot)) {
                pivotIndex = i;
                break;
            }
        }
        swap(array, pivotIndex, right);
        
        // Standard partition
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

    private static <T extends Comparable<T>> T medianOfMedians(T[] array, int left, int right) {
        int n = right - left + 1;
        if (n <= 5) {
            return medianOfFive(array, left, right);
        }

        // Group by 5 and find medians
        int numGroups = (n + 4) / 5;
        @SuppressWarnings("unchecked")
        T[] medians = (T[]) new Comparable[numGroups];
        Metrics.recordAllocation();

        for (int i = 0; i < numGroups; i++) {
            int groupLeft = left + i * 5;
            int groupRight = Math.min(groupLeft + 4, right);
            medians[i] = medianOfFive(array, groupLeft, groupRight);
        }

        // Recursively find median of medians
        return quickSelect(medians, 0, numGroups - 1, numGroups / 2);
    }

    private static <T extends Comparable<T>> T medianOfFive(T[] array, int left, int right) {
        insertionSort(array, left, right);
        return array[left + (right - left) / 2];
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

    private static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static Metrics.MetricsSnapshot getMetrics() {
        return Metrics.snapshot();
    }
}