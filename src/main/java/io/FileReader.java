package io;

import model.Process;
import java.io.*;
import java.util.*;

public class FileReader {
    public static List<Process> readProcesses(String filename) throws IOException {
        List<Process> processes = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new java.io.FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("#") || line.isEmpty()) continue;

                // Formato: A; 6; 0; 1; 5
                String[] parts = line.split(";");

                String label = parts[0].trim();
                int burstTime = Integer.parseInt(parts[1].trim());
                int arrivalTime = Integer.parseInt(parts[2].trim());
                int queue = Integer.parseInt(parts[3].trim());
                int priority = Integer.parseInt(parts[4].trim());

                processes.add(new Process(label, burstTime, arrivalTime, queue, priority));
            }
        }

        return processes;
    }
}