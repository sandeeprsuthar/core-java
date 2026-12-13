package unit05;

/**
 * P03 - try with multiple catch blocks, multi-catch (Java 7) and nested try.
 * Rules: catch the MORE specific exception first; a parent type later catches whatever is left.
 *
 * @author sandeeprsuthar
 */
public class P03_TryCatchMultiple {

    public static void main(String[] args) {
        String[][] tests = {{"10", "2", "1"}, {"10", "0", "1"}, {"ten", "2", "1"}, {"10", "2", "9"}, null};
        for (String[] t : tests) {
            System.out.println("Input " + (t == null ? "null" : String.join(",", t)) + ":");
            calculate(t);
        }

        System.out.println("Multi-catch with | (one handler for several unrelated exceptions):");
        Object[] values = {"123", 45, null};
        for (Object v : values) {
            try {
                String s = (String) v;                     // ClassCastException for 45
                System.out.println("  length of " + s + " = " + s.length());   // NullPointerException for null
            } catch (ClassCastException | NullPointerException e) {
                System.out.println("  skipped " + v + " -> " + e.getClass().getSimpleName());
            }
        }

        System.out.println("Nested try - inner problem handled inside, outer one outside:");
        try {
            int[] seats = new int[3];
            try {
                seats[1] = Integer.parseInt("A1");
            } catch (NumberFormatException e) {
                System.out.println("  inner catch: bad seat number, using 1");
                seats[1] = 1;
            }
            seats[5] = 2;                                   // not handled by the inner try
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  outer catch: seat index out of range - " + e.getMessage());
        }
    }

    static void calculate(String[] t) {
        try {
            int a = Integer.parseInt(t[0]);
            int b = Integer.parseInt(t[1]);
            int[] results = new int[2];
            results[Integer.parseInt(t[2])] = a / b;
            System.out.println("  OK: " + a + " / " + b + " = " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("  ArithmeticException: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("  NumberFormatException: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  ArrayIndexOutOfBoundsException: " + e.getMessage());
        } catch (RuntimeException e) {                     // parent last: catches anything else unchecked
            System.out.println("  Other problem: " + e.getClass().getSimpleName());
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P03_TryCatchMultiple
--------------------------------------------------------------------------------
Input 10,2,1:
  OK: 10 / 2 = 5
Input 10,0,1:
  ArithmeticException: / by zero
Input ten,2,1:
  NumberFormatException: For input string: "ten"
Input 10,2,9:
  ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 2
Input null:
  Other problem: NullPointerException
Multi-catch with | (one handler for several unrelated exceptions):
  length of 123 = 3
  skipped 45 -> ClassCastException
  skipped null -> NullPointerException
Nested try - inner problem handled inside, outer one outside:
  inner catch: bad seat number, using 1
  outer catch: seat index out of range - Index 5 out of bounds for length 3
*/
