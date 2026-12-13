package unit06;

/**
 * P01 - Multitasking vs multithreading, and the main thread.
 *   Multitasking (process-based) : several programs at once (browser + music player); each has its own memory
 *   Multithreading (thread-based): several paths of execution INSIDE one program, sharing its memory
 *
 * Here two jobs take ~1 second each. Run one after the other they take ~2 s; as two threads ~1 s.
 *
 * @author sandeeprsuthar
 */
public class P01_MultitaskingVsMultithreading {

    public static void main(String[] args) throws InterruptedException {
        Thread main = Thread.currentThread();
        System.out.println("Every program starts with one thread: name=" + main.getName() + ", priority=" + main.getPriority()
                + ", alive=" + main.isAlive());
        main.setName("MainController");
        System.out.println("Renamed to: " + Thread.currentThread().getName());
        System.out.println("CPU cores available on this computer: " + Runtime.getRuntime().availableProcessors() + " (differs per machine)");

        long t0 = System.currentTimeMillis();
        download("report.pdf");
        download("photo.jpg");
        long sequential = System.currentTimeMillis() - t0;

        t0 = System.currentTimeMillis();
        Thread a = new Thread(() -> download("report.pdf"));
        Thread b = new Thread(() -> download("photo.jpg"));
        a.start(); b.start();
        a.join(); b.join();                       // wait for both to finish
        long parallel = System.currentTimeMillis() - t0;

        System.out.println("\nSequential took about " + round(sequential) + " ms, two threads took about " + round(parallel) + " ms");
        System.out.println("Threads are faster here because the jobs WAIT (like network I/O) and can wait together.");
    }

    static void download(String file) {
        try {
            Thread.sleep(1000);                    // simulates waiting for the network
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static long round(long ms) { return Math.round(ms / 500.0) * 500; }   // round to nearest 500 ms so output is stable
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P01_MultitaskingVsMultithreading
--------------------------------------------------------------------------------
Every program starts with one thread: name=main, priority=5, alive=true
Renamed to: MainController
CPU cores available on this computer: 2 (differs per machine)

Sequential took about 2000 ms, two threads took about 1000 ms
Threads are faster here because the jobs WAIT (like network I/O) and can wait together.
*/
