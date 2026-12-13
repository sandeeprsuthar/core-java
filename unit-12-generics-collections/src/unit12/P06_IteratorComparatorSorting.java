package unit12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/**
 * P06 - Iterator, Enumeration, Comparable and Comparator.
 *   Iterator    : hasNext() / next() / remove() - the safe way to remove while looping
 *   Enumeration : the older version (Vector, Hashtable)
 *   Comparable  : the class's NATURAL order (compareTo) - one way only
 *   Comparator  : any number of EXTRA orders, created outside the class
 *
 * @author sandeeprsuthar
 */
public class P06_IteratorComparatorSorting {

    static class Employee implements Comparable<Employee> {
        final int id; final String name; final String dept; final double salary; final int age;
        Employee(int id, String name, String dept, double salary, int age) { this.id = id; this.name = name; this.dept = dept; this.salary = salary; this.age = age; }
        @Override public int compareTo(Employee o) { return Integer.compare(id, o.id); }      // natural order: id
        @Override public String toString() { return String.format("%d %-7s %-6s %8.0f %d", id, name, dept, salary, age); }
    }

    public static void main(String[] args) {
        List<Employee> staff = new ArrayList<>(Arrays.asList(
            new Employee(104, "Neha", "IT", 82000, 29), new Employee(101, "Arjun", "HR", 56000, 41),
            new Employee(107, "Zoya", "IT", 99000, 35), new Employee(102, "Manav", "Sales", 61000, 26),
            new Employee(105, "Isha", "Sales", 61000, 31)));

        Collections.sort(staff);
        print("Natural order (Comparable: id)", staff);

        staff.sort(Comparator.comparing((Employee e) -> e.name));
        print("By name (Comparator)", staff);

        staff.sort(Comparator.comparingDouble((Employee e) -> e.salary).reversed().thenComparing(e -> e.name));
        print("By salary high-to-low, then name", staff);

        staff.sort(Comparator.comparing((Employee e) -> e.dept).thenComparingInt(e -> e.age));
        print("By department, then age", staff);

        System.out.println("Oldest: " + Collections.max(staff, Comparator.comparingInt(e -> e.age)).name);

        Iterator<Employee> it = staff.iterator();
        while (it.hasNext()) if (it.next().dept.equals("HR")) it.remove();   // safe removal
        System.out.println("\nAfter removing HR with Iterator.remove(): " + staff.size() + " employees");
        try {
            for (Employee e : staff) if (e.age < 30) staff.remove(e);        // WRONG way
        } catch (java.util.ConcurrentModificationException ex) {
            System.out.println("Removing inside for-each -> ConcurrentModificationException");
        }

        Vector<String> legacy = new Vector<>(Arrays.asList("COBOL", "Fortran", "Pascal"));
        Enumeration<String> en = legacy.elements();
        StringBuilder sb = new StringBuilder();
        while (en.hasMoreElements()) sb.append(en.nextElement()).append(' ');
        System.out.println("Enumeration over a Vector: " + sb.toString().trim());
    }

    static void print(String title, List<Employee> list) {
        System.out.println(title + ":");
        for (Employee e : list) System.out.println("  " + e);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit12.P06_IteratorComparatorSorting
--------------------------------------------------------------------------------
Natural order (Comparable: id):
  101 Arjun   HR        56000 41
  102 Manav   Sales     61000 26
  104 Neha    IT        82000 29
  105 Isha    Sales     61000 31
  107 Zoya    IT        99000 35
By name (Comparator):
  101 Arjun   HR        56000 41
  105 Isha    Sales     61000 31
  102 Manav   Sales     61000 26
  104 Neha    IT        82000 29
  107 Zoya    IT        99000 35
By salary high-to-low, then name:
  107 Zoya    IT        99000 35
  104 Neha    IT        82000 29
  105 Isha    Sales     61000 31
  102 Manav   Sales     61000 26
  101 Arjun   HR        56000 41
By department, then age:
  101 Arjun   HR        56000 41
  104 Neha    IT        82000 29
  107 Zoya    IT        99000 35
  102 Manav   Sales     61000 26
  105 Isha    Sales     61000 31
Oldest: Arjun

After removing HR with Iterator.remove(): 4 employees
Removing inside for-each -> ConcurrentModificationException
Enumeration over a Vector: COBOL Fortran Pascal
*/
