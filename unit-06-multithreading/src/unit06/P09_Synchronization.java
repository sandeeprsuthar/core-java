package unit06;

/**
 * P09 - Synchronizing threads.
 * When threads update SHARED data at the same time, updates get lost (a "race condition"):
 * count++ is really three steps (read, add, write) and threads can interleave between them.
 *
 * Fixes shown:
 *   synchronized method  - one thread at a time per object
 *   synchronized block   - lock only the critical lines
 *   static synchronized  - lock on the class (for static data)
 *
 * @author sandeeprsuthar
 */
public class P09_Synchronization {

    static class UnsafeCounter {
        int count;
        void increment() { count++; }
    }

    static class SafeCounter {
        int count;
        synchronized void increment() { count++; }
    }

    static class BlockCounter {
        private final Object lock = new Object();
        int count;
        void increment() {
            // code that does not touch shared data can run in parallel here
            synchronized (lock) { count++; }
        }
    }

    static int visitors;
    static synchronized void visit() { visitors++; }      // static synchronized locks P09_Synchronization.class

    public static void main(String[] args) throws InterruptedException {
        final int threads = 4, perThread = 100_000, expected = threads * perThread;

        UnsafeCounter unsafe = new UnsafeCounter();
        runAll(threads, perThread, unsafe::increment);
        System.out.println("Unsafe counter     : " + unsafe.count + " of " + expected + (unsafe.count < expected ? "  <- updates LOST (race condition)" : "  (got lucky this time - run again)"));

        SafeCounter safe = new SafeCounter();
        runAll(threads, perThread, safe::increment);
        System.out.println("synchronized method: " + safe.count + " of " + expected);

        BlockCounter block = new BlockCounter();
        runAll(threads, perThread, block::increment);
        System.out.println("synchronized block : " + block.count + " of " + expected);

        runAll(threads, perThread, P09_Synchronization::visit);
        System.out.println("static synchronized: " + visitors + " of " + expected);

        System.out.println("\nEvery Java object has one lock (monitor). A thread must own the lock to enter synchronized code;");
        System.out.println("other threads wait in the BLOCKED state until it is released.");
    }

    static void runAll(int threads, int times, Runnable action) throws InterruptedException {
        Thread[] list = new Thread[threads];
        for (int i = 0; i < threads; i++) {
            list[i] = new Thread(() -> { for (int k = 0; k < times; k++) action.run(); });
            list[i].start();
        }
        for (Thread t : list) t.join();
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P09_Synchronization
--------------------------------------------------------------------------------
Unsafe counter     : 312002 of 400000  <- updates LOST (race condition)
synchronized method: 400000 of 400000
synchronized block : 400000 of 400000
static synchronized: 400000 of 400000

Every Java object has one lock (monitor). A thread must own the lock to enter synchronized code;
other threads wait in the BLOCKED state until it is released.
*/
