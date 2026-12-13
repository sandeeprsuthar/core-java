package unit06;

/**
 * P03 - Thread life cycle and thread states (Thread.State).
 *
 *   NEW --start()--> RUNNABLE --(lock busy)--> BLOCKED
 *                       |   \--wait()/join()--> WAITING
 *                       |    \--sleep(ms)/wait(ms)--> TIMED_WAITING
 *                       +--run() ends--> TERMINATED
 *
 * Each state below is produced on purpose and read with getState().
 *
 * @author sandeeprsuthar
 */
public class P03_ThreadLifeCycle {

    static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread sleeper = new Thread(() -> sleep(500), "Sleeper");
        System.out.println("After new Thread(...)       : " + sleeper.getState());
        sleeper.start();
        System.out.println("Right after start()         : " + sleeper.getState() + " (or about to sleep)");
        sleep(100);
        System.out.println("While inside sleep(500)     : " + sleeper.getState());

        Thread waiter = new Thread(() -> {
            synchronized (lock) {
                try { lock.wait(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        }, "Waiter");
        waiter.start();
        sleep(100);
        System.out.println("While inside wait()         : " + waiter.getState());

        Thread blocked;
        synchronized (lock) {                               // main holds the lock...
            blocked = new Thread(() -> { synchronized (lock) { sleep(10); } }, "Blocked");
            blocked.start();
            sleep(100);
            System.out.println("Waiting to enter synchronized: " + blocked.getState());
            lock.notifyAll();                               // wake the waiter (it needs the lock too)
        }

        sleeper.join(); waiter.join(); blocked.join();
        System.out.println("After run() has finished    : " + sleeper.getState());
        System.out.println("isAlive() after finishing   : " + sleeper.isAlive());

        System.out.println("\nAll states: ");
        for (Thread.State s : Thread.State.values()) System.out.print(s + " ");
        System.out.println();
    }

    static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P03_ThreadLifeCycle
--------------------------------------------------------------------------------
After new Thread(...)       : NEW
Right after start()         : RUNNABLE (or about to sleep)
While inside sleep(500)     : TIMED_WAITING
While inside wait()         : WAITING
Waiting to enter synchronized: BLOCKED
After run() has finished    : TERMINATED
isAlive() after finishing   : false

All states: 
NEW RUNNABLE BLOCKED WAITING TIMED_WAITING TERMINATED
*/
