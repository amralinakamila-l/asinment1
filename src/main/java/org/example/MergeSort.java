package org.example;

public class MergeSort {
    private static final int CUTOFF = 16;
    private static int comparisons = 0;
    private static int allocations = 0;
    private static int currentDepth = 0;
    private static int maxDepth = 0;
    private static long executionTime = 0;

    public static void resetCounters() {
        comparisons = 0;
        allocations = 0;
        currentDepth = 0;
        maxDepth = 0;
        executionTime = 0;
    }

    public static int getComparisons() { return comparisons; }
    public static int getAllocations() { return allocations; }
    public static int getMaxDepth() { return maxDepth; }
    public static long getExecutionTime() { return executionTime; }

    public static void sort(int[] arr) {
        resetCounters();
        int[] buffer = new int[arr.length];
        allocations++;

        long startTime = System.nanoTime();
        mergeSort(arr, buffer, 0, arr.length - 1, 1);
        long endTime = System.nanoTime();

        executionTime = endTime - startTime;
    }

    private static void mergeSort(int[] arr, int[] buffer, int left, int right, int depth) {
        currentDepth = depth;
        maxDepth = Math.max(maxDepth, currentDepth);

        if (right - left <= CUTOFF) {
            insertionSort(arr, left, right);
            return;
        }

        int mid = (left + right) / 2;
        mergeSort(arr, buffer, left, mid, depth + 1);
        mergeSort(arr, buffer, mid + 1, right, depth + 1);

        merge(arr, buffer, left, mid, right);
    }

    private static void merge(int[] arr, int[] buffer, int left, int mid, int right) {
        for (int i = left; i <= mid; i++) {
            buffer[i] = arr[i];
        }

        int i = left, j = mid + 1, k = left;

        while (i <= mid && j <= right) {
            comparisons++;
            if (buffer[i] <= arr[j]) {
                arr[k++] = buffer[i++];
            } else {
                arr[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            arr[k++] = buffer[i++];
        }
    }

    private static void insertionSort(int[] arr, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= left) {
                comparisons++;
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
    }
}
