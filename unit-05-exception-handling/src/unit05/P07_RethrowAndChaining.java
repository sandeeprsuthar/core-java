package unit05;

/**
 * P07 - Re-throwing exceptions and exception chaining (wrapping with a cause).
 * Each layer of an application handles what it can, logs it, and passes a meaningful exception up.
 *
 *   DAO layer      : low-level error (here a simulated database error)
 *   Service layer  : wraps it in a business exception, keeps the original as the CAUSE
 *   Controller     : shows a friendly message; the cause is still available for the log
 *
 * @author sandeeprsuthar
 */
public class P07_RethrowAndChaining {

    static class DataAccessException extends Exception {
        DataAccessException(String msg) { super(msg); }
    }

    static class ServiceException extends Exception {
        ServiceException(String msg, Throwable cause) { super(msg, cause); }   // chaining constructor
    }

    // ---- DAO layer
    static String findStudent(String id) throws DataAccessException {
        if (id.startsWith("X")) throw new DataAccessException("Connection to MySQL lost while reading id " + id);
        return "Student " + id;
    }

    // ---- Service layer: catch, log, re-throw as a higher-level exception
    static String getProfile(String id) throws ServiceException {
        try {
            return findStudent(id).toUpperCase();
        } catch (DataAccessException e) {
            System.out.println("    [service log] " + e.getMessage());
            throw new ServiceException("Could not load profile for " + id, e);
        }
    }

    // ---- Re-throw the SAME exception after doing some work
    static int parseAge(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            System.out.println("    [audit] invalid age entered: '" + text + "'");
            throw e;                                       // re-throw unchanged
        }
    }

    public static void main(String[] args) {
        for (String id : new String[]{"22IT001", "X999"}) {
            System.out.println("Controller asks for " + id);
            try {
                System.out.println("  -> " + getProfile(id));
            } catch (ServiceException e) {
                System.out.println("  -> user sees: " + e.getMessage());
                System.out.println("  -> root cause (for developers): " + e.getCause().getClass().getSimpleName() + ": " + e.getCause().getMessage());
            }
        }

        System.out.println("\nRe-throwing the same exception:");
        try {
            parseAge("twenty");
        } catch (NumberFormatException e) {
            System.out.println("  main caught it again: " + e.getMessage());
        }

        System.out.println("\nWalking a chain of causes:");
        Throwable t = new RuntimeException("Order failed", new ServiceException("Payment failed", new IllegalStateException("Bank server down")));
        String indent = "  ";
        while (t != null) {
            System.out.println(indent + t.getClass().getSimpleName() + " - " + t.getMessage());
            indent = indent.replace("caused by ", "") + "  caused by ";
            t = t.getCause();
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P07_RethrowAndChaining
--------------------------------------------------------------------------------
Controller asks for 22IT001
  -> STUDENT 22IT001
Controller asks for X999
    [service log] Connection to MySQL lost while reading id X999
  -> user sees: Could not load profile for X999
  -> root cause (for developers): DataAccessException: Connection to MySQL lost while reading id X999

Re-throwing the same exception:
    [audit] invalid age entered: 'twenty'
  main caught it again: For input string: "twenty"

Walking a chain of causes:
  RuntimeException - Order failed
    caused by ServiceException - Payment failed
      caused by IllegalStateException - Bank server down
*/
