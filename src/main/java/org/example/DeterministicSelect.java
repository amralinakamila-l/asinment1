package org.example;

import java.util.Arrays;

public class DeterministicSelect {
    private static int comparisons = 0;
    private static int allocations = 0;
    private static int recursionDepth = 0;
    private static int maxDepth = 0;
    private static long executionTime = 0;

    public static void resetCounters() {
        comparisons = 0;
        allocations = 0;
        recursionDepth = 0;
        maxDepth = 0;
        executionTime = 0;
    }

    public static int getComparisons() { return comparisons; }
    public static int getAllocations() { return allocations; }
    public static int getMaxDepth() { return maxDepth; }
    public static long getExecutionTime() { return executionTime; }

    public static int select(int[] arr, int k) {
        if (k < 0 || k >= arr.length) throw new IllegalArgumentException();
        resetCounters();
        long startTime = System.nanoTime();
        int result = selectHelper(arr, 0, arr.length - 1, k, 1);
        long endTime = System.nanoTime();
        executionTime = endTime - startTime;
        return result;
    }

    public static int select1Based(int[] arr, int k) {
        return select(arr, k - 1);
    }

    private static int selectHelper(int[] arr, int left, int right, int k, int depth) {
        recursionDepth = depth;
        maxDepth = Math.max(maxDepth, recursionDepth);

        if (left == right) return arr[left];

        int pivot = medianOfMedians(arr, left, right);
        int pivotIndex = partition(arr, left, right, pivot);

        int leftLength = pivotIndex - left + 1;
        if (k < leftLength) {
            return selectHelper(arr, left, pivotIndex, k, depth + 1);
        } else {
            return selectHelper(arr, pivotIndex + 1, right, k - leftLength, depth + 1);
        }
    }

    private static int medianOfMedians(int[] arr, int left, int right) {
        int n = right - left + 1;
        if (n < 5) {
            Arrays.sort(arr, left, right + 1);
            return arr[left + n / 2];
        }

        int numMedians = (int) Math.ceil((double) n / 5);
        int[] medians = new int[numMedians];
        allocations++;

        for (int i = 0; i < numMedians; i++) {
            int subLeft = left + i * 5;
            int subRight = Math.min(subLeft + 4, right);
            Arrays.sort(arr, subLeft, subRight + 1);
            medians[i] = arr[subLeft + (subRight - subLeft) / 2];
        }

        return medianOfMedians(medians, 0, numMedians - 1);
    }

    private static int partition(int[] arr, int left, int right, int pivot) {
        int l = left, r = right;
        while (l <= r) {
            while (arr[l] < pivot) { comparisons++; l++; }
            while (arr[r] > pivot) { comparisons++; r--; }
            if (l <= r) {
                swap(arr, l, r);
                l++; r--;
            }
        }
        return r;
    }

    private static void swap(int[] arr, int i, int j) {
        allocations++;
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}

