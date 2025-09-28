package com.example.algorithms;

public class Main {
    public static void main(String[] args) {
        System.out.println("Divide and Conquer Algorithms Project");
        
        // Test MergeSort
        Integer[] array = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        System.out.print("Original array: ");
        for (int num : array) System.out.print(num + " ");
        System.out.println();
        
        MergeSort.sort(array);
        
        System.out.print("Sorted array: ");
        for (int num : array) System.out.print(num + " ");
        System.out.println();
        
        Metrics.MetricsSnapshot metrics = MergeSort.getMetrics();
        System.out.println("Metrics: " + metrics);
        System.out.println("Project compiled successfully!");
    }
}