package unit01;

/**
 * P09 - The char type: characters are 16-bit Unicode numbers, so you can do arithmetic on them.
 * Escape sequences put special characters inside strings.
 *
 * @author sandeeprsuthar
 */
public class P09_CharAndUnicode {

    public static void main(String[] args) {
        char ch = 'A';
        System.out.println("ch = " + ch + ", as a number = " + (int) ch);
        System.out.println("ch + 1 = " + (ch + 1) + " (int),  (char)(ch + 1) = " + (char) (ch + 1));

        System.out.print("Alphabet using a char loop: ");
        for (char c = 'a'; c <= 'z'; c++) System.out.print(c);
        System.out.println();

        char lower = 'k';
        char upper = (char) (lower - 32);                    // 'a' is 97, 'A' is 65: they differ by 32
        System.out.println("Manual upper-case of 'k' = " + upper + ", Character.toUpperCase = " + Character.toUpperCase(lower));
        System.out.println("Digit '7' to number 7: '7' - '0' = " + ('7' - '0'));

        System.out.println("\nCharacter class checks for '9', 'g', ' ', '#':");
        for (char c : new char[]{'9', 'g', ' ', '#'}) {
            System.out.printf("  '%c' digit=%-5b letter=%-5b whitespace=%-5b%n", c,
                    Character.isDigit(c), Character.isLetter(c), Character.isWhitespace(c));
        }

        System.out.println("\nUnicode beyond English");
        char rupee = '\u20B9', ka = '\u0A95', omega = '\u03A9';
        System.out.println("  Rupee sign code " + (int) rupee + ", Gujarati KA code " + (int) ka + ", Greek Omega code " + (int) omega);

        System.out.println("\nEscape sequences");
        System.out.println("  Tab:\tafter tab");
        System.out.println("  Quote: \"Java\"  Backslash: C:\\Program Files\\Java  Apostrophe: \'");
        System.out.println("  New line:\n  on the next line");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P09_CharAndUnicode
--------------------------------------------------------------------------------
ch = A, as a number = 65
ch + 1 = 66 (int),  (char)(ch + 1) = B
Alphabet using a char loop: abcdefghijklmnopqrstuvwxyz
Manual upper-case of 'k' = K, Character.toUpperCase = K
Digit '7' to number 7: '7' - '0' = 7

Character class checks for '9', 'g', ' ', '#':
  '9' digit=true  letter=false whitespace=false
  'g' digit=false letter=true  whitespace=false
  ' ' digit=false letter=false whitespace=true 
  '#' digit=false letter=false whitespace=false

Unicode beyond English
  Rupee sign code 8377, Gujarati KA code 2709, Greek Omega code 937

Escape sequences
  Tab:    after tab
  Quote: "Java"  Backslash: C:\Program Files\Java  Apostrophe: '
  New line:
  on the next line
*/
