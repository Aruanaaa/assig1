package com.example.algorithms;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    public static class Pair {
        public final Point p1;
        public final Point p2;
        public final double distance;

        public Pair(Point p1, Point p2) {
            this.p1 = p1;
            this.p2 = p2;
            this.distance = p1.distanceTo(p2);
        }

        @Override
        public String toString() {
            return String.format("Pair: %s - %s, Distance: %.6f", p1, p2, distance);
        }
    }

    public static Pair findClosestPair(Point[] points) {
        Metrics.reset();
        if (points == null || points.length < 2) {
            throw new IllegalArgumentException("At least 2 points required");
        }

        Point[] pointsByX = Arrays.copyOf(points, points.length);
        Metrics.recordAllocation();
        Arrays.sort(pointsByX, Comparator.naturalOrder());

        return findClosestPairRecursive(pointsByX, 0, pointsByX.length - 1);
    }

    private static Pair findClosestPairRecursive(Point[] pointsByX, int left, int right) {
        Metrics.enterRecursion();
        try {
            int n = right - left + 1;
            
            // Base cases
            if (n <= 3) {
                return bruteForceClosest(pointsByX, left, right);
            }

            int mid = left + (right - left) / 2;
            Point midPoint = pointsByX[mid];

            // Recursively find closest pairs in left and right halves
            Pair leftClosest = findClosestPairRecursive(pointsByX, left, mid);
            Pair rightClosest = findClosestPairRecursive(pointsByX, mid + 1, right);

            // Find the minimum distance from both halves
            Pair minPair = (leftClosest.distance < rightClosest.distance) ? leftClosest : rightClosest;
            double minDistance = minPair.distance;

            // Check points in the strip
            Pair stripClosest = findClosestInStrip(pointsByX, left, right, midPoint, minDistance);
            if (stripClosest != null && stripClosest.distance < minDistance) {
                return stripClosest;
            }

            return minPair;
        } finally {
            Metrics.exitRecursion();
        }
    }

    private static Pair findClosestInStrip(Point[] pointsByX, int left, int right, 
                                         Point midPoint, double minDistance) {
        // Collect points within strip
        Point[] strip = new Point[right - left + 1];
        Metrics.recordAllocation();
        int stripSize = 0;

        for (int i = left; i <= right; i++) {
            if (Math.abs(pointsByX[i].x - midPoint.x) < minDistance) {
                strip[stripSize++] = pointsByX[i];
            }
        }

        if (stripSize < 2) return null;

        // Sort strip by y-coordinate
        Arrays.sort(strip, 0, stripSize, Comparator.comparingDouble(p -> p.y));

        // Check only next 7 points for each point
        Pair closestInStrip = null;
        double closestDistance = minDistance;

        for (int i = 0; i < stripSize; i++) {
            for (int j = i + 1; j < stripSize && (strip[j].y - strip[i].y) < closestDistance; j++) {
                double dist = strip[i].distanceTo(strip[j]);
                if (dist < closestDistance) {
                    closestDistance = dist;
                    closestInStrip = new Pair(strip[i], strip[j]);
                }
                // We check up to 7 neighbors as per the classic algorithm
                if (j - i >= 7) break;
            }
        }

        return closestInStrip;
    }

    private static Pair bruteForceClosest(Point[] points, int left, int right) {
        Pair closest = null;
        double minDistance = Double.MAX_VALUE;

        for (int i = left; i <= right; i++) {
            for (int j = i + 1; j <= right; j++) {
                double dist = points[i].distanceTo(points[j]);
                if (dist < minDistance) {
                    minDistance = dist;
                    closest = new Pair(points[i], points[j]);
                }
            }
        }

        return closest;
    }

    public static Metrics.MetricsSnapshot getMetrics() {
        return Metrics.snapshot();
    }
}