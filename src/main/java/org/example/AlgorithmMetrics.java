package org.example;

public class AlgorithmMetrics {
    private final String algorithm;
    private final long comparisons;
    private final long allocations;
    private final int maxDepth;
    private final long timeNs;

    public AlgorithmMetrics(String algorithm, long comparisons, long allocations, int maxDepth, long timeNs) {
        this.algorithm = algorithm;
        this.comparisons = comparisons;
        this.allocations = allocations;
        this.maxDepth = maxDepth;
        this.timeNs = timeNs;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getAllocations() {
        return allocations;
    }

    public int getMaxDepth() {
        return maxDepth;
    }

    public long getTimeNs() {
        return timeNs;
    }

    public static String[] csvHeader() {
        return new String[]{"Algorithm", "Comparisons", "Allocations", "MaxDepth", "ExecutionTime(ns)"};
    }

    public String[] toCsvRow() {
        return new String[]{
                algorithm,
                String.valueOf(comparisons),
                String.valueOf(allocations),
                String.valueOf(maxDepth),
                String.valueOf(timeNs)
        };
    }

}


