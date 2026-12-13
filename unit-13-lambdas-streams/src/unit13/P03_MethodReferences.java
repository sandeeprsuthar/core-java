package unit13;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * P03 - Method references: a shorter lambda when it only calls an existing method.
 *   ClassName::staticMethod      Integer::parseInt         same as  s -> Integer.parseInt(s)
 *   object::instanceMethod       System.out::println       same as  x -> System.out.println(x)
 *   ClassName::instanceMethod    String::toUpperCase       same as  s -> s.toUpperCase()
 *   ClassName::new               ArrayList::new            same as  () -> new ArrayList<>()
 *
 * @author sandeeprsuthar
 */
public class P03_MethodReferences {

    static class Student {
        final String name; final int marks;
        Student(String name, int marks) { this.name = name; this.marks = marks; }
        Student(String csv) { this(csv.split(":")[0], Integer.parseInt(csv.split(":")[1])); }
        String getName() { return name; }
        int getMarks() { return marks; }
        static boolean passed(Student s) { return s.marks >= 40; }
        @Override public String toString() { return name + "=" + marks; }
    }

    public static void main(String[] args) {
        List<String> numbers = Arrays.asList("12", "7", "30");
        Function<String, Integer> parse = Integer::parseInt;              // static method
        int sum = 0;
        for (String n : numbers) sum += parse.apply(n);
        System.out.println("Integer::parseInt -> sum of " + numbers + " = " + sum);

        System.out.print("System.out::println -> ");
        Arrays.asList("a", "b", "c").forEach(System.out::print);            // instance method of a particular object
        System.out.println();

        Function<String, String> upper = String::toUpperCase;               // instance method of any String
        BiFunction<String, String, Boolean> startsWith = String::startsWith;
        System.out.println("String::toUpperCase -> " + upper.apply("nadiad") + ", String::startsWith(\"Java\", \"Ja\") -> " + startsWith.apply("Java", "Ja"));

        Supplier<List<String>> listMaker = ArrayList::new;                  // constructor reference
        List<String> list = listMaker.get();
        list.add("created by ArrayList::new");
        System.out.println(list);

        Function<String, Student> fromCsv = Student::new;                   // constructor with a parameter
        List<Student> students = new ArrayList<>();
        for (String row : new String[]{"Asha:78", "Ravi:35", "Neha:91"}) students.add(fromCsv.apply(row));
        System.out.println("Student::new from \"name:marks\" -> " + students);

        students.sort(java.util.Comparator.comparing(Student::getName));
        System.out.println("comparing(Student::getName) -> " + students);
        students.removeIf(s -> !Student.passed(s));
        System.out.println("after removing failures (uses Student::passed logic) -> " + students);
        System.out.println("max marks via Math::max -> " + students.stream().map(Student::getMarks).reduce(0, Math::max));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit13.P03_MethodReferences
--------------------------------------------------------------------------------
Integer::parseInt -> sum of [12, 7, 30] = 49
System.out::println -> abc
String::toUpperCase -> NADIAD, String::startsWith("Java", "Ja") -> true
[created by ArrayList::new]
Student::new from "name:marks" -> [Asha=78, Ravi=35, Neha=91]
comparing(Student::getName) -> [Asha=78, Neha=91, Ravi=35]
after removing failures (uses Student::passed logic) -> [Asha=78, Neha=91]
max marks via Math::max -> 91
*/
