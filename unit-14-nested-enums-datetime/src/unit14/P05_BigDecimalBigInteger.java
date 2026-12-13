package unit14;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

/**
 * P05 - BigDecimal (exact decimal money) and BigInteger (integers of any size).
 * double is binary floating point, so 0.1 + 0.2 is not exactly 0.3 - never use double for money.
 *
 * @author sandeeprsuthar
 */
public class P05_BigDecimalBigInteger {

    public static void main(String[] args) {
        System.out.println("double: 0.1 + 0.2 = " + (0.1 + 0.2));
        System.out.println("double: 1.10 - 1.00 = " + (1.10 - 1.00));
        System.out.println("BigDecimal: 0.1 + 0.2 = " + new BigDecimal("0.1").add(new BigDecimal("0.2")));
        System.out.println("Use the String constructor: new BigDecimal(0.1) = " + new BigDecimal(0.1));

        System.out.println("\nReal world: invoice with exact money arithmetic");
        BigDecimal price = new BigDecimal("1499.99");
        BigDecimal qty = BigDecimal.valueOf(3);
        BigDecimal subtotal = price.multiply(qty);
        BigDecimal discount = subtotal.multiply(new BigDecimal("0.075")).setScale(2, RoundingMode.HALF_UP);  // 7.5%
        BigDecimal taxable = subtotal.subtract(discount);
        BigDecimal gst = taxable.multiply(new BigDecimal("0.18")).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = taxable.add(gst);
        System.out.println("  subtotal " + subtotal + ", discount " + discount + ", taxable " + taxable + ", GST " + gst + ", total " + total);
        System.out.println("  rounded to rupees: " + total.setScale(0, RoundingMode.HALF_UP));
        System.out.println("  split among 3 friends: " + total.divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_EVEN) + " each");
        System.out.println("  compareTo: 2.50 vs 2.5 -> " + new BigDecimal("2.50").compareTo(new BigDecimal("2.5")) + " (equal value); equals -> " + new BigDecimal("2.50").equals(new BigDecimal("2.5")) + " (scale differs)");

        System.out.println("\nBigInteger: numbers beyond long (max " + Long.MAX_VALUE + ")");
        BigInteger f = BigInteger.ONE;
        for (int i = 2; i <= 30; i++) f = f.multiply(BigInteger.valueOf(i));
        System.out.println("  30! = " + f);
        System.out.println("  2^100 = " + BigInteger.valueOf(2).pow(100));
        BigInteger a = new BigInteger("987654321987654321"), b = new BigInteger("123456789123456789");
        System.out.println("  a x b = " + a.multiply(b));
        System.out.println("  gcd(a, b) = " + a.gcd(b) + ", is 2^61-1 prime? " + BigInteger.valueOf(2).pow(61).subtract(BigInteger.ONE).isProbablePrime(20));
        System.out.println("  7^222 mod 1000 = " + BigInteger.valueOf(7).modPow(BigInteger.valueOf(222), BigInteger.valueOf(1000)) + " (used in RSA encryption)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit14.P05_BigDecimalBigInteger
--------------------------------------------------------------------------------
double: 0.1 + 0.2 = 0.30000000000000004
double: 1.10 - 1.00 = 0.10000000000000009
BigDecimal: 0.1 + 0.2 = 0.3
Use the String constructor: new BigDecimal(0.1) = 0.1000000000000000055511151231257827021181583404541015625

Real world: invoice with exact money arithmetic
  subtotal 4499.97, discount 337.50, taxable 4162.47, GST 749.24, total 4911.71
  rounded to rupees: 4912
  split among 3 friends: 1637.24 each
  compareTo: 2.50 vs 2.5 -> 0 (equal value); equals -> false (scale differs)

BigInteger: numbers beyond long (max 9223372036854775807)
  30! = 265252859812191058636308480000000
  2^100 = 1267650600228229401496703205376
  a x b = 121932631356500531347203169112635269
  gcd(a, b) = 9000000009, is 2^61-1 prime? true
  7^222 mod 1000 = 49 (used in RSA encryption)
*/
