package unit06;

/**
 * P04 - Controlling threads: sleep(), join(), join(timeout), yield() and isAlive().
 * Real world: a website build where "deploy" must wait for "compile" and "test" to finish.
 *
 * @author sandeeprsuthar
 */
public class P04_SleepJoinYield {

    public static void main(String[] args) throws InterruptedException {
        Thread compile = new Thread(() -> step("compile", 300), "Compile");
        Thread test = new Thread(() -> step("test", 500), "Test");
        long start = System.currentTimeMillis();
        compile.start();
        test.start();

        System.out.println("main: waiting for compile and test (join)...");
        compile.join();                         // main pauses here until compile is done
        test.join();
        System.out.println("main: both done after ~" + (System.currentTimeMillis() - start) / 100 * 100 + " ms, now deploying");
        step("deploy", 100);

        System.out.println("\njoin(timeout): do not wait forever for a slow job");
        Thread slow = new Thread(() -> step("backup", 2000), "Backup");
        slow.setDaemon(true);
        slow.start();
        slow.join(300);
        System.out.println("main: gave up waiting after 300 ms, backup still alive? " + slow.isAlive());

        System.out.println("\nCountdown with sleep():");
        for (int i = 3; i >= 1; i--) {
            System.out.println("  launching in " + i + "...");
            Thread.sleep(200);
        }
        System.out.println("  launched!");

        System.out.println("\nyield(): a hint that this thread is willing to let others run (the scheduler may ignore it)");
        Thread polite = new Thread(() -> {
            for (int i = 0; i < 3; i++) Thread.yield();
            System.out.println("  polite thread finished after yielding 3 times");
        });
        polite.start();
        polite.join();
    }

    static void step(String name, long ms) {
        System.out.println("  [" + Thread.currentThread().getName() + "] " + name + " started");
        try { Thread.sleep(ms); } catch (InterruptedException e) { return; }
        System.out.println("  [" + Thread.currentThread().getName() + "] " + name + " finished");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P04_SleepJoinYield
--------------------------------------------------------------------------------
main: waiting for compile and test (join)...
  [Test] test started
  [Compile] compile started
  [Compile] compile finished
  [Test] test finished
main: both done after ~500 ms, now deploying
  [main] deploy started
  [main] deploy finished

join(timeout): do not wait forever for a slow job
  [Backup] backup started
main: gave up waiting after 300 ms, backup still alive? true

Countdown with sleep():
  launching in 3...
  launching in 2...
  launching in 1...
  launched!

yield(): a hint that this thread is willing to let others run (the scheduler may ignore it)
  polite thread finished after yielding 3 times
*/
