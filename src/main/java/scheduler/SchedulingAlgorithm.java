package scheduler;

import model.Process;
import java.util.List;

public interface SchedulingAlgorithm {
    Process selectNextProcess(List<Process> readyQueue);
    void executeProcess(Process process, int currentTime);
    boolean isPreemptive();
    int getTimeQuantum();
}