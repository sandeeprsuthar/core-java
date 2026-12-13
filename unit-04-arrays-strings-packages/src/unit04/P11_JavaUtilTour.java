package unit04;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

/**
 * P11 - Exploring java.util: the most used utility classes in one place.
 * (Collections are covered in depth in unit 12.)
 *
 * @author sandeeprsuthar
 */
public class P11_JavaUtilTour {

    public static void main(String[] args) {
        System.out.println("ArrayList - a resizable array");
        List<String> cities = new ArrayList<>();
        cities.add("Nadiad"); cities.add("Anand"); cities.add("Ahmedabad"); cities.add(1, "Vadodara");
        System.out.println("  " + cities + ", size " + cities.size() + ", contains Anand? " + cities.contains("Anand"));
        Collections.sort(cities);
        System.out.println("  Collections.sort -> " + cities + ", max = " + Collections.max(cities));

        System.out.println("\nHashMap - key/value pairs");
        Map<String, Integer> stock = new HashMap<>();
        stock.put("pen", 120); stock.put("pencil", 80); stock.put("eraser", 45);
        stock.put("pen", stock.get("pen") - 20);                       // update
        System.out.println("  pen stock " + stock.get("pen") + ", ruler stock " + stock.getOrDefault("ruler", 0) + ", keys " + stock.keySet().size());

        System.out.println("\nArrays - helpers for arrays");
        int[] nums = {5, 3, 9, 1};
        Arrays.sort(nums);
        System.out.println("  " + Arrays.toString(nums) + ", asList -> " + Arrays.asList("a", "b", "c"));

        System.out.println("\nRandom - pseudo-random numbers (seeded = repeatable)");
        Random r = new Random(7);
        System.out.println("  OTP: " + (100000 + r.nextInt(900000)) + ", dice: " + (1 + r.nextInt(6)) + ", coin: " + (r.nextBoolean() ? "heads" : "tails"));

        System.out.println("\nCalendar / GregorianCalendar - dates (old API; java.time is newer, unit 14)");
        Calendar cal = new GregorianCalendar(2026, Calendar.DECEMBER, 13);
        cal.add(Calendar.DAY_OF_MONTH, 45);                             // due date 45 days later
        System.out.printf("  13 Dec 2026 + 45 days = %td %<tb %<tY, leap year 2028? %b%n", cal, new GregorianCalendar().isLeapYear(2028));

        System.out.println("\nObjects and Optional - null-safety helpers");
        String nickname = null;
        System.out.println("  Objects.equals(null, null) = " + Objects.equals(null, null) + ", Objects.toString(null, \"-\") = " + Objects.toString(nickname, "-"));
        Optional<String> maybe = Optional.ofNullable(nickname);
        System.out.println("  Optional.orElse -> " + maybe.orElse("no nickname"));

        System.out.println("\nUUID - unique ids for orders, files, sessions");
        String id = UUID.randomUUID().toString();
        System.out.println("  UUID has " + id.length() + " characters, e.g. xxxxxxxx-xxxx-4xxx-xxxx-xxxxxxxxxxxx (version " + UUID.fromString(id).version() + ")");

        System.out.println("\nOther members of java.util: Scanner (unit 2), StringTokenizer (P09), Date, Timer, Properties, Collections framework.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P11_JavaUtilTour
--------------------------------------------------------------------------------
ArrayList - a resizable array
  [Nadiad, Vadodara, Anand, Ahmedabad], size 4, contains Anand? true
  Collections.sort -> [Ahmedabad, Anand, Nadiad, Vadodara], max = Vadodara

HashMap - key/value pairs
  pen stock 100, ruler stock 0, keys 3

Arrays - helpers for arrays
  [1, 3, 5, 9], asList -> [a, b, c]

Random - pseudo-random numbers (seeded = repeatable)
  OTP: 564236, dice: 3, coin: heads

Calendar / GregorianCalendar - dates (old API; java.time is newer, unit 14)
  13 Dec 2026 + 45 days = 27 Jan 2027, leap year 2028? true

Objects and Optional - null-safety helpers
  Objects.equals(null, null) = true, Objects.toString(null, "-") = -
  Optional.orElse -> no nickname

UUID - unique ids for orders, files, sessions
  UUID has 36 characters, e.g. xxxxxxxx-xxxx-4xxx-xxxx-xxxxxxxxxxxx (version 4)

Other members of java.util: Scanner (unit 2), StringTokenizer (P09), Date, Timer, Properties, Collections framework.
*/
