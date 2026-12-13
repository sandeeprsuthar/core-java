package unit02;

import java.util.Arrays;

/**
 * P09 - Methods and parameter passing.
 * Java is ALWAYS pass-by-value:
 *   - for a primitive, the method gets a copy of the value
 *   - for an object/array, the method gets a copy of the REFERENCE, so it can change the object's
 *     contents, but re-assigning the parameter does not affect the caller's variable.
 *
 * @author sandeeprsuthar
 */
public class P09_MethodsParameterPassing {

    static class Wallet {
        int balance;
        Wallet(int balance) { this.balance = balance; }
    }

    public static void main(String[] args) {
        System.out.println("A method with parameters and a return value: area(4, 5) = " + area(4, 5));
        greet("Priya");

        int x = 10;
        doubleIt(x);
        System.out.println("\n1) Primitive: after doubleIt(x), x is still " + x);

        int a = 3, b = 8;
        swap(a, b);
        System.out.println("2) swap(a, b) cannot swap the caller's ints: a = " + a + ", b = " + b);

        int[] pair = {3, 8};
        swap(pair);
        System.out.println("3) Swapping inside an ARRAY works: " + Arrays.toString(pair));

        Wallet w = new Wallet(500);
        addMoney(w, 200);
        System.out.println("4) Object contents changed by the method: balance = " + w.balance);

        replaceWallet(w);
        System.out.println("5) Re-assigning the parameter does NOT change the caller: balance = " + w.balance);

        int[] marks = {67, 82, 45};
        int[] stats = minMaxAvg(marks);
        System.out.println("6) Returning several values in an array: min=" + stats[0] + " max=" + stats[1] + " avg=" + stats[2]);
    }

    static int area(int length, int width) { return length * width; }

    static void greet(String name) { System.out.println("void method: Hello, " + name + "!"); }

    static void doubleIt(int n) {
        n = n * 2;                               // changes only the local copy
        System.out.println("   inside doubleIt: n = " + n);
    }

    static void swap(int p, int q) { int t = p; p = q; q = t; }

    static void swap(int[] arr) { int t = arr[0]; arr[0] = arr[1]; arr[1] = t; }

    static void addMoney(Wallet wallet, int amount) { wallet.balance += amount; }

    static void replaceWallet(Wallet wallet) {
        wallet = new Wallet(0);                  // the parameter now points to a new object
        wallet.balance = 999999;
    }

    static int[] minMaxAvg(int[] values) {
        int min = values[0], max = values[0], sum = 0;
        for (int v : values) { min = Math.min(min, v); max = Math.max(max, v); sum += v; }
        return new int[]{min, max, sum / values.length};
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P09_MethodsParameterPassing
--------------------------------------------------------------------------------
A method with parameters and a return value: area(4, 5) = 20
void method: Hello, Priya!
   inside doubleIt: n = 20

1) Primitive: after doubleIt(x), x is still 10
2) swap(a, b) cannot swap the caller's ints: a = 3, b = 8
3) Swapping inside an ARRAY works: [8, 3]
4) Object contents changed by the method: balance = 700
5) Re-assigning the parameter does NOT change the caller: balance = 700
6) Returning several values in an array: min=45 max=82 avg=64
*/
