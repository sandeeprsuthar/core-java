package unit04;

import java.util.Arrays;

/**
 * P14 - Real world: semester result system using parallel arrays and a 2-D marks array.
 * Calculates totals, percentage, grade, subject toppers, class rank and subject averages.
 *
 * @author sandeeprsuthar
 */
public class P14_StudentResultSystem {

    public static void main(String[] args) {
        String[] subjects = {"OOP", "DBMS", "DS", "Maths", "CN"};
        String[] names = {"Asha", "Bhavin", "Charmi", "Dev", "Esha", "Farhan"};
        int[][] marks = {
            {78, 85, 90, 72, 88},
            {55, 62, 48, 39, 60},
            {91, 88, 95, 89, 93},
            {66, 70, 58, 74, 69},
            {82, 79, 85, 91, 77},
            {35, 42, 51, 38, 45}
        };

        int n = names.length;
        int[] totals = new int[n];
        for (int i = 0; i < n; i++) for (int m : marks[i]) totals[i] += m;

        Integer[] order = new Integer[n];                    // indexes sorted by total, highest first
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (x, y) -> totals[y] - totals[x]);
        int[] rank = new int[n];
        for (int r = 0; r < n; r++) rank[order[r]] = r + 1;

        System.out.printf("%-7s", "Name");
        for (String s : subjects) System.out.printf("%6s", s);
        System.out.printf("%7s %6s %6s %5s %s%n", "Total", "%", "Grade", "Rank", "Result");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-7s", names[i]);
            boolean failed = false;
            for (int m : marks[i]) {
                System.out.printf("%6s", m < 40 ? m + "*" : m);   // * marks a failed subject
                if (m < 40) failed = true;
            }
            double pct = totals[i] / (double) subjects.length;
            System.out.printf("%7d %6.1f %6s %5d %s%n", totals[i], pct, grade(pct), rank[i], failed ? "FAIL" : "PASS");
        }

        System.out.println("\nSubject statistics:");
        for (int s = 0; s < subjects.length; s++) {
            int best = 0, sum = 0, passed = 0;
            for (int i = 0; i < n; i++) {
                sum += marks[i][s];
                if (marks[i][s] > marks[best][s]) best = i;
                if (marks[i][s] >= 40) passed++;
            }
            System.out.printf("  %-6s average %5.1f, topper %-7s (%d), pass rate %d%%%n", subjects[s], (double) sum / n, names[best], marks[best][s], passed * 100 / n);
        }
        System.out.println("\nClass topper: " + names[order[0]] + " with " + totals[order[0]] + " marks");
    }

    static String grade(double p) { return p >= 90 ? "O" : p >= 75 ? "A" : p >= 60 ? "B" : p >= 40 ? "C" : "F"; }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P14_StudentResultSystem
--------------------------------------------------------------------------------
Name      OOP  DBMS    DS Maths    CN  Total      %  Grade  Rank Result
Asha       78    85    90    72    88    413   82.6      A     3 PASS
Bhavin     55    62    48   39*    60    264   52.8      C     5 FAIL
Charmi     91    88    95    89    93    456   91.2      O     1 PASS
Dev        66    70    58    74    69    337   67.4      B     4 PASS
Esha       82    79    85    91    77    414   82.8      A     2 PASS
Farhan    35*    42    51   38*    45    211   42.2      C     6 FAIL

Subject statistics:
  OOP    average  67.8, topper Charmi  (91), pass rate 83%
  DBMS   average  71.0, topper Charmi  (88), pass rate 100%
  DS     average  71.2, topper Charmi  (95), pass rate 100%
  Maths  average  67.2, topper Esha    (91), pass rate 66%
  CN     average  72.0, topper Charmi  (93), pass rate 100%

Class topper: Charmi with 456 marks
*/
