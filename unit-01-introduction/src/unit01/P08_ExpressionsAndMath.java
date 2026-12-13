package unit01;

/**
 * P08 - Expressions and the Math class.
 * An expression combines variables, literals, operators and method calls into one value.
 * java.lang.Math gives ready-made mathematical functions (no import needed).
 *
 * @author sandeeprsuthar
 */
public class P08_ExpressionsAndMath {

    public static void main(String[] args) {
        System.out.println("Math constants: PI = " + Math.PI + ", E = " + Math.E);

        System.out.println("\nCommon Math methods");
        System.out.println("  Math.abs(-7.5)     = " + Math.abs(-7.5));
        System.out.println("  Math.pow(2, 10)    = " + Math.pow(2, 10));
        System.out.println("  Math.sqrt(144)     = " + Math.sqrt(144));
        System.out.println("  Math.cbrt(27)      = " + Math.cbrt(27));
        System.out.println("  Math.max(12, 45)   = " + Math.max(12, 45) + ",  Math.min(12, 45) = " + Math.min(12, 45));
        System.out.println("  Math.ceil(4.1)     = " + Math.ceil(4.1) + ",  Math.floor(4.9) = " + Math.floor(4.9));
        System.out.println("  Math.round(4.5)    = " + Math.round(4.5) + ",  Math.round(-4.5) = " + Math.round(-4.5));
        System.out.println("  Math.hypot(3, 4)   = " + Math.hypot(3, 4));
        System.out.println("  sin(30 degrees)    = " + Math.round(Math.sin(Math.toRadians(30)) * 100) / 100.0);

        System.out.println("\nWriting formulas as Java expressions");
        double r = 7;
        double area = Math.PI * r * r;                                  // area of a circle: pi r^2
        System.out.printf("  Circle r=7: area = %.2f, circumference = %.2f%n", area, 2 * Math.PI * r);

        double a = 1, b = -5, c = 6;                                    // roots of x^2 - 5x + 6 = 0
        double d = b * b - 4 * a * c;
        double x1 = (-b + Math.sqrt(d)) / (2 * a), x2 = (-b - Math.sqrt(d)) / (2 * a);
        System.out.println("  Roots of x^2 - 5x + 6 = 0 : " + x1 + " and " + x2);

        double p = 100000, rate = 8.5, years = 5;                       // compound interest A = P(1 + r/100)^n
        double amount = p * Math.pow(1 + rate / 100, years);
        System.out.printf("  Rs. 1,00,000 at 8.5%% for 5 years = Rs. %.2f%n", amount);

        System.out.println("\nInteger overflow - an expression can silently go wrong");
        int big = Integer.MAX_VALUE;
        System.out.println("  Integer.MAX_VALUE + 1 = " + (big + 1));
        long safe = (long) big + 1;
        System.out.println("  (long) MAX_VALUE + 1  = " + safe);
        try {
            Math.addExact(big, 1);                                      // Java 8: throws instead of overflowing
        } catch (ArithmeticException e) {
            System.out.println("  Math.addExact(MAX_VALUE, 1) -> ArithmeticException: " + e.getMessage());
        }

        System.out.println("\nRandom numbers");
        double rnd = Math.random();                                     // 0.0 <= rnd < 1.0
        int dice = (int) (Math.random() * 6) + 1;                       // 1..6
        System.out.println("  Math.random() is between 0 and 1: " + (rnd >= 0 && rnd < 1));
        System.out.println("  Dice roll (1-6) is valid: " + (dice >= 1 && dice <= 6));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P08_ExpressionsAndMath
--------------------------------------------------------------------------------
Math constants: PI = 3.141592653589793, E = 2.718281828459045

Common Math methods
  Math.abs(-7.5)     = 7.5
  Math.pow(2, 10)    = 1024.0
  Math.sqrt(144)     = 12.0
  Math.cbrt(27)      = 3.0
  Math.max(12, 45)   = 45,  Math.min(12, 45) = 12
  Math.ceil(4.1)     = 5.0,  Math.floor(4.9) = 4.0
  Math.round(4.5)    = 5,  Math.round(-4.5) = -4
  Math.hypot(3, 4)   = 5.0
  sin(30 degrees)    = 0.5

Writing formulas as Java expressions
  Circle r=7: area = 153.94, circumference = 43.98
  Roots of x^2 - 5x + 6 = 0 : 3.0 and 2.0
  Rs. 1,00,000 at 8.5% for 5 years = Rs. 150365.67

Integer overflow - an expression can silently go wrong
  Integer.MAX_VALUE + 1 = -2147483648
  (long) MAX_VALUE + 1  = 2147483648
  Math.addExact(MAX_VALUE, 1) -> ArithmeticException: integer overflow

Random numbers
  Math.random() is between 0 and 1: true
  Dice roll (1-6) is valid: true
*/
