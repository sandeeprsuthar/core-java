package unit11;

/**
 * Class built with TEST DRIVEN DEVELOPMENT (see T06_GradeCalculatorTddTest for the steps).
 * Each rule below was added only after a failing test asked for it.
 *
 *   marks 0-100 only            -> otherwise IllegalArgumentException
 *   >= 90 O, >= 80 A+, >= 70 A, >= 60 B+, >= 50 B, >= 40 C, else F
 *   grade point: O=10, A+=9, A=8, B+=7, B=6, C=5, F=0
 *   SGPA = sum(credit x point) / sum(credit), rounded to 2 decimals
 *
 * @author sandeeprsuthar
 */
public class GradeCalculator {

    private static final int[] LIMITS = {90, 80, 70, 60, 50, 40};
    private static final String[] GRADES = {"O", "A+", "A", "B+", "B", "C"};
    private static final int[] POINTS = {10, 9, 8, 7, 6, 5};

    public String grade(int marks) {
        int i = index(marks);
        return i < 0 ? "F" : GRADES[i];
    }

    public int gradePoint(int marks) {
        int i = index(marks);
        return i < 0 ? 0 : POINTS[i];
    }

    public double sgpa(int[] marks, int[] credits) {
        if (marks.length != credits.length || marks.length == 0) throw new IllegalArgumentException("marks and credits must match");
        int weighted = 0, total = 0;
        for (int i = 0; i < marks.length; i++) {
            weighted += gradePoint(marks[i]) * credits[i];
            total += credits[i];
        }
        return Math.round(weighted * 100.0 / total) / 100.0;
    }

    private int index(int marks) {                    // refactored: one place for the validation and the table lookup
        if (marks < 0 || marks > 100) throw new IllegalArgumentException("Marks must be 0-100: " + marks);
        for (int i = 0; i < LIMITS.length; i++) if (marks >= LIMITS[i]) return i;
        return -1;
    }
}
