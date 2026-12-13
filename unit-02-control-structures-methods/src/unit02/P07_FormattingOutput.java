package unit02;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Date;
import java.util.Locale;

/**
 * P07 - Formatting output: printf / String.format format specifiers, DecimalFormat and NumberFormat.
 *
 *   %d integer   %f decimal   %.2f two decimals   %s string   %c char   %b boolean
 *   %10s right-aligned in 10 chars   %-10s left-aligned   %05d zero-padded   %,d thousands separator
 *   %e scientific   %x hexadecimal   %o octal   %% a percent sign   %n new line
 *
 * @author sandeeprsuthar
 */
public class P07_FormattingOutput {

    public static void main(String[] args) {
        System.out.printf("Integer: %d | padded: [%6d] | left: [%-6d] | zeros: %05d | thousands: %,d%n", 42, 42, 42, 42, 1234567);
        System.out.printf("Decimal: %f | %.2f | %10.3f | scientific %e%n", Math.PI, Math.PI, Math.PI, 123456.789);
        System.out.printf("String: [%s] [%10s] [%-10s] upper: %S%n", "Java", "Java", "Java", "Java");
        System.out.printf("Char %c, boolean %b, hex %x, octal %o, percent 18%%%n", 'J', true, 255, 8);
        System.out.printf("Argument index: %2$s %1$s%n", "World", "Hello");

        String receipt = String.format("Order #%06d paid Rs. %.2f", 381, 2499.5);   // same rules, returns a String
        System.out.println("String.format -> " + receipt);

        System.out.println("\nA neatly aligned table with printf");
        String[] items = {"Notebook", "Gel pen (pack of 10)", "Geometry box"};
        int[] qty = {4, 2, 1};
        double[] rate = {45.0, 120.0, 210.5};
        System.out.printf("%-3s %-22s %5s %9s %10s%n", "No", "Item", "Qty", "Rate", "Amount");
        double total = 0;
        for (int i = 0; i < items.length; i++) {
            double amt = qty[i] * rate[i];
            total += amt;
            System.out.printf("%-3d %-22s %5d %9.2f %10.2f%n", i + 1, items[i], qty[i], rate[i], amt);
        }
        System.out.printf("%-42s %10.2f%n", "TOTAL", total);

        System.out.println("\nDecimalFormat patterns");
        System.out.println("  #,##0.00  -> " + new DecimalFormat("#,##0.00").format(1234567.891));
        System.out.println("  0.###     -> " + new DecimalFormat("0.###").format(3.10));
        System.out.println("  00.0%     -> " + new DecimalFormat("00.0%").format(0.0756));
        System.out.println("  Indian    -> " + new DecimalFormat("##,##,##0").format(12345678) + " (simple pattern; see NumberFormat below)");

        System.out.println("\nNumberFormat for different countries");
        double amount = 1234567.5;
        System.out.println("  India  : " + NumberFormat.getCurrencyInstance(Locale.forLanguageTag("en-IN")).format(amount));
        System.out.println("  USA    : " + NumberFormat.getCurrencyInstance(Locale.US).format(amount));
        System.out.println("  Germany: " + NumberFormat.getCurrencyInstance(Locale.GERMANY).format(amount));
        System.out.println("  Percent: " + NumberFormat.getPercentInstance().format(0.256));

        System.out.printf("%nDate with printf: %tY-%<tm-%<td (today)%n", new Date());
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P07_FormattingOutput
--------------------------------------------------------------------------------
Integer: 42 | padded: [    42] | left: [42    ] | zeros: 00042 | thousands: 1,234,567
Decimal: 3.141593 | 3.14 |      3.142 | scientific 1.234568e+05
String: [Java] [      Java] [Java      ] upper: JAVA
Char J, boolean true, hex ff, octal 10, percent 18%
Argument index: Hello World
String.format -> Order #000381 paid Rs. 2499.50

A neatly aligned table with printf
No  Item                     Qty      Rate     Amount
1   Notebook                   4     45.00     180.00
2   Gel pen (pack of 10)       2    120.00     240.00
3   Geometry box               1    210.50     210.50
TOTAL                                          630.50

DecimalFormat patterns
  #,##0.00  -> 1,234,567.89
  0.###     -> 3.1
  00.0%     -> 07.6%
  Indian    -> 12,345,678 (simple pattern; see NumberFormat below)

NumberFormat for different countries
  India  : ₹1,234,567.50
  USA    : $1,234,567.50
  Germany: 1.234.567,50 €
  Percent: 26%

Date with printf: 2026-12-13 (today)
*/
