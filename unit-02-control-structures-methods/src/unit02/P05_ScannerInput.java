package unit02;

import java.util.Scanner;

/**
 * P05 - Console input with java.util.Scanner: reading int, double, a word and a full line,
 * and checking the input before using it.
 *
 * Sample input: Sandeep Suthar | 20 | abc | 72.5 | 3 | 85 | 78 | 91
 *
 * @author sandeeprsuthar
 */
public class P05_ScannerInput {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your full name: ");
        String name = sc.nextLine();                         // reads the whole line including spaces

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your weight in kg: ");
        while (!sc.hasNextDouble()) {                        // validation: keep asking until a number is typed
            System.out.print("'" + sc.next() + "' is not a number. Enter your weight in kg: ");
        }
        double weight = sc.nextDouble();

        System.out.print("How many subjects? ");
        int count = sc.nextInt();
        int total = 0;
        for (int i = 1; i <= count; i++) {
            System.out.print("  Marks of subject " + i + ": ");
            total += sc.nextInt();
        }

        System.out.println();
        System.out.println("Hello, " + name + "!");
        System.out.println("Next year you will be " + (age + 1) + ".");
        System.out.println("Weight: " + weight + " kg");
        System.out.printf("Total marks: %d, average: %.2f%n", total, (double) total / count);
        sc.close();
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P05_ScannerInput
Input  : Sandeep Suthar  /  20  /  abc  /  72.5  /  3  /  85  /  78  /  91   (typed values are shown after each prompt)
--------------------------------------------------------------------------------
Enter your full name: Sandeep Suthar
Enter your age: 20
Enter your weight in kg: abc
'abc' is not a number. Enter your weight in kg: 72.5
How many subjects? 3
  Marks of subject 1: 85
  Marks of subject 2: 78
  Marks of subject 3: 91

Hello, Sandeep Suthar!
Next year you will be 21.
Weight: 72.5 kg
Total marks: 254, average: 84.67
*/
