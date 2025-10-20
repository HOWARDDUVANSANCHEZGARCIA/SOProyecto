package model;

import scheduler.SchedulingAlgorithm;
import java.util.ArrayList;
import java.util.List;

public class Queue {
    private int queueNumber;
    private SchedulingAlgorithm algorithm;
    private List<Process> processes;
    private Process currentProcess;

    public Queue(int queueNumber, SchedulingAlgorithm algorithm) {
        this.queueNumber = queueNumber;
        this.algorithm = algorithm;
        this.processes = new ArrayList<>();
        this.currentProcess = null;
    }

    public void addProcess(Process process) {
        processes.add(process);
    }

    public Process getNextProcess() {
        currentProcess = algorithm.selectNextProcess(new ArrayList<>(processes));
        return currentProcess;
    }

    public void executeProcess(Process process, int currentTime) {
        if (process != null) {
            algorithm.executeProcess(process, currentTime);

            if (process.isFinished()) {
                processes.remove(process);
                currentProcess = null;
            }
        }
    }

    public boolean isEmpty() {
        return processes.isEmpty();
    }

    public int getQueueNumber() { return queueNumber; }
    public List<Process> getProcesses() { return processes; }
    public SchedulingAlgorithm getAlgorithm() { return algorithm; }
}