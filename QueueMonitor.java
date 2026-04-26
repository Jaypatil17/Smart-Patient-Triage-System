package hospital.triage;

import java.util.PriorityQueue;

public class QueueMonitor extends Thread {
    private final PriorityQueue<Patient> queue;
    private volatile boolean running = true;

    public QueueMonitor(PriorityQueue<Patient> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (running) {
            synchronized (queue) {
                if (!queue.isEmpty()) {
                    System.out.println("\n[Queue Monitor] Current waiting patients: " + queue.size());
                    Patient top = queue.peek();
                    System.out.println("[Queue Monitor] Highest Priority: " + top.getName() + " - " + top.getTriageLevel());
                }
            }
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                running = false;
                Thread.currentThread().interrupt();
            }
        }
    }

    public void shutdown() {
        running = false;
    }
}
