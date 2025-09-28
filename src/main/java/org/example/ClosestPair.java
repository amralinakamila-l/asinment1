package org.example;

import java.util.*;

public class ClosestPair {
    private static long comparisons = 0;
    private static long allocations = 0;
    private static int recursionDepth = 0;
    private static int maxDepth = 0;
    private static long executionTime = 0;

    public static void resetMetrics() {
        comparisons = 0;
        allocations = 0;
        recursionDepth = 0;
        maxDepth = 0;
        executionTime = 0;
    }

    public static long getComparisons() { return comparisons; }
    public static long getAllocations() { return allocations; }
    public static int getMaxDepth() { return maxDepth; }
    public static long getExecutionTime() { return executionTime; }

    private static double dist(Point p1, Point p2) {
        comparisons++;
        return Math.hypot(p1.x - p2.x, p1.y - p2.y);
    }

    public static double findClosestPair(Point[] points) {
        resetMetrics();

        Point[] px = points.clone();
        Arrays.sort(px, Comparator.comparingDouble(a -> a.x));

        Point[] py = points.clone();
        Arrays.sort(py, Comparator.comparingDouble(a -> a.y));

        long startTime = System.nanoTime();
        double result = closestUtil(px, py, 1);
        long endTime = System.nanoTime();

        executionTime = endTime - startTime;
        return result;
    }

    private static double closestUtil(Point[] px, Point[] py, int depth) {
        recursionDepth = depth;
        if (depth > maxDepth) maxDepth = depth;

        int n = px.length;
        if (n <= 3) {
            double minDist = Double.POSITIVE_INFINITY;
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    minDist = Math.min(minDist, dist(px[i], px[j]));
                }
            }
            return minDist;
        }

        int mid = n / 2;
        Point midPoint = px[mid];

        Point[] pyl = Arrays.stream(py).filter(p -> p.x <= midPoint.x).toArray(Point[]::new);
        allocations++;
        Point[] pyr = Arrays.stream(py).filter(p -> p.x > midPoint.x).toArray(Point[]::new);
        allocations++;

        double dl = closestUtil(Arrays.copyOfRange(px, 0, mid), pyl, depth + 1);
        allocations++;
        double dr = closestUtil(Arrays.copyOfRange(px, mid, n), pyr, depth + 1);
        allocations++;

        double d = Math.min(dl, dr);

        List<Point> strip = new ArrayList<>();
        for (Point p : py) {
            if (Math.abs(p.x - midPoint.x) < d) {
                strip.add(p);
            }
        }
        allocations++;

        for (int i = 0; i < strip.size(); i++) {
            for (int j = i + 1; j < strip.size() && j <= i + 7; j++) {
                d = Math.min(d, dist(strip.get(i), strip.get(j)));
            }
        }

        return d;
    }
}





