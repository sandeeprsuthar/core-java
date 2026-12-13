package unit06;

/**
 * P02 - Three ways to create a thread.
 *   1. extend Thread and override run()
 *   2. implement Runnable and pass it to a Thread   (preferred: your class can still extend another class)
 *   3. a lambda for Runnable (Java 8)
 * Always call start() - it creates the new thread which then calls run(). Calling run() directly
 * just runs the code in the CURRENT thread.
 *
 * Note: thread output interleaves, so the exact order of lines can change from run to run.
 *
 * @author sandeeprsuthar
 */
public class P02_CreatingThreads {

    /** Way 1: subclass of Thread. */
    static class CounterThread extends Thread {
        CounterThread(String name) { super(name); }
        @Override public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println("  [" + getName() + "] count " + i);
                pause(100);
            }
        }
    }

    /** Way 2: a Runnable task. */
    static class EmailTask implements Runnable {
        private final String to;
        EmailTask(String to) { this.to = to; }
        @Override public void run() {
            System.out.println("  [" + Thread.currentThread().getName() + "] sending email to " + to);
            pause(150);
            System.out.println("  [" + Thread.currentThread().getName() + "] email sent to " + to);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("1) Extending Thread:");
        CounterThread t1 = new CounterThread("Counter-A");
        t1.start();
        t1.join();

        System.out.println("2) Implementing Runnable:");
        Thread t2 = new Thread(new EmailTask("hod@ddu.ac.in"), "Mailer-1");
        Thread t3 = new Thread(new EmailTask("student@ddu.ac.in"), "Mailer-2");
        t2.start(); pause(20); t3.start();
        t2.join(); t3.join();

        System.out.println("3) Lambda Runnable:");
        Thread t4 = new Thread(() -> System.out.println("  [" + Thread.currentThread().getName() + "] generating PDF report"), "Reporter");
        t4.start();
        t4.join();

        System.out.println("4) run() vs start():");
        Thread t5 = new Thread(() -> System.out.println("  run by: " + Thread.currentThread().getName()), "Worker");
        t5.run();                                  // NO new thread
        t5.start();                                // new thread
        t5.join();
        try {
            t5.start();                            // a thread can be started only once
        } catch (IllegalThreadStateException e) {
            System.out.println("  starting the same thread twice -> IllegalThreadStateException");
        }
    }

    static void pause(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P02_CreatingThreads
--------------------------------------------------------------------------------
1) Extending Thread:
  [Counter-A] count 1
  [Counter-A] count 2
  [Counter-A] count 3
2) Implementing Runnable:
  [Mailer-1] sending email to hod@ddu.ac.in
  [Mailer-2] sending email to student@ddu.ac.in
  [Mailer-1] email sent to hod@ddu.ac.in
  [Mailer-2] email sent to student@ddu.ac.in
3) Lambda Runnable:
  [Reporter] generating PDF report
4) run() vs start():
  run by: main
  run by: Worker
  starting the same thread twice -> IllegalThreadStateException
*/
