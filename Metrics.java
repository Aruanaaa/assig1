package com.example.algorithms;

import java.util.concurrent.atomic.AtomicInteger;

public class Metrics {
    private static final ThreadLocal<AtomicInteger> recursionDepth = 
        ThreadLocal.withInitial(() -> new AtomicInteger(0));
    private static final ThreadLocal<AtomicInteger> comparisonCount = 
        ThreadLocal.withInitial(() -> new AtomicInteger(0));
    private static final ThreadLocal<AtomicInteger> allocationCount = 
        ThreadLocal.withInitial(() -> new AtomicInteger(0));
    private static final ThreadLocal<Integer> maxDepth = 
        ThreadLocal.withInitial(() -> 0);

    public static void reset() {
        recursionDepth.get().set(0);
        comparisonCount.get().set(0);
        allocationCount.get().set(0);
        maxDepth.set(0);
    }

    public static void enterRecursion() {
        int currentDepth = recursionDepth.get().incrementAndGet();
        if (currentDepth > maxDepth.get()) {
            maxDepth.set(currentDepth);
        }
    }

    public static void exitRecursion() {
        recursionDepth.get().decrementAndGet();
    }

    public static void recordComparison() {
        comparisonCount.get().incrementAndGet();
    }

    public static void recordAllocation() {
        allocationCount.get().incrementAndGet();
    }

    public static int getMaxRecursionDepth() {
        return maxDepth.get();
    }

    public static int getComparisonCount() {
        return comparisonCount.get().get();
    }

    public static int getAllocationCount() {
        return allocationCount.get().get();
    }

    public static MetricsSnapshot snapshot() {
        return new MetricsSnapshot(
            getMaxRecursionDepth(),
            getComparisonCount(),
            getAllocationCount()
        );
    }

    public static class MetricsSnapshot {
        public final int maxRecursionDepth;
        public final int comparisons;
        public final int allocations;

        public MetricsSnapshot(int maxRecursionDepth, int comparisons, int allocations) {
            this.maxRecursionDepth = maxRecursionDepth;
            this.comparisons = comparisons;
            this.allocations = allocations;
        }

        @Override
        public String toString() {
            return String.format("Depth: %d, Comparisons: %d, Allocations: %d",
                maxRecursionDepth, comparisons, allocations);
        }
    }
}