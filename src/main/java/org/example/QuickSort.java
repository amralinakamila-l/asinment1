package org.example;

public class QuickSort {
    private static int comparisons = 0;
    private static int allocations = 0;
    private static int maxDepth = 0;
    private static long executionTime = 0;

    public static void resetCounters() {
        comparisons = 0;
        allocations = 0;
        maxDepth = 0;
        executionTime = 0;
    }

    public static int getComparisons() { return comparisons; }
    public static int getAllocations() { return allocations; }
    public static int getMaxDepth() { return maxDepth; }
    public static long getExecutionTime() { return executionTime; }

    public static void sort(int[] arr) {
        resetCounters();
        long start = System.nanoTime();
        quickSort(arr, 0, arr.length - 1, 1);
        long end = System.nanoTime();
        executionTime = end - start;
    }

    private static void quickSort(int[] arr, int low, int high, int depth) {
        if (low < high) {
            maxDepth = Math.max(maxDepth, depth);
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1, depth + 1);
            quickSort(arr, pi + 1, high, depth + 1);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            comparisons++;
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        allocations++;
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
