package unit15;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * P03 - Records (Java 16): immutable data classes in ONE line.
 *   record Student(String id, String name, double cgpa) { }
 * The compiler generates: private final fields, a constructor, accessors id()/name()/cgpa(),
 * equals(), hashCode() and toString(). You can add validation (compact constructor), methods and
 * static factory methods. Compare with the ~40 lines the same class needs in Java 8 (unit 3).
 *
 * @author sandeeprsuthar
 */
public class P03_Records {

    record Student(String id, String name, double cgpa) {
        Student {                                                    // compact constructor: validation
            if (cgpa < 0 || cgpa > 10) throw new IllegalArgumentException("CGPA must be 0-10: " + cgpa);
            name = name.trim();
        }
        boolean distinction() { return cgpa >= 8.5; }               // normal methods are allowed
        static Student of(String csv) {                              // static factory
            String[] f = csv.split(",");
            return new Student(f[0], f[1], Double.parseDouble(f[2]));
        }
    }

    record Point(int x, int y) {
        double distanceTo(Point o) { return Math.hypot(x - o.x, y - o.y); }
    }

    record Range(int from, int to) {
        Range {
            if (from > to) throw new IllegalArgumentException(from + " > " + to);
        }
        boolean contains(int v) { return v >= from && v <= to; }
    }

    public static void main(String[] args) {
        var s1 = new Student("22IT001", "  Sandeep ", 8.75);
        var s2 = new Student("22IT001", "Sandeep", 8.75);
        System.out.println("toString : " + s1);
        System.out.println("accessors: " + s1.id() + " / " + s1.name() + " / " + s1.cgpa());
        System.out.println("equals   : " + s1.equals(s2) + ", same hashCode: " + (s1.hashCode() == s2.hashCode()) + ", == : " + (s1 == s2));
        Set<Student> set = new HashSet<>(List.of(s1, s2));
        System.out.println("HashSet of the two equal records has size " + set.size());

        try {
            new Student("22IT009", "X", 11.2);
        } catch (IllegalArgumentException e) {
            System.out.println("validation: " + e.getMessage());
        }

        var list = List.of(Student.of("22IT002,Priya,9.10"), Student.of("22IT003,Rahul,6.40"), s1);
        System.out.println("\nSorted by CGPA: " + list.stream().sorted(Comparator.comparingDouble(Student::cgpa).reversed()).map(Student::name).toList());
        System.out.println("Distinction  : " + list.stream().filter(Student::distinction).map(Student::name).toList());

        var a = new Point(0, 0);
        var b = new Point(3, 4);
        System.out.println("\n" + a + " to " + b + " distance = " + a.distanceTo(b));
        var passBand = new Range(40, 100);
        System.out.println(passBand + " contains 39? " + passBand.contains(39) + ", 72? " + passBand.contains(72));
        System.out.println("Records are final and their fields cannot be changed (no setters).");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit15.P03_Records
--------------------------------------------------------------------------------
toString : Student[id=22IT001, name=Sandeep, cgpa=8.75]
accessors: 22IT001 / Sandeep / 8.75
equals   : true, same hashCode: true, == : false
HashSet of the two equal records has size 1
validation: CGPA must be 0-10: 11.2

Sorted by CGPA: [Priya, Sandeep, Rahul]
Distinction  : [Priya, Sandeep]

Point[x=0, y=0] to Point[x=3, y=4] distance = 5.0
Range[from=40, to=100] contains 39? false, 72? true
Records are final and their fields cannot be changed (no setters).
*/
