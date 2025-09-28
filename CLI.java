package com.example.algorithms;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class CLI {

    public static void main(String[] args) {
        if (args.length < 2) {
            printUsage();
            return;
        }

        String command = args[0];
        int n = Integer.parseInt(args[1]);

        switch (command) {
            case "mergesort":
                runMergeSort(n);
                break;
            case "quicksort":
                runQuickSort(n);
                break;
            case "select":
                runSelect(n);
                break;
            case "closest":
                runClosestPair(n);
                break;
            case "benchmark":
                runBenchmark(n);
                break;
            default:
                printUsage();
        }
    }

    private static void printUsage() {
        System.out.println("Usage: java CLI <algorithm> <n>");
        System.out.println("Algorithms: mergesort, quicksort, select, closest, benchmark");
    }

    private static void runMergeSort(int n) {
        Integer[] array = generateRandomArray(n);
        long startTime = System.nanoTime();
        MergeSort.sort(array);
        long endTime = System.nanoTime();
        
        double timeMs = (endTime - startTime) / 1e6;
        Metrics.MetricsSnapshot metrics = MergeSort.getMetrics();
        
        System.out.printf("MergeSort: n=%d, time=%.3fms, %s%n", 
            n, timeMs, metrics);
        
        writeToCSV("mergesort.csv", n, timeMs, metrics);
    }

    private static void runQuickSort(int n) {
        Integer[] array = generateRandomArray(n);
        long startTime = System.nanoTime();
        QuickSort.sort(array);
        long endTime = System.nanoTime();
        
        double timeMs = (endTime - startTime) / 1e6;
        Metrics.MetricsSnapshot metrics = QuickSort.getMetrics();
        
        System.out.printf("QuickSort: n=%d, time=%.3fms, %s%n", 
            n, timeMs, metrics);
        
        writeToCSV("quicksort.csv", n, timeMs, metrics);
    }

    private static void runSelect(int n) {
        Integer[] array = generateRandomArray(n);
        int k = n / 2; // median
        
        long startTime = System.nanoTime();
        Integer result = Select.select(array, k);
        long endTime = System.nanoTime();
        
        double timeMs = (endTime - startTime) / 1e6;
        Metrics.MetricsSnapshot metrics = Select.getMetrics();
        
        System.out.printf("Select: n=%d, k=%d, result=%d, time=%.3fms, %s%n", 
            n, k, result, timeMs, metrics);
        
        writeToCSV("select.csv", n, timeMs, metrics);
    }

    private static void runClosestPair(int n) {
        Point[] points = generateRandomPoints(n);
        
        long startTime = System.nanoTime();
        ClosestPair.Pair result = ClosestPair.findClosestPair(points);
        long endTime = System.nanoTime();
        
        double timeMs = (endTime - startTime) / 1e6;
        Metrics.MetricsSnapshot metrics = ClosestPair.getMetrics();
        
        System.out.printf("ClosestPair: n=%d, %s, time=%.3fms, %s%n", 
            n, result, timeMs, metrics);
        
        writeToCSV("closest.csv", n, timeMs, metrics);
    }

    private static void runBenchmark(int maxN) {
        System.out.println("Running benchmark from n=100 to n=" + maxN);
        
        int[] sizes = {100, 500, 1000, 5000, 10000, 50000, 100000};
        
        for (int n : sizes) {
            if (n > maxN) break;
            
            // MergeSort
            Integer[] array1 = generateRandomArray(n);
            long start1 = System.nanoTime();
            MergeSort.sort(array1);
            long end1 = System.nanoTime();
            
            // QuickSort
            Integer[] array2 = generateRandomArray(n);
            long start2 = System.nanoTime();
            QuickSort.sort(array2);
            long end2 = System.nanoTime();
            
            System.out.printf("n=%d: MergeSort=%.3fms, QuickSort=%.3fms%n",
                n, (end1 - start1) / 1e6, (end2 - start2) / 1e6);
        }
    }

    private static Integer[] generateRandomArray(int n) {
        Random random = new Random();
        Integer[] array = new Integer[n];
        for (int i = 0; i < n; i++) {
            array[i] = random.nextInt(n * 10);
        }
        return array;
    }

    private static Point[] generateRandomPoints(int n) {
        Random random = new Random();
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            points[i] = new Point(random.nextDouble() * 1000, random.nextDouble() * 1000);
        }
        return points;
    }

    private static void writeToCSV(String filename, int n, double timeMs, 
                                 Metrics.MetricsSnapshot metrics) {
        try (FileWriter writer = new FileWriter(filename, true)) {
            writer.write(String.format("%d,%.6f,%d,%d,%d%n", 
                n, timeMs, metrics.maxRecursionDepth, metrics.comparisons, metrics.allocations));
        } catch (IOException e) {
            System.err.println("Error writing to CSV: " + e.getMessage());
        }
    }
}