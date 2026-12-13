package unit06;

/**
 * P08 - Interrupting threads: the polite way to ask a thread to stop.
 *   t.interrupt()             sets the thread's interrupt flag
 *   - if it is sleeping/waiting  -> InterruptedException is thrown inside it
 *   - if it is busy computing    -> it must check isInterrupted() itself
 * (Thread.stop() is unsafe and removed - never use it.)
 *
 * @author sandeeprsuthar
 */
public class P08_InterruptingThreads {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("1) Interrupting a sleeping thread (file upload):");
        Thread upload = new Thread(() -> {
            try {
                for (int p = 0; p <= 100; p += 20) {
                    System.out.println("  uploading... " + p + "%");
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                System.out.println("  upload cancelled by user, deleting partial file");
            }
        });
        upload.start();
        Thread.sleep(500);
        upload.interrupt();
        upload.join();

        System.out.println("\n2) Interrupting a busy thread that checks the flag (prime search):");
        Thread search = new Thread(() -> {
            long n = 2, found = 0;
            while (!Thread.currentThread().isInterrupted()) {
                if (isPrime(n++)) found++;
            }
            System.out.println("  search stopped cleanly; it found " + (found > 1000 ? "more than 1000" : String.valueOf(found)) + " primes");
        });
        search.start();
        Thread.sleep(300);
        search.interrupt();
        search.join();

        System.out.println("\n3) interrupted() clears the flag, isInterrupted() does not:");
        Thread.currentThread().interrupt();
        System.out.println("  isInterrupted() = " + Thread.currentThread().isInterrupted());
        System.out.println("  Thread.interrupted() = " + Thread.interrupted() + " (reads AND clears)");
        System.out.println("  isInterrupted() now = " + Thread.currentThread().isInterrupted());
    }

    static boolean isPrime(long n) {
        for (long i = 2; i * i <= n; i++) if (n % i == 0) return false;
        return true;
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit06.P08_InterruptingThreads
--------------------------------------------------------------------------------
1) Interrupting a sleeping thread (file upload):
  uploading... 0%
  uploading... 20%
  uploading... 40%
  upload cancelled by user, deleting partial file

2) Interrupting a busy thread that checks the flag (prime search):
  search stopped cleanly; it found more than 1000 primes

3) interrupted() clears the flag, isInterrupted() does not:
  isInterrupted() = true
  Thread.interrupted() = true (reads AND clears)
  isInterrupted() now = false
*/
