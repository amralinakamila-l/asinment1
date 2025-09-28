package org.example;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class AlgorithmsTest {

    @Test
    void testMergeSortCorrectness() {
        int[] arr = {5, 2, 9, 1, 5, 6};
        int[] expected = {1, 2, 5, 5, 6, 9};

        MergeSort.sort(arr);
        assertArrayEquals(expected, arr, "MergeSort: sort's incorrect ");
    }

    @Test
    void testMergeSortMetrics() {
        int[] arr = {5, 2, 9, 1, 5, 6};

        MergeSort.sort(arr);
        assertTrue(MergeSort.getComparisons() > 0);
        assertTrue(MergeSort.getAllocations() > 0);
        assertTrue(MergeSort.getMaxDepth() > 0);
        assertTrue(MergeSort.getExecutionTime() > 0);
    }

    @Test
    void testQuickSortCorrectness() {
        int[] arr = {3, 7, 8, 5, 2, 1, 9, 5, 4};
        int[] expected = {1, 2, 3, 4, 5, 5, 7, 8, 9};

        QuickSort.sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void testQuickSortMetrics() {
        int[] arr = {3, 7, 8, 5, 2, 1, 9, 5, 4};

        QuickSort.sort(arr);
        assertTrue(QuickSort.getComparisons() > 0);
        assertTrue(QuickSort.getAllocations() > 0);
        assertTrue(QuickSort.getMaxDepth() > 0);
        assertTrue(QuickSort.getExecutionTime() > 0);
    }

    @Test
    void testQuickSortAdversarialDepth() {
        int n = 1000;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = i;

        QuickSort.sort(arr);

        int maxExpectedDepth = 2 * (int)Math.floor(Math.log(n)/Math.log(2)) + 10;
        assertTrue(QuickSort.getMaxDepth() <= maxExpectedDepth,
                "QuickSort: the recursion depth is too deep");
    }

    @Test
    void testDeterministicSelectCorrectness() {
        int[] arr = {12, 3, 5, 7, 19, 26};
        int k = 3;
        int result = DeterministicSelect.select1Based(arr, k);

        assertEquals(7, result, "DeterministicSelect: incorrect result");
    }

    @Test
    void testDeterministicSelectMetrics() {
        int[] arr = {12, 3, 5, 7, 19, 26};
        int k = 3;

        DeterministicSelect.select(arr, k);

        assertTrue(DeterministicSelect.getComparisons() > 0);
        assertTrue(DeterministicSelect.getAllocations() > 0);
        assertTrue(DeterministicSelect.getMaxDepth() > 0);
        assertTrue(DeterministicSelect.getExecutionTime() > 0);
    }

    @Test
    void testDeterministicSelectRandom() {
        Random rnd = new Random();
        int n = 100;
        int[] arr = rnd.ints(n, 0, 1000).toArray();
        int k = rnd.nextInt(n);

        int expected = Arrays.stream(arr).sorted().toArray()[k];
        int result = DeterministicSelect.select(arr.clone(), k);

        assertEquals(expected, result, "DeterministicSelect: random test");
    }

    @Test
    void testClosestPairCorrectness() {
        Point[] points = {
                new Point(2, 3),
                new Point(12, 30),
                new Point(40, 50),
                new Point(5, 1),
                new Point(12, 10),
                new Point(3, 4)
        };

        double dist = ClosestPair.findClosestPair(points);
        assertEquals(Math.sqrt(2), dist, 0.001);
    }

    @Test
    void testClosestPairMetrics() {
        Point[] points = {
                new Point(2, 3),
                new Point(12, 30),
                new Point(40, 50),
                new Point(5, 1),
                new Point(12, 10),
                new Point(3, 4)
        };

        ClosestPair.findClosestPair(points);
        assertTrue(ClosestPair.getComparisons() > 0);
        assertTrue(ClosestPair.getAllocations() > 0);
        assertTrue(ClosestPair.getMaxDepth() > 0);
        assertTrue(ClosestPair.getExecutionTime() > 0);
    }

    @Test
    void testClosestPairNaiveValidation() {
        Random rnd = new Random();
        int n = 200;
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++)
            points[i] = new Point(rnd.nextDouble()*1000, rnd.nextDouble()*1000);

        double fastDist = ClosestPair.findClosestPair(points);

        double naiveDist = Double.POSITIVE_INFINITY;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                double d = Math.hypot(points[i].x - points[j].x, points[i].y - points[j].y);
                naiveDist = Math.min(naiveDist, d);
            }
        }

        assertEquals(naiveDist, fastDist, 1e-6, "ClosestPair:discrepancy with the naive method");
    }
}

