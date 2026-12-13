package unit12;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * P04 - Map: key -> value pairs; keys are unique.
 *   HashMap       - fastest, no order          LinkedHashMap - insertion order
 *   TreeMap       - sorted by key, range methods
 * Common methods: put, get, getOrDefault, containsKey, remove, putIfAbsent, merge, keySet, values, entrySet.
 * Real world: phone book, word frequency, marks per subject, city-wise counts.
 *
 * @author sandeeprsuthar
 */
public class P04_Maps {

    public static void main(String[] args) {
        Map<String, String> phone = new HashMap<>();
        phone.put("Sandeep", "98250 11111");
        phone.put("Priya", "99090 22222");
        phone.put("Rahul", "97240 33333");
        phone.put("Priya", "99090 99999");                 // same key: value is replaced
        System.out.println("Priya's number: " + phone.get("Priya"));
        System.out.println("Dev's number  : " + phone.getOrDefault("Dev", "not saved"));
        System.out.println("containsKey(Rahul) " + phone.containsKey("Rahul") + ", containsValue(98250 11111) " + phone.containsValue("98250 11111"));
        phone.putIfAbsent("Rahul", "00000");                // keeps the existing value
        phone.remove("Sandeep");
        System.out.println("Contacts now: " + new TreeMap<>(phone));

        String text = "to be or not to be that is the question to ask";
        Map<String, Integer> freq = new TreeMap<>();
        for (String w : text.split(" ")) freq.merge(w, 1, Integer::sum);    // add 1, or start at 1
        System.out.println("\nWord frequency (TreeMap, sorted): " + freq);

        Map<String, Integer> marks = new LinkedHashMap<>();
        marks.put("OOP", 82); marks.put("DBMS", 74); marks.put("DS", 91); marks.put("Maths", 68);
        System.out.println("\nMarks (insertion order):");
        int total = 0;
        String best = null;
        for (Map.Entry<String, Integer> e : marks.entrySet()) {            // iterate key and value together
            System.out.printf("  %-6s %3d%n", e.getKey(), e.getValue());
            total += e.getValue();
            if (best == null || e.getValue() > marks.get(best)) best = e.getKey();
        }
        System.out.println("  total " + total + ", best subject " + best);
        marks.replaceAll((subject, m) -> Math.min(100, m + 5));            // Java 8: 5 grace marks
        System.out.println("  after +5 grace: " + marks.values());

        TreeMap<Integer, String> slabs = new TreeMap<>();
        slabs.put(0, "No tax"); slabs.put(300000, "5%"); slabs.put(700000, "10%"); slabs.put(1000000, "15%"); slabs.put(1200000, "20%"); slabs.put(1500000, "30%");
        System.out.println("\nTreeMap.floorEntry for tax slabs (illustrative):");
        for (int income : new int[]{250000, 650000, 1100000, 2000000})
            System.out.printf("  income %,9d -> slab starting %,9d : %s%n", income, slabs.floorKey(income), slabs.floorEntry(income).getValue());

        Map<String, java.util.List<String>> byCity = new TreeMap<>();
        String[][] students = {{"Asha", "Nadiad"}, {"Bhavin", "Anand"}, {"Charmi", "Nadiad"}, {"Dev", "Vadodara"}, {"Esha", "Anand"}};
        for (String[] s : students) byCity.computeIfAbsent(s[1], k -> new java.util.ArrayList<>()).add(s[0]);
        System.out.println("\nStudents grouped by city (Map<String, List<String>>): " + byCity);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit12.P04_Maps
--------------------------------------------------------------------------------
Priya's number: 99090 99999
Dev's number  : not saved
containsKey(Rahul) true, containsValue(98250 11111) true
Contacts now: {Priya=99090 99999, Rahul=97240 33333}

Word frequency (TreeMap, sorted): {ask=1, be=2, is=1, not=1, or=1, question=1, that=1, the=1, to=3}

Marks (insertion order):
  OOP     82
  DBMS    74
  DS      91
  Maths   68
  total 315, best subject DS
  after +5 grace: [87, 79, 96, 73]

TreeMap.floorEntry for tax slabs (illustrative):
  income   250,000 -> slab starting         0 : No tax
  income   650,000 -> slab starting   300,000 : 5%
  income 1,100,000 -> slab starting 1,000,000 : 15%
  income 2,000,000 -> slab starting 1,500,000 : 30%

Students grouped by city (Map<String, List<String>>): {Anand=[Bhavin, Esha], Nadiad=[Asha, Charmi], Vadodara=[Dev]}
*/
