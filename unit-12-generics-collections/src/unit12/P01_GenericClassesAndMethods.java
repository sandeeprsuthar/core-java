package unit12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * P01 - Generics (Lab 4): write a class or method ONCE and use it safely with many types.
 *   class Box<T>                      - generic class with a type parameter T
 *   class Pair<K, V>                  - two type parameters
 *   static <T> void swap(T[] a, ...)  - generic method
 *   <T extends Comparable<T>>         - bounded type: T must be comparable
 *   List<? extends Number>            - wildcard: read numbers of any subtype
 *   List<? super Integer>             - wildcard: write Integers into it
 * Benefit: type errors are caught at COMPILE time and no casts are needed.
 *
 * @author sandeeprsuthar
 */
public class P01_GenericClassesAndMethods {

    /** A container for exactly one value of any type. */
    static class Box<T> {
        private T value;
        Box(T value) { this.value = value; }
        T get() { return value; }
        void set(T value) { this.value = value; }
        boolean isEmpty() { return value == null; }
        @Override public String toString() { return "Box[" + value + "]"; }
    }

    /** A key-value pair, e.g. (roll number, name). */
    static class Pair<K, V> {
        final K key; final V value;
        Pair(K key, V value) { this.key = key; this.value = value; }
        @Override public String toString() { return "(" + key + ", " + value + ")"; }
    }

    /** Generic method: works for an array of any reference type. */
    static <T> void swap(T[] arr, int i, int j) { T t = arr[i]; arr[i] = arr[j]; arr[j] = t; }

    /** Bounded generic method: only types that can be compared. */
    static <T extends Comparable<T>> T max(List<T> list) {
        T best = list.get(0);
        for (T t : list) if (t.compareTo(best) > 0) best = t;
        return best;
    }

    /** Upper-bounded wildcard: accepts List<Integer>, List<Double>, ... (read only). */
    static double sum(List<? extends Number> numbers) {
        double s = 0;
        for (Number n : numbers) s += n.doubleValue();
        return s;
    }

    /** Lower-bounded wildcard: accepts List<Integer>, List<Number>, List<Object> (write Integers). */
    static void addRollNumbers(List<? super Integer> target, int from, int to) {
        for (int i = from; i <= to; i++) target.add(i);
    }

    public static void main(String[] args) {
        Box<String> name = new Box<>("Sandeep");            // diamond <> infers the type (Java 7)
        Box<Integer> marks = new Box<>(87);
        Box<List<String>> subjects = new Box<>(Arrays.asList("OOP", "DBMS"));
        System.out.println(name + " " + marks + " " + subjects);
        int bonus = marks.get() + 5;                         // no cast needed
        System.out.println("marks + 5 = " + bonus);
        // name.set(42);                                     // ERROR at compile time: int is not a String

        Pair<String, Double> cgpa = new Pair<>("22IT001", 8.75);
        Pair<Integer, Boolean> attendance = new Pair<>(101, true);
        System.out.println("Pairs: " + cgpa + " " + attendance);

        String[] seats = {"A1", "A2", "A3"};
        swap(seats, 0, 2);
        Integer[] nums = {1, 2, 3};
        swap(nums, 0, 1);
        System.out.println("swap on String[] " + Arrays.toString(seats) + " and Integer[] " + Arrays.toString(nums));

        System.out.println("max of words  = " + max(Arrays.asList("pear", "apple", "mango")));
        System.out.println("max of marks  = " + max(Arrays.asList(67, 92, 81)));

        System.out.println("sum(List<Integer>) = " + sum(Arrays.asList(10, 20, 30)) + ", sum(List<Double>) = " + sum(Arrays.asList(1.5, 2.5)));
        List<Number> rolls = new ArrayList<>();
        addRollNumbers(rolls, 101, 105);
        System.out.println("addRollNumbers into List<Number>: " + rolls);

        rawTypeDemo();
    }

    @SuppressWarnings({"rawtypes", "unchecked"})            // the compiler warns about raw types - we do it on purpose here
    static void rawTypeDemo() {
        List raw = new ArrayList();                          // raw type (old style, before Java 5) - avoid
        raw.add("text");
        raw.add(5);
        System.out.println("A raw List accepts anything: " + raw + " -> casts may fail at RUNTIME instead of compile time");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit12.P01_GenericClassesAndMethods
--------------------------------------------------------------------------------
Box[Sandeep] Box[87] Box[[OOP, DBMS]]
marks + 5 = 92
Pairs: (22IT001, 8.75) (101, true)
swap on String[] [A3, A2, A1] and Integer[] [2, 1, 3]
max of words  = pear
max of marks  = 92
sum(List<Integer>) = 60.0, sum(List<Double>) = 4.0
addRollNumbers into List<Number>: [101, 102, 103, 104, 105]
A raw List accepts anything: [text, 5] -> casts may fail at RUNTIME instead of compile time
*/
