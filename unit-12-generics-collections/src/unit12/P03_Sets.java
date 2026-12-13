package unit12;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 * P03 - Set: a collection with NO duplicates.
 *   HashSet       - fastest, no order guaranteed
 *   LinkedHashSet - keeps insertion order
 *   TreeSet       - keeps sorted order, has first/last/range methods
 * Set operations: union, intersection, difference.
 * Real world: unique visitors, common subjects of two students, sorted leaderboard.
 *
 * @author sandeeprsuthar
 */
public class P03_Sets {

    public static void main(String[] args) {
        String[] visits = {"priya", "rahul", "priya", "asha", "rahul", "dev", "asha", "priya"};
        System.out.println("Visits     : " + Arrays.toString(visits));
        Set<String> hash = new HashSet<>(Arrays.asList(visits));
        Set<String> linked = new LinkedHashSet<>(Arrays.asList(visits));
        Set<String> tree = new TreeSet<>(Arrays.asList(visits));
        System.out.println("HashSet    : " + hash.size() + " unique visitors (order not guaranteed)");
        System.out.println("LinkedHash : " + linked + "  (first-visit order)");
        System.out.println("TreeSet    : " + tree + "  (alphabetical)");
        System.out.println("add(\"dev\") again returns " + tree.add("dev") + " - duplicates are ignored");

        Set<String> asha = new TreeSet<>(Arrays.asList("Java", "DBMS", "Maths", "Networks"));
        Set<String> rahul = new TreeSet<>(Arrays.asList("Java", "Python", "Maths", "AI"));
        Set<String> union = new TreeSet<>(asha); union.addAll(rahul);
        Set<String> common = new TreeSet<>(asha); common.retainAll(rahul);
        Set<String> onlyAsha = new TreeSet<>(asha); onlyAsha.removeAll(rahul);
        System.out.println("\nAsha's subjects  : " + asha);
        System.out.println("Rahul's subjects : " + rahul);
        System.out.println("union            : " + union);
        System.out.println("intersection     : " + common);
        System.out.println("Asha minus Rahul : " + onlyAsha);

        TreeSet<Integer> scores = new TreeSet<>(Arrays.asList(720, 455, 980, 610, 890, 300));
        System.out.println("\nLeaderboard (TreeSet): " + scores);
        System.out.println("highest " + scores.last() + ", lowest " + scores.first());
        System.out.println("scores >= 600: " + scores.tailSet(600) + ", below 600: " + scores.headSet(600));
        System.out.println("next score above 700: " + scores.higher(700) + ", descending: " + scores.descendingSet());

        String text = "programming";
        Set<Character> seen = new LinkedHashSet<>(), dup = new LinkedHashSet<>();
        for (char c : text.toCharArray()) if (!seen.add(c)) dup.add(c);   // add() returns false for a duplicate
        System.out.println("\nRepeated letters in '" + text + "': " + dup);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit12.P03_Sets
--------------------------------------------------------------------------------
Visits     : [priya, rahul, priya, asha, rahul, dev, asha, priya]
HashSet    : 4 unique visitors (order not guaranteed)
LinkedHash : [priya, rahul, asha, dev]  (first-visit order)
TreeSet    : [asha, dev, priya, rahul]  (alphabetical)
add("dev") again returns false - duplicates are ignored

Asha's subjects  : [DBMS, Java, Maths, Networks]
Rahul's subjects : [AI, Java, Maths, Python]
union            : [AI, DBMS, Java, Maths, Networks, Python]
intersection     : [Java, Maths]
Asha minus Rahul : [DBMS, Networks]

Leaderboard (TreeSet): [300, 455, 610, 720, 890, 980]
highest 980, lowest 300
scores >= 600: [610, 720, 890, 980], below 600: [300, 455]
next score above 700: 720, descending: [980, 890, 720, 610, 455, 300]

Repeated letters in 'programming': [r, m, g]
*/
