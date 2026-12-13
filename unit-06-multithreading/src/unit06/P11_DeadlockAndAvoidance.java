package unit06;

/**
 * P11 - Deadlock and how to avoid it.
 * Deadlock: thread 1 holds lock A and waits for B, while thread 2 holds B and waits for A - both wait forever.
 * Demo: two bank transfers in opposite directions. The deadlocked threads are daemons and are detected
 * with a timeout, so this program still finishes. The fix: always take locks in the SAME order.
 *
 * @author sandeeprsuthar
 */
public class P11_DeadlockAndAvoidance {

    static class Account {
        final int id; int balance;
        Account(int id, int balance) { this.id = id; this.balance = balance; }
    }

    /** Dangerous: locks 'from' first, then 'to'. */
    static void transferUnsafe(Account from, Account to, int amount) {
        synchronized (from) {
            pause(100);                                       // makes the deadlock very likely
            synchronized (to) {
                from.balance -= amount; to.balance += amount;
            }
        }
    }

    /** Safe: always lock the account with the smaller id first, whatever the direction. */
    static void transferSafe(Account from, Account to, int amount) {
        Account first = from.id < to.id ? from : to;
        Account second = from.id < to.id ? to : from;
        synchronized (first) {
            pause(100);
            synchronized (second) {
                from.balance -= amount; to.balance += amount;
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Account a = new Account(1, 1000), b = new Account(2, 1000);

        System.out.println("1) Unsafe lock order:");
        Thread t1 = new Thread(() -> transferUnsafe(a, b, 100), "A->B");
        Thread t2 = new Thread(() -> transferUnsafe(b, a, 200), "B->A");
        t1.setDaemon(true); t2.setDaemon(true);
        t1.start(); t2.start();
        t1.join(1000); t2.join(1000);
        if (t1.isAlive() && t2.isAlive()) {
            System.out.println("  DEADLOCK: both threads are " + t1.getState() + " after 1 s, each waiting for the other's lock");
        } else {
            System.out.println("  finished (no deadlock this time)");
        }

        System.out.println("2) Consistent lock order:");
        Account c = new Account(3, 1000), d = new Account(4, 1000);
        Thread t3 = new Thread(() -> transferSafe(c, d, 100));
        Thread t4 = new Thread(() -> transferSafe(d, c, 200));
        t3.start(); t4.start();
        t3.join(); t4.join();
        System.out.println("  both transfers finished: account3 = " + c.balance + ", account4 = " + d.balance);

        System.out.println("\nWays to avoid deadlock: same lock order, hold locks briefly, use tryLock with timeout (java.util.concurrent.locks).");
    }

    static void pause(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P11_DeadlockAndAvoidance
--------------------------------------------------------------------------------
1) Unsafe lock order:
  DEADLOCK: both threads are BLOCKED after 1 s, each waiting for the other's lock
2) Consistent lock order:
  both transfers finished: account3 = 1100, account4 = 900

Ways to avoid deadlock: same lock order, hold locks briefly, use tryLock with timeout (java.util.concurrent.locks).
*/
