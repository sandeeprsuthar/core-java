package unit06;

/**
 * P05 - Thread priorities: MIN_PRIORITY (1), NORM_PRIORITY (5, default), MAX_PRIORITY (10).
 * Priority is only a HINT to the operating system's scheduler: on a multi-core computer all threads
 * may get CPU time anyway, so results vary. Never write code that depends on priority for correctness.
 *
 * Note: the counts below change on every run and computer.
 *
 * @author sandeeprsuthar
 */
public class P05_ThreadPriorities {

    static volatile boolean running = true;

    static class Worker extends Thread {
        long count;
        Worker(String name, int priority) { super(name); setPriority(priority); }
        @Override public void run() { while (running) count++; }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("MIN=" + Thread.MIN_PRIORITY + " NORM=" + Thread.NORM_PRIORITY + " MAX=" + Thread.MAX_PRIORITY);
        System.out.println("main priority: " + Thread.currentThread().getPriority());

        Thread child = new Thread(() -> { });
        System.out.println("A new thread inherits its creator's priority: " + child.getPriority());

        Worker low = new Worker("Low", Thread.MIN_PRIORITY);
        Worker high = new Worker("High", Thread.MAX_PRIORITY);
        low.start(); high.start();
        Thread.sleep(500);
        running = false;
        low.join(); high.join();
        System.out.println("Loop counts in 0.5 s -> High(10): " + (high.count > 0) + ", Low(1): " + (low.count > 0)
                + "  (both ran; the ratio depends on the OS and number of cores)");

        try {
            low.setPriority(11);
        } catch (IllegalArgumentException e) {
            System.out.println("setPriority(11) -> IllegalArgumentException (valid range is 1-10)");
        }
        System.out.println("Typical use: MAX for user-interface/alarm threads, MIN for background clean-up.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P05_ThreadPriorities
--------------------------------------------------------------------------------
MIN=1 NORM=5 MAX=10
main priority: 5
A new thread inherits its creator's priority: 5
Loop counts in 0.5 s -> High(10): true, Low(1): true  (both ran; the ratio depends on the OS and number of cores)
setPriority(11) -> IllegalArgumentException (valid range is 1-10)
Typical use: MAX for user-interface/alarm threads, MIN for background clean-up.
*/
