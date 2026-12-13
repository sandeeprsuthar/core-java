package unit04;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * P07 - Classic string programs used in real applications and interviews.
 *
 * @author sandeeprsuthar
 */
public class P07_StringPrograms {

    public static void main(String[] args) {
        for (String w : new String[]{"Malayalam", "Nitin", "Java", "A man, a plan, a canal: Panama"})
            System.out.println("Palindrome? " + pad(w) + isPalindrome(w));

        System.out.println("Anagrams? listen/silent: " + isAnagram("listen", "silent") + ", java/avaj: " + isAnagram("java", "avaj") + ", java/jaba: " + isAnagram("java", "jaba"));

        String text = "Programming in Java is fun and Java is everywhere";
        int vowels = 0, consonants = 0, spaces = 0;
        for (char c : text.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) vowels++;
            else if (Character.isLetter(c)) consonants++;
            else if (c == ' ') spaces++;
        }
        System.out.println("\n\"" + text + "\"");
        System.out.println("vowels " + vowels + ", consonants " + consonants + ", spaces " + spaces + ", words " + text.split("\\s+").length);

        Map<String, Integer> freq = new LinkedHashMap<>();
        for (String w : text.toLowerCase().split("\\s+")) freq.put(w, freq.containsKey(w) ? freq.get(w) + 1 : 1);
        System.out.println("word frequency: " + freq);

        System.out.println("Title Case: " + titleCase("welcome to dharmsinh desai university"));
        System.out.println("Reverse each word: " + reverseWords("Hello Java World"));
        System.out.println("First non-repeating char in 'swiss': " + firstUnique("swiss"));
        System.out.println("Remove duplicate chars 'programming': " + removeDuplicates("programming"));
        System.out.println("Count of 'a' in 'banana': " + (("banana".length() - "banana".replace("a", "").length())));

        System.out.println("\nReal world: password strength checker");
        for (String p : new String[]{"abc", "password123", "Passw0rd", "S@ndeep#2026"})
            System.out.println("  " + pad(p) + passwordStrength(p));

        System.out.println("\nReal world: email validation and username from email");
        for (String e : new String[]{"sandeep.suthar@ddu.ac.in", "wrong@", "user@mail"}) {
            boolean ok = e.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
            System.out.println("  " + pad(e) + (ok ? "valid, username = " + e.substring(0, e.indexOf('@')) : "invalid"));
        }
    }

    static String pad(String s) { return String.format("%-32s", s); }

    static boolean isPalindrome(String s) {
        String clean = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        return new StringBuilder(clean).reverse().toString().equals(clean);
    }

    static boolean isAnagram(String a, String b) {
        char[] x = a.toLowerCase().toCharArray(), y = b.toLowerCase().toCharArray();
        Arrays.sort(x); Arrays.sort(y);
        return Arrays.equals(x, y);
    }

    static String titleCase(String s) {
        StringBuilder sb = new StringBuilder();
        for (String w : s.split(" ")) sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(' ');
        return sb.toString().trim();
    }

    static String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        for (String w : s.split(" ")) sb.append(new StringBuilder(w).reverse()).append(' ');
        return sb.toString().trim();
    }

    static char firstUnique(String s) {
        for (char c : s.toCharArray()) if (s.indexOf(c) == s.lastIndexOf(c)) return c;
        return '-';
    }

    static String removeDuplicates(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) if (sb.indexOf(String.valueOf(c)) < 0) sb.append(c);
        return sb.toString();
    }

    static String passwordStrength(String p) {
        int score = 0;
        if (p.length() >= 8) score++;
        if (p.matches(".*[A-Z].*")) score++;
        if (p.matches(".*[a-z].*")) score++;
        if (p.matches(".*\\d.*")) score++;
        if (p.matches(".*[^A-Za-z0-9].*")) score++;
        return score <= 2 ? "WEAK" : score <= 4 ? "MEDIUM" : "STRONG";
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P07_StringPrograms
--------------------------------------------------------------------------------
Palindrome? Malayalam                       true
Palindrome? Nitin                           true
Palindrome? Java                            false
Palindrome? A man, a plan, a canal: Panama  true
Anagrams? listen/silent: true, java/avaj: true, java/jaba: false

"Programming in Java is fun and Java is everywhere"
vowels 16, consonants 25, spaces 8, words 9
word frequency: {programming=1, in=1, java=2, is=2, fun=1, and=1, everywhere=1}
Title Case: Welcome To Dharmsinh Desai University
Reverse each word: olleH avaJ dlroW
First non-repeating char in 'swiss': w
Remove duplicate chars 'programming': progamin
Count of 'a' in 'banana': 3

Real world: password strength checker
  abc                             WEAK
  password123                     MEDIUM
  Passw0rd                        MEDIUM
  S@ndeep#2026                    STRONG

Real world: email validation and username from email
  sandeep.suthar@ddu.ac.in        valid, username = sandeep.suthar
  wrong@                          invalid
  user@mail                       invalid
*/
