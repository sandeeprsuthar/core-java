package unit05;

/**
 * P04 - finally: runs whether an exception happens or not - used to release resources
 * (close files, database connections, unlock seats...).
 * It even runs when the try block returns. It does not run only if the JVM stops (System.exit).
 *
 * @author sandeeprsuthar
 */
public class P04_FinallyBlock {

    public static void main(String[] args) {
        System.out.println("Case 1: no exception");
        book("A1", false);
        System.out.println("Case 2: exception caught");
        book("A2", true);

        System.out.println("Case 3: return inside try -> finally still runs first");
        System.out.println("  returned value: " + readConfig());

        System.out.println("Case 4: exception NOT caught here -> finally runs, then the exception travels up");
        try {
            processPayment();
        } catch (IllegalStateException e) {
            System.out.println("  caller caught: " + e.getMessage());
        }

        System.out.println("Case 5: try-finally without catch: " + tryFinallyOnly());
        System.out.println("Tip: never 'return' from finally - it hides exceptions and overrides the try's return value.");
    }

    static void book(String seat, boolean fail) {
        System.out.println("  lock seat " + seat);
        try {
            if (fail) throw new RuntimeException("payment gateway timeout");
            System.out.println("  seat " + seat + " booked");
        } catch (RuntimeException e) {
            System.out.println("  booking failed: " + e.getMessage());
        } finally {
            System.out.println("  finally: unlock seat " + seat);
        }
    }

    static String readConfig() {
        try {
            System.out.println("  try: reading config");
            return "config-loaded";
        } finally {
            System.out.println("  finally: closing config file");
        }
    }

    static void processPayment() {
        try {
            throw new IllegalStateException("card declined");
        } finally {
            System.out.println("  finally: logging the attempt");
        }
    }

    static int tryFinallyOnly() {
        int counter = 0;
        try {
            counter = 10;
        } finally {
            counter++;
        }
        return counter;
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P04_FinallyBlock
--------------------------------------------------------------------------------
Case 1: no exception
  lock seat A1
  seat A1 booked
  finally: unlock seat A1
Case 2: exception caught
  lock seat A2
  booking failed: payment gateway timeout
  finally: unlock seat A2
Case 3: return inside try -> finally still runs first
  try: reading config
  finally: closing config file
  returned value: config-loaded
Case 4: exception NOT caught here -> finally runs, then the exception travels up
  finally: logging the attempt
  caller caught: card declined
Case 5: try-finally without catch: 11
Tip: never 'return' from finally - it hides exceptions and overrides the try's return value.
*/
