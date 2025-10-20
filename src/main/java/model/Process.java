package model;

public class Process {
    private String label;
    private int burstTime;
    private int arrivalTime;
    private int queue;
    private int priority;
    private int waitingTime;
    private int completionTime;
    private int responseTime;
    private int turnaroundTime;
    private int remainingTime;
    private boolean started;
    private int originalBurstTime;

    public Process(String label, int burstTime, int arrivalTime, int queue, int priority) {
        this.label = label;
        this.burstTime = burstTime;
        this.originalBurstTime = burstTime;
        this.remainingTime = burstTime;
        this.arrivalTime = arrivalTime;
        this.queue = queue;
        this.priority = priority;
        this.started = false;
    }

    // Getters and Setters
    public String getLabel() { return label; }
    public int getBurstTime() { return burstTime; }
    public int getArrivalTime() { return arrivalTime; }
    public int getQueue() { return queue; }
    public int getPriority() { return priority; }
    public int getWaitingTime() { return waitingTime; }
    public void setWaitingTime(int waitingTime) { this.waitingTime = waitingTime; }
    public int getCompletionTime() { return completionTime; }
    public void setCompletionTime(int completionTime) { this.completionTime = completionTime; }
    public int getResponseTime() { return responseTime; }
    public void setResponseTime(int responseTime) { this.responseTime = responseTime; }
    public int getTurnaroundTime() { return turnaroundTime; }
    public void setTurnaroundTime(int turnaroundTime) { this.turnaroundTime = turnaroundTime; }
    public int getRemainingTime() { return remainingTime; }
    public void setRemainingTime(int remainingTime) { this.remainingTime = remainingTime; }
    public boolean isStarted() { return started; }
    public void setStarted(boolean started) { this.started = started; }
    public int getOriginalBurstTime() { return originalBurstTime; }

    public void execute(int time) {
        if (!started) {
            started = true;
        }
        remainingTime -= time;
    }

    public boolean isFinished() {
        return remainingTime <= 0;
    }
}