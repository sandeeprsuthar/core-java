package unit01;

/**
 * P07 - Type conversion and casting.
 *   Widening (automatic): byte -> short -> int -> long -> float -> double
 *   Narrowing (explicit cast): double -> int, may lose data
 *
 * @author sandeeprsuthar
 */
public class P07_TypeConversionCasting {

    public static void main(String[] args) {
        System.out.println("1) Widening (implicit)");
        int marks = 450;
        long bigMarks = marks;
        double avg = bigMarks;
        System.out.println("   int " + marks + " -> long " + bigMarks + " -> double " + avg);
        char grade = 'B';
        int code = grade;
        System.out.println("   char 'B' -> int " + code);

        System.out.println("\n2) Narrowing (explicit cast)");
        double price = 199.99;
        int rupees = (int) price;                      // fraction is dropped, not rounded
        System.out.println("   (int) 199.99 = " + rupees + ", Math.round(199.99) = " + Math.round(price));
        int big = 300;
        byte small = (byte) big;                        // 300 - 256 = 44 (overflow wraps around)
        System.out.println("   (byte) 300 = " + small);
        System.out.println("   (char) 97 = " + (char) 97);
        long huge = 3_000_000_000L;
        System.out.println("   (int) 3,000,000,000L = " + (int) huge + "  (overflow)");

        System.out.println("\n3) Promotion in expressions");
        byte b1 = 10, b2 = 20;
        // byte sum = b1 + b2;                         // compile error: b1 + b2 is an int
        byte sum = (byte) (b1 + b2);
        int i = 7; double d = 2;
        System.out.println("   byte + byte is int, cast back -> " + sum);
        System.out.println("   int / double -> double: 7 / 2.0 = " + (i / d));
        System.out.println("   7 / 2 = " + (7 / 2) + " but 7 / 2.0 = " + (7 / 2.0));
        short s = 10;
        s += 5;                                         // compound assignment casts automatically
        System.out.println("   short s += 5 works -> " + s);

        System.out.println("\n4) String <-> number");
        int qty = Integer.parseInt("25");
        double rate = Double.parseDouble("12.50");
        String bill = String.valueOf(qty * rate);
        System.out.println("   parseInt(\"25\") * parseDouble(\"12.50\") = " + bill);
        System.out.println("   Integer.toString(255, 2) = " + Integer.toString(255, 2) + ", Integer.parseInt(\"ff\", 16) = " + Integer.parseInt("ff", 16));
        try {
            Integer.parseInt("12a");
        } catch (NumberFormatException e) {
            System.out.println("   parseInt(\"12a\") -> NumberFormatException: " + e.getMessage());
        }

        System.out.println("\nReal world: percentage of 437 out of 500");
        int obtained = 437, total = 500;
        System.out.println("   wrong : obtained / total * 100 = " + (obtained / total * 100));
        System.out.println("   right : obtained * 100.0 / total = " + (obtained * 100.0 / total));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P07_TypeConversionCasting
--------------------------------------------------------------------------------
1) Widening (implicit)
   int 450 -> long 450 -> double 450.0
   char 'B' -> int 66

2) Narrowing (explicit cast)
   (int) 199.99 = 199, Math.round(199.99) = 200
   (byte) 300 = 44
   (char) 97 = a
   (int) 3,000,000,000L = -1294967296  (overflow)

3) Promotion in expressions
   byte + byte is int, cast back -> 30
   int / double -> double: 7 / 2.0 = 3.5
   7 / 2 = 3 but 7 / 2.0 = 3.5
   short s += 5 works -> 15

4) String <-> number
   parseInt("25") * parseDouble("12.50") = 312.5
   Integer.toString(255, 2) = 11111111, Integer.parseInt("ff", 16) = 255
   parseInt("12a") -> NumberFormatException: For input string: "12a"

Real world: percentage of 437 out of 500
   wrong : obtained / total * 100 = 0
   right : obtained * 100.0 / total = 87.4
*/
