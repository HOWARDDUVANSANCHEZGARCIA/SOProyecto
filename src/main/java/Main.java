import model.Process;
import model.Queue;
import scheduler.MLQScheduler;
import scheduler.algorithms.RoundRobin;
import scheduler.algorithms.SJF;
import io.FileReader;
import io.FileWriter;
import java.util.List;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        // Procesar todos los archivos .txt en la carpeta input
        File inputFolder = new File("input");
        File[] inputFiles = inputFolder.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));

        if (inputFiles == null || inputFiles.length == 0) {
            System.out.println("No se encontraron archivos .txt en la carpeta input/");
            return;
        }

        for (File inputFile : inputFiles) {
            try {
                processFile(inputFile.getName());
            } catch (Exception e) {
                System.err.println("Error procesando " + inputFile.getName() + ": " + e.getMessage());
            }
        }
    }

    private static void processFile(String filename) throws Exception {
        System.out.println("\n=== Procesando: " + filename + " ===");

        // Leer procesos
        List<Process> processes = FileReader.readProcesses("input/" + filename);
        System.out.println("Procesos leídos: " + processes.size());

        // Configurar esquema
        MLQScheduler scheduler = setupScheme1();

        // Ejecutar
        scheduler.schedule(processes);

        // Generar nombre de archivo de salida
        String outputFilename = filename.replace(".txt", "_output.txt");

        // Escribir resultados
        FileWriter.writeOutput("output/" + outputFilename, scheduler.getCompletedProcesses());

        // Mostrar en consola
        printResults(scheduler, filename);
    }

    private static MLQScheduler setupScheme1() {
        MLQScheduler scheduler = new MLQScheduler();
        scheduler.addQueue(new Queue(1, new RoundRobin(1)));
        scheduler.addQueue(new Queue(2, new RoundRobin(3)));
        scheduler.addQueue(new Queue(3, new SJF()));
        return scheduler;
    }

    private static void printResults(MLQScheduler scheduler, String filename) {
        System.out.println("=== RESULTADOS - " + filename + " ===");
        System.out.println("# label; BT; AT; Q; Pr; WT; CT; RT; TAT");
        for (Process p : scheduler.getCompletedProcesses()) {
            System.out.printf("%s; %d; %d; %d; %d; %d; %d; %d; %d%n",
                    p.getLabel(), p.getOriginalBurstTime(), p.getArrivalTime(),
                    p.getQueue(), p.getPriority(), p.getWaitingTime(),
                    p.getCompletionTime(), p.getResponseTime(), p.getTurnaroundTime());
        }

        // Calcular y mostrar promedios
        double avgWT = scheduler.getCompletedProcesses().stream().mapToInt(Process::getWaitingTime).average().orElse(0);
        double avgCT = scheduler.getCompletedProcesses().stream().mapToInt(Process::getCompletionTime).average().orElse(0);
        double avgRT = scheduler.getCompletedProcesses().stream().mapToInt(Process::getResponseTime).average().orElse(0);
        double avgTAT = scheduler.getCompletedProcesses().stream().mapToInt(Process::getTurnaroundTime).average().orElse(0);

        System.out.printf("PROMEDIOS - WT=%.1f; CT=%.1f; RT=%.1f; TAT=%.1f%n", avgWT, avgCT, avgRT, avgTAT);
    }
}