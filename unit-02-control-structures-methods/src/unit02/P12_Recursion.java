package unit02;

import java.util.Arrays;

/**
 * P12 - Lab experiment 1 (part 2): RECURSION - a method that calls itself.
 * Every recursive method needs a BASE CASE (stops) and a RECURSIVE CASE (smaller problem).
 *
 * @author sandeeprsuthar
 */
public class P12_Recursion {

    static int calls;

    public static void main(String[] args) {
        System.out.println("factorial(5) = " + factorial(5));
        traceFactorial(4, "");

        System.out.println("\nsumOfDigits(98765) = " + sumOfDigits(98765));
        System.out.println("power(2, 10) = " + power(2, 10) + " (fast: halves the exponent each time)");
        System.out.println("gcd(84, 36) = " + gcd(84, 36));
        System.out.println("reverse(\"recursion\") = " + reverse("recursion"));
        System.out.println("isPalindrome(\"malayalam\") = " + isPalindrome("malayalam"));
        System.out.println("toBinary(37) = " + toBinary(37));

        calls = 0;
        System.out.println("\nfib(25) plain recursion = " + fib(25) + " using " + calls + " calls");
        long[] memo = new long[51];
        calls = 0;
        System.out.println("fibMemo(50) with memoization = " + fibMemo(50, memo) + " using " + calls + " calls");

        int[] sorted = {3, 8, 15, 23, 42, 56, 71, 89};
        System.out.println("\nbinarySearch(" + Arrays.toString(sorted) + ", 56) -> index " + binarySearch(sorted, 56, 0, sorted.length - 1));

        System.out.println("\nTower of Hanoi with 3 disks:");
        hanoi(3, 'A', 'C', 'B');

        System.out.println("\nAll permutations of \"ABC\":");
        permutations("", "ABC");

        System.out.println("\nReal world: total size of a folder tree (nested folders)");
        Object[] project = {12, 30, new Object[]{5, 5, new Object[]{100}}, 8};   // numbers = file sizes in KB
        System.out.println("  total = " + folderSize(project) + " KB");
    }

    static long factorial(int n) { return n <= 1 ? 1 : n * factorial(n - 1); }

    static long traceFactorial(int n, String indent) {
        System.out.println(indent + "factorial(" + n + ") called");
        long r = n <= 1 ? 1 : n * traceFactorial(n - 1, indent + "  ");
        System.out.println(indent + "factorial(" + n + ") returns " + r);
        return r;
    }

    static int sumOfDigits(int n) { return n == 0 ? 0 : n % 10 + sumOfDigits(n / 10); }

    static long power(long base, int exp) {
        if (exp == 0) return 1;
        long half = power(base, exp / 2);
        return exp % 2 == 0 ? half * half : half * half * base;
    }

    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }

    static String reverse(String s) { return s.isEmpty() ? "" : reverse(s.substring(1)) + s.charAt(0); }

    static boolean isPalindrome(String s) {
        if (s.length() <= 1) return true;
        return s.charAt(0) == s.charAt(s.length() - 1) && isPalindrome(s.substring(1, s.length() - 1));
    }

    static String toBinary(int n) { return n < 2 ? String.valueOf(n) : toBinary(n / 2) + n % 2; }

    static long fib(int n) { calls++; return n < 2 ? n : fib(n - 1) + fib(n - 2); }

    static long fibMemo(int n, long[] memo) {
        calls++;
        if (n < 2) return n;
        if (memo[n] != 0) return memo[n];
        return memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
    }

    static int binarySearch(int[] a, int key, int lo, int hi) {
        if (lo > hi) return -1;
        int mid = (lo + hi) / 2;
        if (a[mid] == key) return mid;
        return key < a[mid] ? binarySearch(a, key, lo, mid - 1) : binarySearch(a, key, mid + 1, hi);
    }

    static void hanoi(int n, char from, char to, char via) {
        if (n == 0) return;
        hanoi(n - 1, from, via, to);
        System.out.println("  move disk " + n + " from " + from + " to " + to);
        hanoi(n - 1, via, to, from);
    }

    static void permutations(String prefix, String rest) {
        if (rest.isEmpty()) { System.out.print("  " + prefix); return; }
        for (int i = 0; i < rest.length(); i++)
            permutations(prefix + rest.charAt(i), rest.substring(0, i) + rest.substring(i + 1));
        if (prefix.isEmpty()) System.out.println();
    }

    static int folderSize(Object[] folder) {
        int total = 0;
        for (Object item : folder) total += (item instanceof Object[]) ? folderSize((Object[]) item) : (Integer) item;
        return total;
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P12_Recursion
--------------------------------------------------------------------------------
factorial(5) = 120
factorial(4) called
  factorial(3) called
    factorial(2) called
      factorial(1) called
      factorial(1) returns 1
    factorial(2) returns 2
  factorial(3) returns 6
factorial(4) returns 24

sumOfDigits(98765) = 35
power(2, 10) = 1024 (fast: halves the exponent each time)
gcd(84, 36) = 12
reverse("recursion") = noisrucer
isPalindrome("malayalam") = true
toBinary(37) = 100101

fib(25) plain recursion = 75025 using 242785 calls
fibMemo(50) with memoization = 12586269025 using 99 calls

binarySearch([3, 8, 15, 23, 42, 56, 71, 89], 56) -> index 5

Tower of Hanoi with 3 disks:
  move disk 1 from A to C
  move disk 2 from A to B
  move disk 1 from C to B
  move disk 3 from A to C
  move disk 1 from B to A
  move disk 2 from B to C
  move disk 1 from A to C

All permutations of "ABC":
  ABC  ACB  BAC  BCA  CAB  CBA

Real world: total size of a folder tree (nested folders)
  total = 160 KB
*/
