package unit13;

import java.time.LocalDate;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

/**
 * P02 - The built-in functional interfaces of java.util.function and how to COMBINE them.
 *   Predicate<T>      T -> boolean      test()     and / or / negate
 *   Function<T,R>     T -> R            apply()    andThen / compose
 *   Consumer<T>       T -> (nothing)    accept()   andThen
 *   Supplier<T>       () -> T           get()
 *   BiFunction<T,U,R> (T, U) -> R
 *   UnaryOperator<T>  T -> T,   BinaryOperator<T> (T, T) -> T
 * Real world: validating a loan application with reusable rules.
 *
 * @author sandeeprsuthar
 */
public class P02_BuiltInFunctionalInterfaces {

    static class Applicant {
        final String name; final int age; final double salary; final int creditScore;
        Applicant(String name, int age, double salary, int creditScore) { this.name = name; this.age = age; this.salary = salary; this.creditScore = creditScore; }
    }

    public static void main(String[] args) {
        Predicate<Applicant> adult = a -> a.age >= 21;
        Predicate<Applicant> earnsEnough = a -> a.salary >= 25000;
        Predicate<Applicant> goodCredit = a -> a.creditScore >= 700;
        Predicate<Applicant> retired = a -> a.age >= 60;
        Predicate<Applicant> eligible = adult.and(earnsEnough).and(goodCredit).and(retired.negate());

        Applicant[] list = {new Applicant("Sandeep", 28, 65000, 780), new Applicant("Ravi", 19, 30000, 720),
                new Applicant("Meera", 45, 120000, 640), new Applicant("Joseph", 62, 90000, 800)};
        System.out.println("Predicate (and / negate): loan eligibility");
        for (Applicant a : list) System.out.printf("  %-8s -> %s%n", a.name, eligible.test(a) ? "ELIGIBLE" : "rejected");

        Function<Double, Double> withGst = p -> p * 1.18;
        Function<Double, Double> minusCoupon = p -> p - 100;
        Function<Double, String> asRupees = p -> String.format("Rs. %.2f", p);
        System.out.println("\nFunction.andThen vs compose on Rs. 1000:");
        System.out.println("  GST then coupon : " + withGst.andThen(minusCoupon).andThen(asRupees).apply(1000.0));
        System.out.println("  coupon then GST : " + withGst.compose(minusCoupon).andThen(asRupees).apply(1000.0));

        Consumer<String> sms = m -> System.out.println("  SMS   : " + m);
        Consumer<String> email = m -> System.out.println("  Email : " + m);
        System.out.println("\nConsumer.andThen: notify by SMS and email");
        sms.andThen(email).accept("Your loan is approved");

        Supplier<String> otp = () -> String.valueOf(100000 + new java.util.Random(42).nextInt(900000));
        Supplier<LocalDate> dueDate = () -> LocalDate.of(2026, 12, 13).plusDays(30);
        System.out.println("\nSupplier: OTP " + otp.get() + " (seeded), EMI due on " + dueDate.get());

        BiFunction<Double, Integer, Double> emi = (principal, months) -> {
            double r = 9.0 / 12 / 100;
            return principal * r * Math.pow(1 + r, months) / (Math.pow(1 + r, months) - 1);
        };
        System.out.printf("BiFunction: EMI on Rs. 5,00,000 for 60 months at 9%% = %.2f%n", emi.apply(500000.0, 60));

        UnaryOperator<String> mask = s -> s.substring(0, 2) + "******" + s.substring(s.length() - 2);
        BinaryOperator<Integer> larger = BinaryOperator.maxBy(Integer::compare);
        System.out.println("UnaryOperator mask(9876543210) = " + mask.apply("9876543210") + ", BinaryOperator.maxBy(720, 810) = " + larger.apply(720, 810));
        System.out.println("Function.identity().apply(\"same\") = " + Function.<String>identity().apply("same"));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit13.P02_BuiltInFunctionalInterfaces
--------------------------------------------------------------------------------
Predicate (and / negate): loan eligibility
  Sandeep  -> ELIGIBLE
  Ravi     -> rejected
  Meera    -> rejected
  Joseph   -> rejected

Function.andThen vs compose on Rs. 1000:
  GST then coupon : Rs. 1080.00
  coupon then GST : Rs. 1062.00

Consumer.andThen: notify by SMS and email
  SMS   : Your loan is approved
  Email : Your loan is approved

Supplier: OTP 131130 (seeded), EMI due on 2027-01-12
BiFunction: EMI on Rs. 5,00,000 for 60 months at 9% = 10379.18
UnaryOperator mask(9876543210) = 98******10, BinaryOperator.maxBy(720, 810) = 810
Function.identity().apply("same") = same
*/
