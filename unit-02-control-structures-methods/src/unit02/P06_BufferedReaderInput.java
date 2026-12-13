package unit02;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * P06 - Console input with BufferedReader (the classic, fast way).
 * readLine() always returns a String, so numbers must be converted with Integer.parseInt etc.
 * Also shows System.err for error messages.
 *
 * Sample input: 4 | 12 7 30 1 | hello world from java
 *
 * @author sandeeprsuthar
 */
public class P06_BufferedReaderInput {

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("How many numbers? ");
        int n = Integer.parseInt(in.readLine().trim());

        System.out.print("Enter " + n + " numbers on one line: ");
        String[] parts = in.readLine().trim().split("\\s+");
        int sum = 0, max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            int v = Integer.parseInt(parts[i]);
            sum += v;
            max = Math.max(max, v);
        }
        System.out.println("Sum = " + sum + ", max = " + max);

        System.out.print("Type a sentence: ");
        String line = in.readLine();
        String[] words = line.trim().split("\\s+");
        System.out.println("Words: " + words.length + ", characters: " + line.length());
        StringBuilder initials = new StringBuilder();
        for (String w : words) initials.append(Character.toUpperCase(w.charAt(0)));
        System.out.println("Initials: " + initials);

        System.out.println("System.out is for normal output; System.err is for errors (shown below in the same console)");
        System.err.println("Example error message on System.err");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P06_BufferedReaderInput
Input  : 4  /  12 7 30 1  /  hello world from java   (typed values are shown after each prompt)
--------------------------------------------------------------------------------
How many numbers? 4
Enter 4 numbers on one line: 12 7 30 1
Sum = 50, max = 30
Type a sentence: hello world from java
Words: 4, characters: 21
Initials: HWFJ
System.out is for normal output; System.err is for errors (shown below in the same console)

Example error message on System.err
*/
