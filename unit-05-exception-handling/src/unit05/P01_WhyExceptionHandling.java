package unit05;

/**
 * P01 - Benefits of exception handling.
 * Without handling, one bad value stops the whole program. With try-catch, the error is handled,
 * the user gets a clear message, and the rest of the work continues. Error-handling code is also
 * kept separate from normal code.
 *
 * @author sandeeprsuthar
 */
public class P01_WhyExceptionHandling {

    public static void main(String[] args) {
        String[][] orders = {{"Pen", "10", "5"}, {"Notebook", "4", "0"}, {"Bag", "two", "1"}, {"Ruler", "3", "2"}};

        System.out.println("Price per unit = total / quantity for each order:");
        for (String[] o : orders) {
            try {
                int total = Integer.parseInt(o[1]) * 100;
                int qty = Integer.parseInt(o[2]);
                System.out.println("  " + o[0] + ": " + (total / qty) + " paise each");
            } catch (ArithmeticException e) {
                System.out.println("  " + o[0] + ": quantity is zero - order skipped (" + e.getMessage() + ")");
            } catch (NumberFormatException e) {
                System.out.println("  " + o[0] + ": bad number - " + e.getMessage());
            }
        }
        System.out.println("All orders processed; the program did not crash.");

        System.out.println("\nWithout handling, the JVM prints a stack trace and stops:");
        try {
            unhandled();
        } catch (ArithmeticException e) {
            StackTraceElement top = e.getStackTrace()[0];
            System.out.println("  Exception in thread \"main\" " + e);
            System.out.println("      at " + top.getClassName() + "." + top.getMethodName() + "(" + top.getFileName() + ":" + top.getLineNumber() + ")");
            System.out.println("  ...and nothing after the failing line would run.");
        }

        System.out.println("\nBenefits:");
        System.out.println("  1. The program keeps running after an error");
        System.out.println("  2. Error-handling code is separated from normal logic");
        System.out.println("  3. Errors travel up the call stack to the method that can handle them");
        System.out.println("  4. Different error types are grouped and handled differently");
    }

    static int unhandled() {
        int students = 0;
        return 450 / students;           // ArithmeticException: / by zero
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P01_WhyExceptionHandling
--------------------------------------------------------------------------------
Price per unit = total / quantity for each order:
  Pen: 200 paise each
  Notebook: quantity is zero - order skipped (/ by zero)
  Bag: bad number - For input string: "two"
  Ruler: 150 paise each
All orders processed; the program did not crash.

Without handling, the JVM prints a stack trace and stops:
  Exception in thread "main" java.lang.ArithmeticException: / by zero
      at unit05.P01_WhyExceptionHandling.unhandled(P01_WhyExceptionHandling.java:49)
  ...and nothing after the failing line would run.

Benefits:
  1. The program keeps running after an error
  2. Error-handling code is separated from normal logic
  3. Errors travel up the call stack to the method that can handle them
  4. Different error types are grouped and handled differently
*/
