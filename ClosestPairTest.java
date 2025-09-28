// src/test/java/com/example/algorithms/ClosestPairTest.java
package com.example.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;

public class ClosestPairTest {

    @Test
    void testTwoPoints() {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 4);
        Point[] points = {p1, p2};

        ClosestPair.Pair result = ClosestPair.findClosestPair(points);
        assertEquals(5.0, result.distance, 1e-9);
        assertTrue((result.p1.equals(p1) && result.p2.equals(p2)) ||
                (result.p1.equals(p2) && result.p2.equals(p1)));
    }

    @Test
    void testThreePoints() {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(1, 1);
        Point p3 = new Point(5, 5);
        Point[] points = {p1, p2, p3};

        ClosestPair.Pair result = ClosestPair.findClosestPair(points);
        double expected = Math.sqrt(2); // distance between (0,0) and (1,1)
        assertEquals(expected, result.distance, 1e-9);
    }

    @Test
    void testHorizontalLine() {
        Point[] points = {
                new Point(0, 0),
                new Point(1, 0),
                new Point(3, 0),
                new Point(6, 0)
        };

        ClosestPair.Pair result = ClosestPair.findClosestPair(points);
        assertEquals(1.0, result.distance, 1e-9);
    }

    @Test
    void testCompareWithBruteForce() {
        Random random = new Random(42);
        for (int n = 2; n <= 2000; n *= 2) {
            Point[] points = new Point[n];
            for (int i = 0; i < n; i++) {
                points[i] = new Point(random.nextDouble() * 100, random.nextDouble() * 100);
            }

            ClosestPair.Pair fastResult = ClosestPair.findClosestPair(points);
            ClosestPair.Pair bruteResult = bruteForceClosest(points);

            assertEquals(bruteResult.distance, fastResult.distance, 1e-9,
                    String.format("Mismatch for n=%d", n));
        }
    }

    private ClosestPair.Pair bruteForceClosest(Point[] points) {
        ClosestPair.Pair closest = null;
        double minDistance = Double.MAX_VALUE;

        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                double dist = points[i].distanceTo(points[j]);
                if (dist < minDistance) {
                    minDistance = dist;
                    closest = new ClosestPair.Pair(points[i], points[j]);
                }
            }
        }

        return closest;
    }

    @Test
    void testDuplicatePoints() {
        Point p1 = new Point(1, 1);
        Point p2 = new Point(1, 1); // duplicate
        Point p3 = new Point(2, 2);
        Point[] points = {p1, p2, p3};

        ClosestPair.Pair result = ClosestPair.findClosestPair(points);
        assertEquals(0.0, result.distance, 1e-9);
    }
}