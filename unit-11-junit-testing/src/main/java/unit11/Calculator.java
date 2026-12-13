package unit11;

/**
 * Class under test for T01 and T02: a simple calculator.
 *
 * @author sandeeprsuthar
 */
public class Calculator {

    public int add(int a, int b) { return a + b; }

    public int subtract(int a, int b) { return a - b; }

    public long multiply(int a, int b) { return (long) a * b; }

    public double divide(double a, double b) {
        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
        return a / b;
    }

    public boolean isEven(int n) { return n % 2 == 0; }

    public double squareRoot(double n) {
        if (n < 0) throw new IllegalArgumentException("Negative number: " + n);
        return Math.sqrt(n);
    }

    public double percentage(double part, double whole) { return whole == 0 ? 0 : part * 100 / whole; }
}
