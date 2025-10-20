package scheduler.algorithms;

import scheduler.SchedulingAlgorithm;
import model.Process;
import java.util.List;
import java.util.Comparator;

public class SJF implements SchedulingAlgorithm {

    @Override
    public Process selectNextProcess(List<Process> readyQueue) {
        if (readyQueue.isEmpty()) return null;

        // Sort by remaining time (shortest first)
        readyQueue.sort(Comparator.comparingInt(Process::getRemainingTime));
        return readyQueue.get(0);
    }

    @Override
    public void executeProcess(Process process, int currentTime) {
        if (process != null) {
            if (!process.isStarted()) {
                process.setStarted(true);
                process.setResponseTime(currentTime - process.getArrivalTime());
            }
            // Execute for the full remaining time (non-preemptive)
            int executionTime = process.getRemainingTime();
            process.execute(executionTime);
        }
    }

    @Override
    public boolean isPreemptive() {
        return false;
    }

    @Override
    public int getTimeQuantum() {
        return 0;
    }
}