package com.example.algorithms;

import java.util.Arrays;

public class FinalValidation {
    public static void main(String[] args) {
        System.out.println("=== FINAL VALIDATION ===");
        
        // Test 1: Sorting algorithms
        Integer[] testArray = {64, 34, 25, 12, 22, 11, 90};
        Integer[] copy1 = testArray.clone();
        Integer[] copy2 = testArray.clone();
        
        MergeSort.sort(copy1);
        QuickSort.sort(copy2);
        
        boolean sortValid = Arrays.equals(copy1, copy2);
        System.out.println("Sorting algorithms consistent: " + sortValid);
        System.out.println("MergeSort result: " + Arrays.toString(copy1));
        
        // Test 2: Select algorithm
        Integer[] selectArray = {64, 34, 25, 12, 22, 11, 90};
        Integer median = Select.select(selectArray, 3);
        System.out.println("Select k=3: " + median);
        
        // Test 3: Closest pair
        Point[] points = {
            new Point(0, 0), new Point(1, 1),
            new Point(2, 2), new Point(3, 3)
        };
        ClosestPair.Pair closest = ClosestPair.findClosestPair(points);
        System.out.println("Closest pair: " + closest);
        
        // Test 4: Metrics working
        System.out.println("MergeSort metrics: " + MergeSort.getMetrics());
        System.out.println("QuickSort metrics: " + QuickSort.getMetrics());
        
        System.out.println("=== ALL TESTS COMPLETED ===");
    }
}