package unit02;

/**
 * P04 - Jump statements: break, continue, labelled break/continue, and return.
 *
 * @author sandeeprsuthar
 */
public class P04_BreakContinueLabels {

    public static void main(String[] args) {
        System.out.print("continue - skip multiples of 3 in 1..15: ");
        for (int i = 1; i <= 15; i++) {
            if (i % 3 == 0) continue;            // jump to the next iteration
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("break - first number above 1000 divisible by 7 and 11: ");
        int found = -1;
        for (int i = 1001; ; i++) {              // a for loop without a condition runs until break
            if (i % 7 == 0 && i % 11 == 0) { found = i; break; }
        }
        System.out.println(found);

        System.out.println("\nLabelled break - find a seat number in a 2D hall");
        int[][] hall = {{101, 102, 103}, {201, 202, 203}, {301, 302, 303}};
        int target = 202;
        search:
        for (int r = 0; r < hall.length; r++) {
            for (int c = 0; c < hall[r].length; c++) {
                System.out.println("  checking " + hall[r][c]);
                if (hall[r][c] == target) {
                    System.out.println("  found " + target + " at row " + r + ", column " + c);
                    break search;                // leaves BOTH loops at once
                }
            }
        }

        System.out.println("\nLabelled continue - skip a row as soon as it has a negative value");
        int[][] sales = {{10, 20, 30}, {5, -1, 8}, {7, 7, 7}};
        rows:
        for (int r = 0; r < sales.length; r++) {
            int sum = 0;
            for (int v : sales[r]) {
                if (v < 0) {
                    System.out.println("  row " + r + " has bad data, skipped");
                    continue rows;
                }
                sum += v;
            }
            System.out.println("  row " + r + " total = " + sum);
        }

        System.out.println("\nreturn - leave a method early");
        System.out.println("  first vowel in 'rhythm and blues' at index " + firstVowel("rhythm and blues"));
        System.out.println("  first vowel in 'tryst' at index " + firstVowel("tryst"));
    }

    static int firstVowel(String s) {
        for (int i = 0; i < s.length(); i++) {
            if ("aeiou".indexOf(s.charAt(i)) >= 0) return i;   // stops the method here
        }
        return -1;
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P04_BreakContinueLabels
--------------------------------------------------------------------------------
continue - skip multiples of 3 in 1..15: 1 2 4 5 7 8 10 11 13 14 
break - first number above 1000 divisible by 7 and 11: 1001

Labelled break - find a seat number in a 2D hall
  checking 101
  checking 102
  checking 103
  checking 201
  checking 202
  found 202 at row 1, column 1

Labelled continue - skip a row as soon as it has a negative value
  row 0 total = 60
  row 1 has bad data, skipped
  row 2 total = 21

return - leave a method early
  first vowel in 'rhythm and blues' at index 7
  first vowel in 'tryst' at index -1
*/
