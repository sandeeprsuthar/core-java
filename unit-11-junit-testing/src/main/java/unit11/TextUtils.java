package unit11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Class under test for T07 (array and collection assertions): small text helpers.
 *
 * @author sandeeprsuthar
 */
public final class TextUtils {

    private TextUtils() { }

    public static boolean isPalindrome(String s) {
        if (s == null) return false;
        String c = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        return new StringBuilder(c).reverse().toString().equals(c);
    }

    public static String[] splitWords(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) return new String[0];
        return sentence.trim().split("\\s+");
    }

    public static List<String> sortedUnique(String... words) {
        List<String> out = new ArrayList<>();
        for (String w : words) if (!out.contains(w.toLowerCase())) out.add(w.toLowerCase());
        String[] arr = out.toArray(new String[0]);
        Arrays.sort(arr);
        return Arrays.asList(arr);
    }

    public static String initials(String fullName) {
        StringBuilder sb = new StringBuilder();
        for (String w : splitWords(fullName)) sb.append(Character.toUpperCase(w.charAt(0)));
        return sb.toString();
    }
}
