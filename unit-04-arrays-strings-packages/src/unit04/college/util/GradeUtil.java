package unit04.college.util;

/**
 * Utility class in package unit04.college.util. P10 uses it with a normal import and a static import.
 *
 * @author sandeeprsuthar
 */
public final class GradeUtil {

    public static final int PASS_PERCENT = 40;

    private GradeUtil() { }

    public static String grade(double percent) {
        if (percent >= 90) return "O";
        if (percent >= 75) return "A";
        if (percent >= 60) return "B";
        if (percent >= PASS_PERCENT) return "C";
        return "F";
    }
}
