package unit13;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * P01 - Functional programming basics: functional interfaces and lambda expressions (Java 8).
 *   Functional interface = an interface with exactly ONE abstract method (@FunctionalInterface).
 *   A lambda is a short way to write an implementation of that one method:
 *       (parameters) -> expression          (a, b) -> a + b
 *       (parameters) -> { statements; }     x -> { if (x < 0) return -x; return x; }
 * The same task is shown as: a named class, an anonymous class, and a lambda.
 *
 * @author sandeeprsuthar
 */
public class P01_LambdaBasics {

    @FunctionalInterface
    interface Discount { double apply(double amount); }

    @FunctionalInterface
    interface MathOp { int calc(int a, int b); }

    /** 1) Old way: a whole class for one small rule. */
    static class FestivalDiscount implements Discount {
        public double apply(double amount) { return amount * 0.80; }
    }

    public static void main(String[] args) {
        Discount festival = new FestivalDiscount();
        Discount student = new Discount() {                       // 2) anonymous class
            public double apply(double amount) { return amount - 100; }
        };
        Discount member = amount -> amount * 0.95;                // 3) lambda
        Discount bigCart = amount -> {                             // lambda with a block body
            if (amount > 5000) return amount - 500;
            return amount;
        };
        for (Discount d : new Discount[]{festival, student, member, bigCart})
            System.out.printf("Rs. 6000 -> %.2f%n", d.apply(6000));

        MathOp add = (a, b) -> a + b, power = (a, b) -> (int) Math.pow(a, b), gcd = P01_LambdaBasics::gcd;
        System.out.println("\nadd(7, 5) = " + add.calc(7, 5) + ", power(2, 8) = " + power.calc(2, 8) + ", gcd(84, 36) = " + gcd.calc(84, 36));
        System.out.println("A lambda can be passed to a method: compute(9, 4, (a, b) -> a % b) = " + compute(9, 4, (a, b) -> a % b));

        List<String> names = new ArrayList<>(Arrays.asList("Priya", "Bhavin", "Asha", "Dev", "Charmi"));
        Collections.sort(names, new Comparator<String>() {         // before Java 8
            public int compare(String x, String y) { return x.length() - y.length(); }
        });
        System.out.println("\nSorted by length (anonymous class): " + names);
        names.sort((x, y) -> y.compareTo(x));                       // Java 8 lambda
        System.out.println("Sorted Z-A (lambda)                : " + names);
        names.forEach(n -> System.out.print(n.charAt(0)));          // lambda as a Consumer
        System.out.println("  <- first letters with forEach");

        Runnable task = () -> System.out.println("Runnable lambda running in thread " + Thread.currentThread().getName());
        task.run();

        int bonus = 50;                                              // captured variables must be effectively final
        Discount withBonus = amount -> amount - bonus;
        System.out.println("Captured variable: 1000 -> " + withBonus.apply(1000));
        // bonus = 60;   // ERROR: local variables referenced from a lambda must be final or effectively final
    }

    static int compute(int a, int b, MathOp op) { return op.calc(a, b); }

    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }
}

/*
=================================== OUTPUT ===================================
Command: java unit13.P01_LambdaBasics
--------------------------------------------------------------------------------
Rs. 6000 -> 4800.00
Rs. 6000 -> 5900.00
Rs. 6000 -> 5700.00
Rs. 6000 -> 5500.00

add(7, 5) = 12, power(2, 8) = 256, gcd(84, 36) = 12
A lambda can be passed to a method: compute(9, 4, (a, b) -> a % b) = 1

Sorted by length (anonymous class): [Dev, Asha, Priya, Bhavin, Charmi]
Sorted Z-A (lambda)                : [Priya, Dev, Charmi, Bhavin, Asha]
PDCBA  <- first letters with forEach
Runnable lambda running in thread main
Captured variable: 1000 -> 950.0
*/
