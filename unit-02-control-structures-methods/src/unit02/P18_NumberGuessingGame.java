package unit02;

import java.util.Random;
import java.util.Scanner;

/**
 * P18 - Real world: number guessing game.
 * while loop with break, if-else hints, a method that returns a rating, and Random.
 * An optional command-line argument fixes the random "seed" so the game is repeatable (used for the
 * sample output below). Without it, every game is different.
 *
 * Sample args : 15
 * Sample input: 50 | 25 | 37 | 43 | 40 | 41 | 42
 *
 * @author sandeeprsuthar
 */
public class P18_NumberGuessingGame {

    public static void main(String[] args) {
        Random random = args.length > 0 ? new Random(Long.parseLong(args[0])) : new Random();
        int secret = random.nextInt(100) + 1;         // 1..100
        int maxTries = 7, tries = 0;
        boolean won = false;
        Scanner sc = new Scanner(System.in);

        System.out.println("I am thinking of a number between 1 and 100. You have " + maxTries + " tries.");
        while (tries < maxTries) {
            System.out.print("Guess #" + (tries + 1) + ": ");
            if (!sc.hasNextInt()) break;
            int guess = sc.nextInt();
            tries++;
            if (guess == secret) { won = true; break; }
            int gap = Math.abs(guess - secret);
            System.out.println((guess < secret ? "Too low" : "Too high") + (gap <= 3 ? " - very close!" : gap <= 10 ? " - close" : ""));
        }

        if (won) System.out.println("Correct! The number was " + secret + ". You took " + tries + " tries - " + rating(tries));
        else System.out.println("Out of tries. The number was " + secret + ".");
    }

    static String rating(int tries) {
        if (tries <= 3) return "genius!";
        if (tries <= 5) return "well played.";
        return "phew, just made it.";
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P18_NumberGuessingGame 15
Input  : 50  /  25  /  37  /  43  /  40  /  41  /  42   (typed values are shown after each prompt)
--------------------------------------------------------------------------------
I am thinking of a number between 1 and 100. You have 7 tries.
Guess #1: 50
Too high - close
Guess #2: 25
Too low
Guess #3: 37
Too low - close
Guess #4: 43
Too high - very close!
Guess #5: 40
Too low - very close!
Guess #6: 41
Too low - very close!
Guess #7: 42
Correct! The number was 42. You took 7 tries - phew, just made it.
*/
