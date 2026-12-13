package unit05;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * P08 - A tour of Java's built-in exceptions: each one is triggered on purpose and caught,
 * with the real message the JVM produces. (Messages shown are from Java 21; Java 8 prints shorter ones,
 * e.g. NullPointerException without a message.)
 *
 * @author sandeeprsuthar
 */
public class P08_BuiltInExceptions {

    interface Risky { void run() throws Exception; }

    static String missingName;                          // a field that was never set (null)

    public static void main(String[] args) {
        trigger("ArithmeticException", () -> System.out.println(10 / Integer.parseInt("0")));
        trigger("ArrayIndexOutOfBoundsException", () -> { int[] a = new int[3]; a[3] = 1; });
        trigger("StringIndexOutOfBoundsException", () -> "Java".charAt(10));
        trigger("NullPointerException", () -> missingName.length());
        trigger("NumberFormatException", () -> Integer.parseInt("12.5"));
        trigger("ClassCastException", () -> { Object o = "text"; Integer i = (Integer) o; });
        trigger("NegativeArraySizeException", () -> { int[] a = new int[-1]; });
        trigger("IllegalArgumentException", () -> Thread.currentThread().setPriority(99));
        trigger("IllegalStateException", () -> { Iterator<String> it = new ArrayList<String>().iterator(); it.remove(); });
        trigger("UnsupportedOperationException", () -> java.util.Arrays.asList(1, 2).add(3));
        trigger("ConcurrentModificationException", () -> {
            List<String> list = new ArrayList<>(java.util.Arrays.asList("a", "b", "c"));
            for (String s : list) if (s.equals("a")) list.remove(s);
        });
        trigger("ArrayStoreException", () -> { Object[] arr = new String[2]; arr[0] = 42; });
        trigger("CloneNotSupportedException (checked)", () -> { throw new CloneNotSupportedException("class does not implement Cloneable"); });
        trigger("InterruptedException (checked)", () -> { Thread.currentThread().interrupt(); Thread.sleep(100); });
        trigger("java.io.FileNotFoundException (checked)", () -> new java.io.FileInputStream("missing.txt").close());
    }

    static void trigger(String label, Risky code) {
        try {
            code.run();
            System.out.println("no exception for " + label);
        } catch (Exception e) {
            System.out.printf("%-42s -> %s%n", label, e.getClass().getSimpleName() + (e.getMessage() != null ? ": " + e.getMessage() : ""));
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P08_BuiltInExceptions
--------------------------------------------------------------------------------
ArithmeticException                        -> ArithmeticException: / by zero
ArrayIndexOutOfBoundsException             -> ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
StringIndexOutOfBoundsException            -> StringIndexOutOfBoundsException: Index 10 out of bounds for length 4
NullPointerException                       -> NullPointerException: Cannot invoke "String.length()" because "unit05.P08_BuiltInExceptions.missingName" is null
NumberFormatException                      -> NumberFormatException: For input string: "12.5"
ClassCastException                         -> ClassCastException: class java.lang.String cannot be cast to class java.lang.Integer (java.lang.String and java.lang.Integer are in module java.base of loader 'bootstrap')
NegativeArraySizeException                 -> NegativeArraySizeException: -1
IllegalArgumentException                   -> IllegalArgumentException
IllegalStateException                      -> IllegalStateException
UnsupportedOperationException              -> UnsupportedOperationException
ConcurrentModificationException            -> ConcurrentModificationException
ArrayStoreException                        -> ArrayStoreException: java.lang.Integer
CloneNotSupportedException (checked)       -> CloneNotSupportedException: class does not implement Cloneable
InterruptedException (checked)             -> InterruptedException: sleep interrupted
java.io.FileNotFoundException (checked)    -> FileNotFoundException: missing.txt (No such file or directory)
*/
