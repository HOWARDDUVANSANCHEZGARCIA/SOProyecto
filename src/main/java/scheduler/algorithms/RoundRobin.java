package scheduler.algorithms;

import scheduler.SchedulingAlgorithm;
import model.Process;
import java.util.List;

public class RoundRobin implements SchedulingAlgorithm {
    private int timeQuantum;
    private int currentQuantum;
    private Process currentProcess;

    public RoundRobin(int timeQuantum) {
        this.timeQuantum = timeQuantum;
        this.currentQuantum = 0;
        this.currentProcess = null;
    }

    @Override
    public Process selectNextProcess(List<Process> readyQueue) {
        if (readyQueue.isEmpty()) {
            currentQuantum = 0;
            currentProcess = null;
            return null;
        }

        // If quantum expired or no current process, get next process
        if (currentQuantum >= timeQuantum || currentProcess == null || !readyQueue.contains(currentProcess)) {
            if (currentProcess != null && readyQueue.contains(currentProcess)) {
                // Move current process to end of queue
                readyQueue.remove(currentProcess);
                readyQueue.add(currentProcess);
            }
            currentProcess = readyQueue.get(0);
            currentQuantum = 0;
        }

        return currentProcess;
    }

    @Override
    public void executeProcess(Process process, int currentTime) {
        if (process != null) {
            process.execute(1);
            currentQuantum++;

            if (!process.isStarted()) {
                process.setStarted(true);
                process.setResponseTime(currentTime - process.getArrivalTime());
            }
        }
    }

    @Override
    public boolean isPreemptive() {
        return true;
    }

    @Override
    public int getTimeQuantum() {
        return timeQuantum;
    }
}