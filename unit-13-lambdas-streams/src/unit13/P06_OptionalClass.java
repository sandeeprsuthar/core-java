package unit13;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * P06 - Optional<T>: a box that may or may not contain a value - a clear alternative to returning null.
 *   Optional.of(x) / ofNullable(x) / empty()
 *   isPresent(), ifPresent(action), orElse(default), orElseGet(supplier), orElseThrow(...)
 *   map(...) and filter(...) work without null checks
 *
 * @author sandeeprsuthar
 */
public class P06_OptionalClass {

    static final Map<String, String> emails = new HashMap<>();
    static {
        emails.put("22IT001", "sandeep@ddu.ac.in");
        emails.put("22IT002", "priya@ddu.ac.in");
        emails.put("22IT003", null);                                  // student without an email
    }

    static Optional<String> findEmail(String enrollment) {
        return Optional.ofNullable(emails.get(enrollment));
    }

    public static void main(String[] args) {
        for (String id : new String[]{"22IT001", "22IT003", "99XX999"}) {
            Optional<String> email = findEmail(id);
            System.out.println(id + " -> present? " + email.isPresent()
                    + ", orElse: " + email.orElse("no-email@ddu.ac.in")
                    + ", domain: " + email.map(e -> e.substring(e.indexOf('@') + 1)).orElse("-"));
        }

        findEmail("22IT002").ifPresent(e -> System.out.println("ifPresent -> sending result to " + e));
        findEmail("22IT003").ifPresent(e -> System.out.println("this line is never printed"));

        String lazy = findEmail("22IT001").orElseGet(() -> { System.out.println("  (never called because a value exists)"); return "x"; });
        System.out.println("orElseGet -> " + lazy);

        try {
            findEmail("99XX999").orElseThrow(() -> new IllegalArgumentException("Unknown student 99XX999"));
        } catch (IllegalArgumentException e) {
            System.out.println("orElseThrow -> " + e.getMessage());
        }

        Optional<String> ddu = findEmail("22IT001").filter(e -> e.endsWith("ddu.ac.in"));
        System.out.println("filter(ends with ddu.ac.in) -> " + ddu);

        List<Integer> marks = Arrays.asList(45, 72, 38, 91);
        System.out.println("First mark above 95 (stream returns Optional): " + marks.stream().filter(m -> m > 95).findFirst());
        System.out.println("Highest mark: " + marks.stream().max(Integer::compare).map(m -> m + " marks").orElse("no marks"));
        System.out.println("Optional.empty() -> " + Optional.empty() + ", Optional.of(\"x\") -> " + Optional.of("x"));
        System.out.println("Rule: use Optional for RETURN values that may be missing, not for fields or parameters.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit13.P06_OptionalClass
--------------------------------------------------------------------------------
22IT001 -> present? true, orElse: sandeep@ddu.ac.in, domain: ddu.ac.in
22IT003 -> present? false, orElse: no-email@ddu.ac.in, domain: -
99XX999 -> present? false, orElse: no-email@ddu.ac.in, domain: -
ifPresent -> sending result to priya@ddu.ac.in
orElseGet -> sandeep@ddu.ac.in
orElseThrow -> Unknown student 99XX999
filter(ends with ddu.ac.in) -> Optional[sandeep@ddu.ac.in]
First mark above 95 (stream returns Optional): Optional.empty
Highest mark: 91 marks
Optional.empty() -> Optional.empty, Optional.of("x") -> Optional[x]
Rule: use Optional for RETURN values that may be missing, not for fields or parameters.
*/
