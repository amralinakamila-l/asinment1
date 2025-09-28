package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvWriter {
    public static void write(String fileName, List<AlgorithmMetrics> metrics) {
        try (FileWriter csvWriter = new FileWriter(fileName)) {

            csvWriter.append(String.join(",", AlgorithmMetrics.csvHeader())).append("\n");

            for (AlgorithmMetrics m : metrics) {
                csvWriter.append(String.join(",", m.toCsvRow())).append("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException("Error saving CSV: " + e.getMessage(), e);
        }
    }// metrics implmentatcccccc

}

