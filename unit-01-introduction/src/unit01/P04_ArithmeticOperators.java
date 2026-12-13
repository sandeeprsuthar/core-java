package unit01;

/**
 * P04 - Arithmetic, assignment and increment/decrement operators.
 *
 * @author sandeeprsuthar
 */
public class P04_ArithmeticOperators {

    public static void main(String[] args) {
        int a = 17, b = 5;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b) + "   (integer division drops the fraction)");
        System.out.println("a % b = " + (a % b) + "   (remainder)");
        System.out.println("a / (double) b = " + (a / (double) b));
        System.out.println("-17 % 5 = " + (-17 % 5) + "   (sign follows the left operand)");
        System.out.println("10.5 % 3 = " + (10.5 % 3) + "  (% also works on decimals)");
        System.out.println("1 / 0.0 = " + (1 / 0.0) + ",  0.0 / 0.0 = " + (0.0 / 0.0) + "  (1 / 0 with ints throws ArithmeticException)");

        System.out.println("\nIncrement and decrement");
        int x = 10;
        int pre = ++x;      // increment first, then use: x=11, pre=11
        int post = x++;     // use first, then increment: post=11, x=12
        System.out.println("pre = " + pre + ", post = " + post + ", x = " + x);
        int y = 5;
        int result = y++ + ++y;   // 5 + 7
        System.out.println("y++ + ++y with y=5 gives " + result + " and y becomes " + y);

        System.out.println("\nCompound assignment");
        int total = 100;
        total += 50; System.out.println("total += 50  -> " + total);
        total -= 30; System.out.println("total -= 30  -> " + total);
        total *= 2;  System.out.println("total *= 2   -> " + total);
        total /= 4;  System.out.println("total /= 4   -> " + total);
        total %= 7;  System.out.println("total %= 7   -> " + total);

        System.out.println("\nReal world: split a bill of Rs. 1999 among 4 friends");
        int bill = 1999, friends = 4;
        System.out.println("Each pays Rs. " + bill / friends + " and Rs. " + bill % friends + " is left over");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P04_ArithmeticOperators
--------------------------------------------------------------------------------
a = 17, b = 5
a + b = 22
a - b = 12
a * b = 85
a / b = 3   (integer division drops the fraction)
a % b = 2   (remainder)
a / (double) b = 3.4
-17 % 5 = -2   (sign follows the left operand)
10.5 % 3 = 1.5  (% also works on decimals)
1 / 0.0 = Infinity,  0.0 / 0.0 = NaN  (1 / 0 with ints throws ArithmeticException)

Increment and decrement
pre = 11, post = 11, x = 12
y++ + ++y with y=5 gives 12 and y becomes 7

Compound assignment
total += 50  -> 150
total -= 30  -> 120
total *= 2   -> 240
total /= 4   -> 60
total %= 7   -> 4

Real world: split a bill of Rs. 1999 among 4 friends
Each pays Rs. 499 and Rs. 3 is left over
*/
