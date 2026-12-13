package unit04;

import java.util.ArrayList;
import java.util.List;

/**
 * P12 - Wrapper classes, autoboxing and unboxing (an extra topic used everywhere with collections).
 *   byte->Byte  short->Short  int->Integer  long->Long  float->Float  double->Double  char->Character  boolean->Boolean
 *
 * @author sandeeprsuthar
 */
public class P12_WrapperClasses {

    public static void main(String[] args) {
        Integer boxed = Integer.valueOf(42);          // explicit boxing
        int unboxed = boxed.intValue();               // explicit unboxing
        Integer auto = 100;                           // autoboxing (Java 5+)
        int back = auto;                              // auto-unboxing
        System.out.println("boxed " + boxed + ", unboxed " + unboxed + ", auto " + auto + ", back " + back);

        List<Integer> marks = new ArrayList<>();      // collections need objects, not primitives
        marks.add(78); marks.add(91); marks.add(65);
        int sum = 0;
        for (int m : marks) sum += m;                 // unboxed automatically
        System.out.println("List<Integer> " + marks + " sum " + sum);

        System.out.println("\nParsing and converting text");
        System.out.println("  Integer.parseInt(\"2026\")   = " + Integer.parseInt("2026"));
        System.out.println("  Double.parseDouble(\"8.75\") = " + Double.parseDouble("8.75"));
        System.out.println("  Boolean.parseBoolean(\"TRUE\")= " + Boolean.parseBoolean("TRUE"));
        System.out.println("  Integer.parseInt(\"ff\", 16) = " + Integer.parseInt("ff", 16));
        System.out.println("  Integer.toBinaryString(10)  = " + Integer.toBinaryString(10) + ", toHexString(255) = " + Integer.toHexString(255));
        System.out.println("  Integer.MAX_VALUE = " + Integer.MAX_VALUE + ", Long.MIN_VALUE = " + Long.MIN_VALUE);
        System.out.println("  Character.isDigit('7') = " + Character.isDigit('7') + ", Character.getNumericValue('7') = " + Character.getNumericValue('7'));
        System.out.println("  Integer.compare(5, 9) = " + Integer.compare(5, 9) + ", Integer.sum(5, 9) = " + Integer.sum(5, 9));

        System.out.println("\nTrap 1: == on wrapper objects");
        Integer a = 127, b = 127, c = 128, d = 128;
        System.out.println("  127 == 127 -> " + (a == b) + "  (values -128..127 are cached and shared)");
        System.out.println("  128 == 128 -> " + (c == d) + " (different objects!)  use equals(): " + c.equals(d));

        System.out.println("\nTrap 2: unboxing null");
        Integer missing = null;
        try {
            int x = missing;                           // NullPointerException
            System.out.println(x);
        } catch (NullPointerException e) {
            System.out.println("  int x = (Integer) null -> NullPointerException");
        }

        System.out.println("\nTrap 3: bad number text");
        try {
            Integer.parseInt("12a");
        } catch (NumberFormatException e) {
            System.out.println("  " + e.getMessage());
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P12_WrapperClasses
--------------------------------------------------------------------------------
boxed 42, unboxed 42, auto 100, back 100
List<Integer> [78, 91, 65] sum 234

Parsing and converting text
  Integer.parseInt("2026")   = 2026
  Double.parseDouble("8.75") = 8.75
  Boolean.parseBoolean("TRUE")= true
  Integer.parseInt("ff", 16) = 255
  Integer.toBinaryString(10)  = 1010, toHexString(255) = ff
  Integer.MAX_VALUE = 2147483647, Long.MIN_VALUE = -9223372036854775808
  Character.isDigit('7') = true, Character.getNumericValue('7') = 7
  Integer.compare(5, 9) = -1, Integer.sum(5, 9) = 14

Trap 1: == on wrapper objects
  127 == 127 -> true  (values -128..127 are cached and shared)
  128 == 128 -> false (different objects!)  use equals(): true

Trap 2: unboxing null
  int x = (Integer) null -> NullPointerException

Trap 3: bad number text
  For input string: "12a"
*/
