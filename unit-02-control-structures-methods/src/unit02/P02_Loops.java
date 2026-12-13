package unit02;

/**
 * P02 - Loops: for, while, do-while and the enhanced for (for-each).
 *
 *   for      - when you know how many times to repeat
 *   while    - repeat while a condition is true (may run 0 times)
 *   do-while - runs at least once, checks the condition at the end
 *
 * @author sandeeprsuthar
 */
public class P02_Loops {

    public static void main(String[] args) {
        System.out.print("for: multiplication table of 7 -> ");
        for (int i = 1; i <= 10; i++) System.out.print(7 * i + " ");
        System.out.println();

        System.out.print("for counting down by 2: ");
        for (int i = 10; i > 0; i -= 2) System.out.print(i + " ");
        System.out.println();

        int number = 907_351;
        int sum = 0, reverse = 0, digits = 0, temp = number;
        while (temp > 0) {                     // while: we do not know the number of digits in advance
            int d = temp % 10;
            sum += d;
            reverse = reverse * 10 + d;
            digits++;
            temp /= 10;
        }
        System.out.println("while: " + number + " -> digits=" + digits + ", sum of digits=" + sum + ", reverse=" + reverse);

        int n = 153, t = n, armstrong = 0;
        while (t != 0) { int d = t % 10; armstrong += d * d * d; t /= 10; }
        System.out.println("while: 153 is " + (armstrong == n ? "" : "not ") + "an Armstrong number (1^3 + 5^3 + 3^3)");

        int x = 100, steps = 0;
        do {                                   // Collatz: halve if even, 3x+1 if odd, until 1
            x = (x % 2 == 0) ? x / 2 : 3 * x + 1;
            steps++;
        } while (x != 1);
        System.out.println("do-while: Collatz sequence from 100 reaches 1 in " + steps + " steps");

        int k = 50;
        do {
            System.out.println("do-while runs once even though k < 10 is false (k = " + k + ")");
        } while (k < 10);

        double[] prices = {499.0, 1299.5, 89.99, 250.0};
        double total = 0;
        for (double p : prices) total += p;    // for-each: read every element, no index needed
        System.out.printf("for-each: cart total = %.2f%n", total);

        System.out.print("Primes up to 50: ");
        for (int candidate = 2; candidate <= 50; candidate++) {
            boolean prime = true;
            for (int div = 2; div * div <= candidate; div++) {
                if (candidate % div == 0) { prime = false; break; }
            }
            if (prime) System.out.print(candidate + " ");
        }
        System.out.println();

        long a = 0, b = 1;
        System.out.print("First 15 Fibonacci numbers: ");
        for (int i = 0; i < 15; i++) {
            System.out.print(a + " ");
            long next = a + b; a = b; b = next;
        }
        System.out.println();
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P02_Loops
--------------------------------------------------------------------------------
for: multiplication table of 7 -> 7 14 21 28 35 42 49 56 63 70 
for counting down by 2: 10 8 6 4 2 
while: 907351 -> digits=6, sum of digits=25, reverse=153709
while: 153 is an Armstrong number (1^3 + 5^3 + 3^3)
do-while: Collatz sequence from 100 reaches 1 in 25 steps
do-while runs once even though k < 10 is false (k = 50)
for-each: cart total = 2138.49
Primes up to 50: 2 3 5 7 11 13 17 19 23 29 31 37 41 43 47 
First 15 Fibonacci numbers: 0 1 1 2 3 5 8 13 21 34 55 89 144 233 377
*/
