package unit12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/**
 * P02 - List: an ORDERED collection that allows duplicates and access by index.
 *   ArrayList  - backed by an array: fast get(i), slower insert/remove in the middle
 *   LinkedList - a chain of nodes: fast add/remove at the ends, slow get(i)
 * Real world: a playlist and a to-do list.
 *
 * @author sandeeprsuthar
 */
public class P02_Lists {

    public static void main(String[] args) {
        List<String> playlist = new ArrayList<>(Arrays.asList("Kesariya", "Tum Hi Ho", "Naatu Naatu"));
        playlist.add("Jai Ho");                       // end
        playlist.add(1, "Chaiyya Chaiyya");           // at index 1
        playlist.add("Kesariya");                     // duplicates allowed
        System.out.println("Playlist: " + playlist + " (size " + playlist.size() + ")");
        System.out.println("get(2) = " + playlist.get(2) + ", indexOf(Kesariya) = " + playlist.indexOf("Kesariya") + ", lastIndexOf = " + playlist.lastIndexOf("Kesariya"));
        playlist.set(0, "Kesariya (remix)");
        playlist.remove("Jai Ho");
        playlist.remove(playlist.size() - 1);
        System.out.println("After set/remove: " + playlist);
        Collections.shuffle(playlist, new java.util.Random(3));
        System.out.println("Shuffled (seed 3): " + playlist);
        Collections.sort(playlist);
        System.out.println("Sorted: " + playlist + ", contains 'Jai Ho'? " + playlist.contains("Jai Ho"));
        System.out.println("subList(1, 3) = " + playlist.subList(1, 3));

        LinkedList<String> todo = new LinkedList<>();
        todo.add("Submit OOP assignment");
        todo.addFirst("URGENT: pay exam fee");        // LinkedList-specific methods
        todo.addLast("Read chapter 6");
        System.out.println("\nTo-do: " + todo);
        System.out.println("first = " + todo.getFirst() + ", last = " + todo.getLast());
        System.out.println("done: " + todo.removeFirst() + " -> remaining " + todo);

        ListIterator<String> it = playlist.listIterator();
        while (it.hasNext()) {                        // ListIterator can modify while iterating
            String song = it.next();
            if (song.startsWith("Tum")) it.set(song.toUpperCase());
        }
        System.out.println("\nListIterator.set: " + playlist);

        List<Integer> nums = new ArrayList<>(Arrays.asList(5, 12, 7, 20, 3, 12));
        nums.removeIf(n -> n % 2 != 0);               // Java 8: remove odd numbers
        System.out.println("removeIf(odd) on [5, 12, 7, 20, 3, 12] = " + nums);

        int n = 100_000;
        System.out.println("\nTiming " + n + " inserts at the FRONT (numbers differ per computer):");
        System.out.println("  ArrayList  : " + time(new ArrayList<>(), n) + " ms   (every insert shifts all elements)");
        System.out.println("  LinkedList : " + time(new LinkedList<>(), n) + " ms   (just links a new node)");
    }

    static long time(List<Integer> list, int n) {
        long t = System.currentTimeMillis();
        for (int i = 0; i < n; i++) list.add(0, i);
        return System.currentTimeMillis() - t;
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit12.P02_Lists
--------------------------------------------------------------------------------
Playlist: [Kesariya, Chaiyya Chaiyya, Tum Hi Ho, Naatu Naatu, Jai Ho, Kesariya] (size 6)
get(2) = Tum Hi Ho, indexOf(Kesariya) = 0, lastIndexOf = 5
After set/remove: [Kesariya (remix), Chaiyya Chaiyya, Tum Hi Ho, Naatu Naatu]
Shuffled (seed 3): [Chaiyya Chaiyya, Kesariya (remix), Naatu Naatu, Tum Hi Ho]
Sorted: [Chaiyya Chaiyya, Kesariya (remix), Naatu Naatu, Tum Hi Ho], contains 'Jai Ho'? false
subList(1, 3) = [Kesariya (remix), Naatu Naatu]

To-do: [URGENT: pay exam fee, Submit OOP assignment, Read chapter 6]
first = URGENT: pay exam fee, last = Read chapter 6
done: URGENT: pay exam fee -> remaining [Submit OOP assignment, Read chapter 6]

ListIterator.set: [Chaiyya Chaiyya, Kesariya (remix), Naatu Naatu, TUM HI HO]
removeIf(odd) on [5, 12, 7, 20, 3, 12] = [12, 20, 12]

Timing 100000 inserts at the FRONT (numbers differ per computer):
  ArrayList  : 444 ms   (every insert shifts all elements)
  LinkedList : 12 ms   (just links a new node)
*/
