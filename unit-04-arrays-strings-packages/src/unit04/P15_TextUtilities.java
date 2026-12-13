package unit04;

/**
 * P15 - Real world: small text utilities built with String, StringBuilder and char arrays.
 *   Caesar cipher, run-length compression, masking card numbers, slug for URLs,
 *   number to words for cheques, and word wrapping.
 *
 * @author sandeeprsuthar
 */
public class P15_TextUtilities {

    public static void main(String[] args) {
        String secret = caesar("Meet at Gate 2 at 5 PM", 3);
        System.out.println("Caesar +3        : " + secret);
        System.out.println("Caesar -3 (back) : " + caesar(secret, -3));

        String raw = "AAAABBBCCDAAA";
        String packed = compress(raw);
        System.out.println("Run-length encode: " + raw + " -> " + packed + " -> " + expand(packed));

        System.out.println("Mask card        : " + mask("4111 1111 1111 1234"));
        System.out.println("URL slug         : " + slug("  Top 10 Java Tips & Tricks (2026)! "));
        System.out.println("Amount in words  : " + words(125430) + " rupees only");
        System.out.println("Amount in words  : " + words(1000007) + " rupees only");

        System.out.println("Word wrap at 30 characters:");
        System.out.println(wrap("Java is a class-based, object-oriented programming language designed to have as few implementation dependencies as possible.", 30));
    }

    static String caesar(String s, int shift) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) sb.append((char) ('A' + (c - 'A' + shift + 26) % 26));
            else if (Character.isLowerCase(c)) sb.append((char) ('a' + (c - 'a' + shift + 26) % 26));
            else sb.append(c);
        }
        return sb.toString();
    }

    static String compress(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); ) {
            int j = i;
            while (j < s.length() && s.charAt(j) == s.charAt(i)) j++;
            sb.append(j - i).append(s.charAt(i));
            i = j;
        }
        return sb.toString();
    }

    static String expand(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) count = count * 10 + (c - '0');
            else { for (int k = 0; k < count; k++) sb.append(c); count = 0; }
        }
        return sb.toString();
    }

    static String mask(String card) {
        String digits = card.replace(" ", "");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < digits.length(); i++) {
            if (i > 0 && i % 4 == 0) sb.append(' ');
            sb.append(i < digits.length() - 4 ? 'X' : digits.charAt(i));
        }
        return sb.toString();
    }

    static String slug(String title) {
        return title.trim().toLowerCase().replaceAll("[^a-z0-9\\s-]", "").replaceAll("\\s+", "-");
    }

    static final String[] ONES = {"", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten",
            "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
    static final String[] TENS = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};

    /** Indian system: crore, lakh, thousand, hundred. */
    static String words(long n) {
        if (n == 0) return "zero";
        StringBuilder sb = new StringBuilder();
        long[] units = {10000000, 100000, 1000, 100};
        String[] names = {"crore", "lakh", "thousand", "hundred"};
        for (int i = 0; i < units.length; i++) {
            if (n >= units[i]) { sb.append(below100((int) (n / units[i]))).append(' ').append(names[i]).append(' '); n %= units[i]; }
        }
        if (n > 0) sb.append(below100((int) n));
        return sb.toString().trim();
    }

    static String below100(int n) {
        if (n >= 100) return words(n);
        return n < 20 ? ONES[n] : TENS[n / 10] + (n % 10 > 0 ? "-" + ONES[n % 10] : "");
    }

    static String wrap(String text, int width) {
        StringBuilder out = new StringBuilder(), line = new StringBuilder();
        for (String w : text.split(" ")) {
            if (line.length() + w.length() + 1 > width) { out.append("  |").append(line).append('\n'); line.setLength(0); }
            if (line.length() > 0) line.append(' ');
            line.append(w);
        }
        return out.append("  |").append(line).toString();
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P15_TextUtilities
--------------------------------------------------------------------------------
Caesar +3        : Phhw dw Jdwh 2 dw 5 SP
Caesar -3 (back) : Meet at Gate 2 at 5 PM
Run-length encode: AAAABBBCCDAAA -> 4A3B2C1D3A -> AAAABBBCCDAAA
Mask card        : XXXX XXXX XXXX 1234
URL slug         : top-10-java-tips-tricks-2026
Amount in words  : one lakh twenty-five thousand four hundred thirty rupees only
Amount in words  : ten lakh seven rupees only
Word wrap at 30 characters:
  |Java is a class-based,
  |object-oriented programming
  |language designed to have as
  |few implementation
  |dependencies as possible.
*/
