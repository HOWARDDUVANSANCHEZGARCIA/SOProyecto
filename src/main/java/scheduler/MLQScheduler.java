package scheduler;

import model.Process;
import model.Queue;
import java.util.*;

public class MLQScheduler {
    private List<Queue> queues;
    private int currentTime;
    private List<Process> completedProcesses;

    public MLQScheduler() {
        this.queues = new ArrayList<>();
        this.currentTime = 0;
        this.completedProcesses = new ArrayList<>();
    }

    public void addQueue(Queue queue) {
        queues.add(queue);
        // Ordenar por número de cola (menor número = mayor prioridad)
        queues.sort(Comparator.comparingInt(Queue::getQueueNumber));
    }

    public void schedule(List<Process> allProcesses) {
        List<Process> pendingProcesses = new ArrayList<>(allProcesses);

        while (!pendingProcesses.isEmpty() || !allQueuesEmpty()) {
            // Agregar procesos que han llegado
            addArrivedProcesses(pendingProcesses, currentTime);

            // Ejecutar proceso de la cola de mayor prioridad
            boolean executed = false;
            for (Queue queue : queues) {
                if (!queue.isEmpty()) {
                    Process process = queue.getNextProcess();
                    if (process != null) {
                        queue.executeProcess(process, currentTime);

                        if (process.isFinished()) {
                            process.setCompletionTime(currentTime + 1);
                            calculateProcessMetrics(process);
                            completedProcesses.add(process);
                        }
                        executed = true;
                        break;
                    }
                }
            }

            currentTime++;

            // Actualizar tiempos de espera
            updateWaitingTimes();

            // Remover procesos completados
            pendingProcesses.removeIf(Process::isFinished);
        }
    }

    private void addArrivedProcesses(List<Process> pendingProcesses, int currentTime) {
        Iterator<Process> iterator = pendingProcesses.iterator();
        while (iterator.hasNext()) {
            Process process = iterator.next();
            if (process.getArrivalTime() <= currentTime) {
                for (Queue queue : queues) {
                    if (queue.getQueueNumber() == process.getQueue()) {
                        queue.addProcess(process);
                        iterator.remove();
                        break;
                    }
                }
            }
        }
    }

    private void updateWaitingTimes() {
        for (Queue queue : queues) {
            for (Process process : queue.getProcesses()) {
                if (!process.isFinished() && process.isStarted()) {
                    process.setWaitingTime(process.getWaitingTime() + 1);
                }
            }
        }
    }

    private boolean allQueuesEmpty() {
        return queues.stream().allMatch(Queue::isEmpty);
    }

    private void calculateProcessMetrics(Process process) {
        int turnaround = process.getCompletionTime() - process.getArrivalTime();
        process.setTurnaroundTime(turnaround);
    }

    public List<Process> getCompletedProcesses() {
        return completedProcesses;
    }
}