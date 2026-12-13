package unit14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * P07 - Copying objects: reference copy vs shallow copy vs deep copy.
 *   reference copy : b = a           -> one object, two names
 *   shallow copy   : clone()         -> new object, but inner objects (lists, arrays) are SHARED
 *   deep copy      : copy everything -> fully independent (copy constructor recommended)
 * Real world: copying a timetable template for a new semester without breaking the old one.
 *
 * @author sandeeprsuthar
 */
public class P07_ShallowDeepCopy {

    static class Timetable implements Cloneable {
        String semester;
        List<String> monday;

        Timetable(String semester, List<String> monday) { this.semester = semester; this.monday = monday; }

        Timetable(Timetable other) {                       // deep copy constructor
            this.semester = other.semester;
            this.monday = new ArrayList<>(other.monday);   // NEW list with the same Strings (Strings are immutable)
        }

        @Override
        public Timetable clone() {                         // shallow copy via Object.clone()
            try { return (Timetable) super.clone(); }
            catch (CloneNotSupportedException e) { throw new AssertionError(e); }
        }

        @Override public String toString() { return semester + " " + monday; }
    }

    public static void main(String[] args) {
        Timetable sem5 = new Timetable("Sem-5", new ArrayList<>(Arrays.asList("Java", "DBMS", "CN")));

        Timetable ref = sem5;
        Timetable shallow = sem5.clone();
        Timetable deep = new Timetable(sem5);

        shallow.semester = "Sem-6 (shallow)";
        shallow.monday.set(0, "Python");                   // changes the SHARED list!
        deep.semester = "Sem-6 (deep)";
        deep.monday.set(1, "AI");                          // changes only its own list

        System.out.println("original : " + sem5);
        System.out.println("reference: " + ref + "   same object? " + (ref == sem5));
        System.out.println("shallow  : " + shallow + "   shares the list? " + (shallow.monday == sem5.monday));
        System.out.println("deep     : " + deep + "   shares the list? " + (deep.monday == sem5.monday));
        System.out.println("-> the original lost 'Java' because the shallow copy changed the shared list.");

        int[][] grid = {{1, 2}, {3, 4}};
        int[][] shallowGrid = grid.clone();
        int[][] deepGrid = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) deepGrid[i] = grid[i].clone();
        shallowGrid[0][0] = 99;
        deepGrid[1][1] = 77;
        System.out.println("\n2-D array: original " + Arrays.deepToString(grid) + ", shallow " + Arrays.deepToString(shallowGrid) + ", deep " + Arrays.deepToString(deepGrid));
        System.out.println("array.clone() copies only the outer array; the rows are shared.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit14.P07_ShallowDeepCopy
--------------------------------------------------------------------------------
original : Sem-5 [Python, DBMS, CN]
reference: Sem-5 [Python, DBMS, CN]   same object? true
shallow  : Sem-6 (shallow) [Python, DBMS, CN]   shares the list? true
deep     : Sem-6 (deep) [Java, AI, CN]   shares the list? false
-> the original lost 'Java' because the shallow copy changed the shared list.

2-D array: original [[99, 2], [3, 4]], shallow [[99, 2], [3, 4]], deep [[1, 2], [3, 77]]
array.clone() copies only the outer array; the rows are shared.
*/
