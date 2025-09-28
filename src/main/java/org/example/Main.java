package org.example;

import org.knowm.xchart.*;
import org.knowm.xchart.style.markers.SeriesMarkers;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        String csvFile = "result.csv";
        List<AlgorithmMetrics> metricsList = new ArrayList<>();
        int[] sizes = {100, 500, 1000, 5000, 10000};
        Random random = new Random();

        for (int n : sizes) {
            System.out.println("Running algorithms for n = " + n);

            int[] arrMS = random.ints(n, 0, 100000).toArray();
            MergeSort.sort(arrMS);
            metricsList.add(new AlgorithmMetrics(
                    "MergeSort_" + n,
                    MergeSort.getComparisons(),
                    MergeSort.getAllocations(),
                    MergeSort.getMaxDepth(),
                    MergeSort.getExecutionTime()
            ));

            int[] arrQS = random.ints(n, 0, 100000).toArray();
            QuickSort.sort(arrQS);
            metricsList.add(new AlgorithmMetrics(
                    "QuickSort_" + n,
                    QuickSort.getComparisons(),
                    QuickSort.getAllocations(),
                    QuickSort.getMaxDepth(),
                    QuickSort.getExecutionTime()
            ));

            int[] arrDS = random.ints(n, 0, 100000).toArray();
            int k = n / 2;
            DeterministicSelect.select(arrDS, k);
            metricsList.add(new AlgorithmMetrics(
                    "DeterministicSelect_" + n,
                    DeterministicSelect.getComparisons(),
                    DeterministicSelect.getAllocations(),
                    DeterministicSelect.getMaxDepth(),
                    DeterministicSelect.getExecutionTime()
            ));

            Point[] points = new Point[n];
            for (int i = 0; i < n; i++) {
                points[i] = new Point(random.nextDouble() * 1000, random.nextDouble() * 1000);
            }
            ClosestPair.findClosestPair(points);
            metricsList.add(new AlgorithmMetrics(
                    "ClosestPair_" + n,
                    ClosestPair.getComparisons(),
                    ClosestPair.getAllocations(),
                    ClosestPair.getMaxDepth(),
                    ClosestPair.getExecutionTime()
            ));
        }

        CsvWriter.write(csvFile, metricsList);
        System.out.println("CSV generated: " + csvFile);

        Map<String, List<Double>> comparisonsMap = new LinkedHashMap<>();
        Map<String, List<Double>> allocationsMap = new LinkedHashMap<>();
        Map<String, List<Double>> depthMap = new LinkedHashMap<>();
        Map<String, List<Double>> timeMap = new LinkedHashMap<>();

        String[] algos = {"MergeSort", "QuickSort", "DeterministicSelect", "ClosestPair"};
        for (String algo : algos) {
            comparisonsMap.put(algo, new ArrayList<>());
            allocationsMap.put(algo, new ArrayList<>());
            depthMap.put(algo, new ArrayList<>());
            timeMap.put(algo, new ArrayList<>());
        }

        for (AlgorithmMetrics m : metricsList) {
            String name = m.getAlgorithm().split("_")[0];
            double nValue = Double.parseDouble(m.getAlgorithm().split("_")[1]);
            comparisonsMap.get(name).add((double) m.getComparisons());
            allocationsMap.get(name).add((double) m.getAllocations());
            depthMap.get(name).add((double) m.getMaxDepth());
            timeMap.get(name).add((double) m.getTimeNs());
        }

        XYChart chartComparisons = new XYChartBuilder().width(600).height(400).title("Comparisons").xAxisTitle("n").yAxisTitle("Comparisons").build();
        XYChart chartAllocations = new XYChartBuilder().width(600).height(400).title("Allocations").xAxisTitle("n").yAxisTitle("Allocations").build();
        XYChart chartDepth = new XYChartBuilder().width(600).height(400).title("MaxDepth").xAxisTitle("n").yAxisTitle("Depth").build();
        XYChart chartTime = new XYChartBuilder().width(600).height(400).title("Execution Time (ns)").xAxisTitle("n").yAxisTitle("Time (ns)").build();

        for (String algo : algos) {
            double[] x = Arrays.stream(sizes).asDoubleStream().toArray();
            double[] yComparisons = comparisonsMap.get(algo).stream().mapToDouble(Double::doubleValue).toArray();
            double[] yAllocations = allocationsMap.get(algo).stream().mapToDouble(Double::doubleValue).toArray();
            double[] yDepth = depthMap.get(algo).stream().mapToDouble(Double::doubleValue).toArray();
            double[] yTime = timeMap.get(algo).stream().mapToDouble(Double::doubleValue).toArray();

            chartComparisons.addSeries(algo, x, yComparisons).setMarker(SeriesMarkers.CIRCLE);
            chartAllocations.addSeries(algo, x, yAllocations).setMarker(SeriesMarkers.CIRCLE);
            chartDepth.addSeries(algo, x, yDepth).setMarker(SeriesMarkers.CIRCLE);
            chartTime.addSeries(algo, x, yTime).setMarker(SeriesMarkers.CIRCLE);
        }

        new SwingWrapper<>(chartComparisons).displayChart();
        new SwingWrapper<>(chartAllocations).displayChart();
        new SwingWrapper<>(chartDepth).displayChart();
        new SwingWrapper<>(chartTime).displayChart();

        try {
            BitmapEncoder.saveBitmap(chartComparisons, "Comparisons.png", BitmapEncoder.BitmapFormat.PNG);
            BitmapEncoder.saveBitmap(chartAllocations, "Allocations.png", BitmapEncoder.BitmapFormat.PNG);
            BitmapEncoder.saveBitmap(chartDepth, "Depth.png", BitmapEncoder.BitmapFormat.PNG);
            BitmapEncoder.saveBitmap(chartTime, "Time.png", BitmapEncoder.BitmapFormat.PNG);
            System.out.println("Charts saved as PNG files.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
