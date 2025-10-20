package io;

import model.Process;
import java.io.*;
import java.util.List;

public class FileWriter {
    public static void writeOutput(String filename, List<Process> processes) throws IOException {
        // Crear directorio de salida si no existe
        File outputDir = new File("output");
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        try (PrintWriter pw = new PrintWriter(new java.io.FileWriter(filename))) {
            pw.println("# label; BT; AT; Q; Pr; WT; CT; RT; TAT");

            for (Process process : processes) {
                pw.printf("%s; %d; %d; %d; %d; %d; %d; %d; %d%n",
                        process.getLabel(),
                        process.getOriginalBurstTime(),
                        process.getArrivalTime(),
                        process.getQueue(),
                        process.getPriority(),
                        process.getWaitingTime(),
                        process.getCompletionTime(),
                        process.getResponseTime(),
                        process.getTurnaroundTime());
            }

            // Calcular promedios
            double avgWT = processes.stream().mapToInt(Process::getWaitingTime).average().orElse(0);
            double avgCT = processes.stream().mapToInt(Process::getCompletionTime).average().orElse(0);
            double avgRT = processes.stream().mapToInt(Process::getResponseTime).average().orElse(0);
            double avgTAT = processes.stream().mapToInt(Process::getTurnaroundTime).average().orElse(0);

            pw.printf("WT=%.1f; CT=%.1f; RT=%.1f; TAT=%.1f;%n", avgWT, avgCT, avgRT, avgTAT);
        }
    }
}