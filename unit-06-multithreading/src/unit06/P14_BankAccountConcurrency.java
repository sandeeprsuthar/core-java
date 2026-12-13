package unit06;

/**
 * P14 - Real world: a joint bank account used by several family members at the same time.
 * Combines synchronized methods, wait()/notifyAll() and threads:
 *   - withdrawals that would overdraw the account WAIT until salary is credited
 *   - deposits wake the waiting withdrawals
 *   - the final balance is always correct
 *
 * Note: the order in which family members are served changes from run to run.
 *
 * @author sandeeprsuthar
 */
public class P14_BankAccountConcurrency {

    static class JointAccount {
        private int balance;
        JointAccount(int opening) { balance = opening; }

        synchronized void withdraw(String who, int amount) throws InterruptedException {
            while (balance < amount) {
                System.out.println("  " + who + " wants " + amount + ", balance only " + balance + " -> waiting for a deposit");
                wait(2000);
            }
            balance -= amount;
            System.out.println("  " + who + " withdrew " + amount + ", balance " + balance);
        }

        synchronized void deposit(String who, int amount) {
            balance += amount;
            System.out.println("  " + who + " deposited " + amount + ", balance " + balance);
            notifyAll();
        }

        synchronized int getBalance() { return balance; }
    }

    public static void main(String[] args) throws InterruptedException {
        JointAccount acc = new JointAccount(5000);
        Thread mom = new Thread(() -> act(() -> acc.withdraw("Mom (groceries)", 3000)));
        Thread son = new Thread(() -> act(() -> acc.withdraw("Son (college fee)", 8000)));
        Thread dad = new Thread(() -> act(() -> { Thread.sleep(500); acc.deposit("Dad (salary)", 40000); }));
        Thread daughter = new Thread(() -> act(() -> { Thread.sleep(100); acc.withdraw("Daughter (laptop)", 30000); }));

        mom.start(); son.start(); dad.start(); daughter.start();
        mom.join(); son.join(); dad.join(); daughter.join();

        int expected = 5000 - 3000 - 8000 + 40000 - 30000;
        System.out.println("Final balance " + acc.getBalance() + " (expected " + expected + ") -> " + (acc.getBalance() == expected ? "correct" : "WRONG"));
    }

    interface Action { void run() throws InterruptedException; }

    static void act(Action a) {
        try { a.run(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P14_BankAccountConcurrency
--------------------------------------------------------------------------------
  Mom (groceries) withdrew 3000, balance 2000
  Son (college fee) wants 8000, balance only 2000 -> waiting for a deposit
  Daughter (laptop) wants 30000, balance only 2000 -> waiting for a deposit
  Dad (salary) deposited 40000, balance 42000
  Son (college fee) withdrew 8000, balance 34000
  Daughter (laptop) withdrew 30000, balance 4000
Final balance 4000 (expected 4000) -> correct
*/
