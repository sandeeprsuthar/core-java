package unit14;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * P01 - Nested classes (classes inside classes) - used everywhere in GUI and collection code.
 *   static nested class : belongs to the outer CLASS; no access to outer instance fields  (e.g. Map.Entry, Builder)
 *   inner class         : belongs to an outer OBJECT; can use its fields                   (e.g. an Iterator)
 *   local class         : declared inside a method
 *   anonymous class     : a one-time class without a name (event listeners before lambdas)
 *
 * @author sandeeprsuthar
 */
public class P01_NestedClasses {

    private final String college = "DDU";
    private final List<String> students = new ArrayList<>();

    /** 1) static nested class - a Builder that creates outer objects step by step. */
    static class Builder {
        private final P01_NestedClasses obj = new P01_NestedClasses();
        Builder add(String name) { obj.students.add(name); return this; }   // can reach private members of the outer class
        P01_NestedClasses build() { return obj; }
    }

    /** 2) inner class - an iterator that reads the OUTER object's list. */
    class RollIterator implements Iterator<String> {
        private int index;
        public boolean hasNext() { return index < students.size(); }
        public String next() { return college + "-" + (101 + index) + " " + students.get(index++); }
    }

    Iterator<String> rollIterator() { return new RollIterator(); }

    String report(int minLength) {
        /** 3) local class - only used inside this method; may use effectively-final locals. */
        class Counter {
            int longNames;
            void check(String s) { if (s.length() >= minLength) longNames++; }
        }
        Counter c = new Counter();
        for (String s : students) c.check(s);
        return c.longNames + " student(s) with names of " + minLength + "+ letters";
    }

    public static void main(String[] args) {
        P01_NestedClasses cls = new P01_NestedClasses.Builder().add("Asha").add("Bhavin").add("Charmi").add("Dev").build();

        System.out.println("Inner class iterator (uses outer fields 'college' and 'students'):");
        Iterator<String> it = cls.rollIterator();
        while (it.hasNext()) System.out.println("  " + it.next());

        P01_NestedClasses.RollIterator direct = cls.new RollIterator();      // creating an inner object needs an outer object
        System.out.println("outerObject.new RollIterator().next() -> " + direct.next());

        System.out.println("Local class: " + cls.report(5));

        Comparable<String> byLength = new Comparable<String>() {              // 4) anonymous class
            @Override public int compareTo(String o) { return Integer.compare(4, o.length()); }
            @Override public String toString() { return "anonymous Comparable"; }
        };
        System.out.println("Anonymous class: " + byLength + ", compareTo(\"Charmi\") = " + byLength.compareTo("Charmi"));
        System.out.println("Class names the compiler generates: " + Builder.class.getName() + ", " + RollIterator.class.getName() + ", " + byLength.getClass().getName());
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit14.P01_NestedClasses
--------------------------------------------------------------------------------
Inner class iterator (uses outer fields 'college' and 'students'):
  DDU-101 Asha
  DDU-102 Bhavin
  DDU-103 Charmi
  DDU-104 Dev
outerObject.new RollIterator().next() -> DDU-101 Asha
Local class: 2 student(s) with names of 5+ letters
Anonymous class: anonymous Comparable, compareTo("Charmi") = -1
Class names the compiler generates: unit14.P01_NestedClasses$Builder, unit14.P01_NestedClasses$RollIterator, unit14.P01_NestedClasses$1
*/
