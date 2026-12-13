package unit04;

import java.util.Arrays;
import java.util.Comparator;

/**
 * P05 - Arrays of objects: create, fill, search and sort them (Comparable and Comparator).
 * new Student[3] creates an array of 3 NULL references - each object must be created separately.
 *
 * @author sandeeprsuthar
 */
public class P05_ArrayOfObjects {

    static class Student implements Comparable<Student> {
        final int roll; final String name; final double cgpa; final String city;
        Student(int roll, String name, double cgpa, String city) { this.roll = roll; this.name = name; this.cgpa = cgpa; this.city = city; }

        @Override public int compareTo(Student o) { return Integer.compare(roll, o.roll); }   // natural order: roll
        @Override public String toString() { return String.format("%3d %-8s %.2f %s", roll, name, cgpa, city); }
    }

    public static void main(String[] args) {
        Student[] empty = new Student[3];
        System.out.println("new Student[3] -> " + Arrays.toString(empty));

        Student[] cls = {
            new Student(105, "Karan", 8.45, "Anand"),
            new Student(101, "Asha", 9.12, "Nadiad"),
            new Student(110, "Diya", 7.80, "Vadodara"),
            new Student(103, "Mehul", 9.12, "Nadiad"),
            new Student(108, "Nisha", 6.95, "Anand")
        };

        Arrays.sort(cls);                                                   // uses compareTo
        print("Sorted by roll (Comparable)", cls);

        Arrays.sort(cls, new Comparator<Student>() {                          // anonymous class (Java 7 style)
            public int compare(Student a, Student b) { return a.name.compareTo(b.name); }
        });
        print("Sorted by name (Comparator)", cls);

        Arrays.sort(cls, Comparator.comparingDouble((Student s) -> s.cgpa).reversed().thenComparing(s -> s.name));   // Java 8
        print("Sorted by CGPA high-to-low, then name", cls);

        System.out.println("Topper: " + cls[0].name);
        double sum = 0;
        int fromNadiad = 0;
        for (Student s : cls) { sum += s.cgpa; if (s.city.equals("Nadiad")) fromNadiad++; }
        System.out.printf("Class average CGPA %.2f, students from Nadiad: %d%n", sum / cls.length, fromNadiad);

        Student found = null;
        for (Student s : cls) if (s.roll == 110) found = s;
        System.out.println("Search roll 110: " + found);
    }

    static void print(String title, Student[] arr) {
        System.out.println(title + ":");
        for (Student s : arr) System.out.println("  " + s);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P05_ArrayOfObjects
--------------------------------------------------------------------------------
new Student[3] -> [null, null, null]
Sorted by roll (Comparable):
  101 Asha     9.12 Nadiad
  103 Mehul    9.12 Nadiad
  105 Karan    8.45 Anand
  108 Nisha    6.95 Anand
  110 Diya     7.80 Vadodara
Sorted by name (Comparator):
  101 Asha     9.12 Nadiad
  110 Diya     7.80 Vadodara
  105 Karan    8.45 Anand
  103 Mehul    9.12 Nadiad
  108 Nisha    6.95 Anand
Sorted by CGPA high-to-low, then name:
  101 Asha     9.12 Nadiad
  103 Mehul    9.12 Nadiad
  105 Karan    8.45 Anand
  110 Diya     7.80 Vadodara
  108 Nisha    6.95 Anand
Topper: Asha
Class average CGPA 8.29, students from Nadiad: 2
Search roll 110: 110 Diya     7.80 Vadodara
*/
