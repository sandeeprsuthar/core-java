package unit04;

import java.util.Arrays;

/**
 * P01 - One-dimensional arrays: declaring, creating, initialising, traversing and default values.
 * An array holds a FIXED number of values of the SAME type; indexes start at 0.
 *
 * @author sandeeprsuthar
 */
public class P01_OneDArrays {

    public static void main(String[] args) {
        int[] marks = new int[5];                          // created with default values (0)
        System.out.println("new int[5]       -> " + Arrays.toString(marks));
        System.out.println("new String[3]    -> " + Arrays.toString(new String[3]));
        System.out.println("new boolean[2]   -> " + Arrays.toString(new boolean[2]));

        marks[0] = 78; marks[1] = 91; marks[2] = 64; marks[3] = 85; marks[4] = 70;
        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};   // array initializer
        String[] weekdays = new String[]{"Mon", "Tue", "Wed", "Thu", "Fri"};

        System.out.println("\nmarks.length = " + marks.length + ", first = " + marks[0] + ", last = " + marks[marks.length - 1]);

        System.out.print("Index loop      : ");
        for (int i = 0; i < weekdays.length; i++) System.out.print(i + "=" + weekdays[i] + " ");
        System.out.print("\nfor-each loop   : ");
        for (String d : weekdays) System.out.print(d + " ");
        System.out.print("\nReverse order   : ");
        for (int i = weekdays.length - 1; i >= 0; i--) System.out.print(weekdays[i] + " ");
        System.out.println();

        int sum = 0, max = marks[0], min = marks[0];
        for (int m : marks) { sum += m; max = Math.max(max, m); min = Math.min(min, m); }
        System.out.printf("%nmarks %s -> total %d, average %.1f, highest %d, lowest %d%n", Arrays.toString(marks), sum, (double) sum / marks.length, max, min);

        int above = 0;
        for (int m : marks) if (m > 75) above++;
        System.out.println("Students above 75: " + above);

        int total = 0;
        for (int d : daysInMonth) total += d;
        System.out.println("Days in a non-leap year (sum of array): " + total);

        try {
            marks[5] = 100;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("\nmarks[5] -> ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

        int[] alias = marks;                                // both names point to ONE array
        alias[0] = 0;
        System.out.println("After alias[0] = 0, marks[0] = " + marks[0] + " (arrays are objects; variables hold references)");

        char[] word = {'j', 'a', 'v', 'a'};
        System.out.println("char[] printed directly: " + new String(word));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P01_OneDArrays
--------------------------------------------------------------------------------
new int[5]       -> [0, 0, 0, 0, 0]
new String[3]    -> [null, null, null]
new boolean[2]   -> [false, false]

marks.length = 5, first = 78, last = 70
Index loop      : 0=Mon 1=Tue 2=Wed 3=Thu 4=Fri 
for-each loop   : Mon Tue Wed Thu Fri 
Reverse order   : Fri Thu Wed Tue Mon 

marks [78, 91, 64, 85, 70] -> total 388, average 77.6, highest 91, lowest 64
Students above 75: 3
Days in a non-leap year (sum of array): 365

marks[5] -> ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
After alias[0] = 0, marks[0] = 0 (arrays are objects; variables hold references)
char[] printed directly: java
*/
