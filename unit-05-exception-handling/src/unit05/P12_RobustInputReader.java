package unit05;

import java.util.Scanner;

/**
 * P12 - Real world: a robust console form that never crashes on bad input.
 * Each field is read in a loop: an exception means "ask again", with a helpful message.
 *
 * Sample input: Ri | Riya Patel | abc | 150 | 19 | riya.patel@mail | riya.patel@mail.com | 98765-43210 | 9876543210
 *
 * @author sandeeprsuthar
 */
public class P12_RobustInputReader {

    interface Parser<T> { T parse(String text) throws Exception; }

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Student registration ===");
        String name = ask("Full name", t -> {
            if (t.trim().length() < 3) throw new IllegalArgumentException("name must have at least 3 letters");
            return t.trim();
        });
        int age = ask("Age", t -> {
            int a = Integer.parseInt(t.trim());                 // NumberFormatException for "abc"
            if (a < 16 || a > 60) throw new IllegalArgumentException("age must be between 16 and 60");
            return a;
        });
        String email = ask("Email", t -> {
            if (!t.matches("[\\w.]+@[\\w]+\\.[a-z]{2,}")) throw new IllegalArgumentException("enter a valid email like name@domain.com");
            return t.toLowerCase();
        });
        long mobile = ask("Mobile", t -> {
            if (!t.matches("[6-9]\\d{9}")) throw new IllegalArgumentException("10 digits starting with 6-9, no spaces or dashes");
            return Long.parseLong(t);
        });
        System.out.println("\nRegistered: " + name + ", " + age + " years, " + email + ", +91 " + mobile);
    }

    /** Generic helper: keeps asking until the parser accepts the input. */
    static <T> T ask(String label, Parser<T> parser) {
        while (true) {
            System.out.print(label + ": ");
            String line = sc.nextLine();
            try {
                return parser.parse(line);
            } catch (NumberFormatException e) {
                System.out.println("  Please type a number.");
            } catch (Exception e) {
                System.out.println("  Invalid: " + e.getMessage());
            }
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P12_RobustInputReader
Input  : Ri  /  Riya Patel  /  abc  /  150  /  19  /  riya.patel@mail  /  riya.patel@mail.com  /  98765-43210  /  9876543210   (typed values are shown after each prompt)
--------------------------------------------------------------------------------
=== Student registration ===
Full name: Ri
  Invalid: name must have at least 3 letters
Full name: Riya Patel
Age: abc
  Please type a number.
Age: 150
  Invalid: age must be between 16 and 60
Age: 19
Email: riya.patel@mail
  Invalid: enter a valid email like name@domain.com
Email: riya.patel@mail.com
Mobile: 98765-43210
  Invalid: 10 digits starting with 6-9, no spaces or dashes
Mobile: 9876543210

Registered: Riya Patel, 19 years, riya.patel@mail.com, +91 9876543210
*/
