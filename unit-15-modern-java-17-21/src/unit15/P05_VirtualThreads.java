package unit15;

import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

/**
 * P05 - Virtual threads (Java 21): very lightweight threads managed by the JVM, not the OS.
 * You can start TEN THOUSAND of them for tasks that mostly wait (network calls, database queries).
 *   Thread.ofVirtual().start(task)
 *   Executors.newVirtualThreadPerTaskExecutor()
 * Compare with unit 6, where each platform thread is an operating-system thread.
 *
 * Note: times differ per computer.
 *
 * @author sandeeprsuthar
 */
public class P05_VirtualThreads {

    public static void main(String[] args) throws Exception {
        Thread vt = Thread.ofVirtual().name("my-virtual").start(() ->
                System.out.println("Hello from " + Thread.currentThread().getName() + ", virtual? " + Thread.currentThread().isVirtual()));
        vt.join();

        int tasks = 10_000;
        AtomicInteger done = new AtomicInteger();
        Instant start = Instant.now();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {        // one new virtual thread per task
            IntStream.range(0, tasks).forEach(i -> executor.submit(() -> {
                Thread.sleep(Duration.ofMillis(200));                            // e.g. waiting for an API reply
                done.incrementAndGet();
                return i;
            }));
        }                                                                         // close() waits for all tasks
        long ms = Duration.between(start, Instant.now()).toMillis();
        System.out.println(done.get() + " tasks that each wait 200 ms finished in under 3 seconds: " + (ms < 3000));
        System.out.println("(With a pool of 100 platform threads the same work would take about " + (tasks / 100 * 200 / 1000) + " seconds.)");
        System.out.println("Use virtual threads for waiting-heavy work, not for CPU-heavy calculations.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit15.P05_VirtualThreads
--------------------------------------------------------------------------------
Hello from my-virtual, virtual? true
10000 tasks that each wait 200 ms finished in under 3 seconds: true
(With a pool of 100 platform threads the same work would take about 20 seconds.)
Use virtual threads for waiting-heavy work, not for CPU-heavy calculations.
*/
