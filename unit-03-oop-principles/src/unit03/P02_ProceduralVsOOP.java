package unit03;

/**
 * P02 - Procedural vs object-oriented programming paradigm.
 * The same problem (student results) solved in both styles.
 *
 *   Procedural: data (arrays) and functions are separate; any function can change any data.
 *   OOP       : data and the methods that use it live together in a class; data is protected.
 *
 * @author sandeeprsuthar
 */
public class P02_ProceduralVsOOP {

    // ------------------------------------------------------ PROCEDURAL STYLE
    static String[] names = {"Asha", "Bhavin", "Charmi"};
    static int[][] marks = {{78, 85, 90}, {55, 62, 48}, {91, 88, 95}};

    static double average(int[] m) {
        int s = 0;
        for (int x : m) s += x;
        return (double) s / m.length;
    }

    static void proceduralReport() {
        for (int i = 0; i < names.length; i++) {
            System.out.printf("  %-7s avg %.1f%n", names[i], average(marks[i]));
        }
    }

    // ------------------------------------------------------ OBJECT-ORIENTED STYLE
    static class Student {
        private final String name;
        private final int[] marks;

        Student(String name, int... marks) {
            for (int m : marks) if (m < 0 || m > 100) throw new IllegalArgumentException("Bad mark " + m);
            this.name = name;
            this.marks = marks.clone();
        }

        double average() {
            int s = 0;
            for (int m : marks) s += m;
            return (double) s / marks.length;
        }

        String result() { return average() >= 50 ? "PASS" : "FAIL"; }

        @Override
        public String toString() { return String.format("%-7s avg %.1f %s", name, average(), result()); }
    }

    public static void main(String[] args) {
        System.out.println("Procedural report:");
        proceduralReport();
        marks[1][0] = 555;                              // nothing stops invalid data in procedural code
        System.out.println("  After a bug sets a mark to 555, Bhavin's average = " + average(marks[1]));

        System.out.println("\nObject-oriented report:");
        Student[] students = {new Student("Asha", 78, 85, 90), new Student("Bhavin", 55, 62, 48), new Student("Charmi", 91, 88, 95)};
        for (Student s : students) System.out.println("  " + s);
        try {
            new Student("Dev", 555, 40, 60);
        } catch (IllegalArgumentException e) {
            System.out.println("  Invalid data is refused by the class itself: " + e.getMessage());
        }

        System.out.println("\n Procedural             | Object-oriented");
        System.out.println(" -----------------------+---------------------------------------");
        System.out.println(" Focus on functions     | Focus on objects (data + behaviour)");
        System.out.println(" Data is global/shared  | Data is hidden (encapsulation)");
        System.out.println(" Top-down design        | Bottom-up design");
        System.out.println(" Hard to reuse/extend   | Inheritance and polymorphism for reuse");
        System.out.println(" e.g. C                 | e.g. Java, C++, Python");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P02_ProceduralVsOOP
--------------------------------------------------------------------------------
Procedural report:
  Asha    avg 84.3
  Bhavin  avg 55.0
  Charmi  avg 91.3
  After a bug sets a mark to 555, Bhavin's average = 221.66666666666666

Object-oriented report:
  Asha    avg 84.3 PASS
  Bhavin  avg 55.0 PASS
  Charmi  avg 91.3 PASS
  Invalid data is refused by the class itself: Bad mark 555

 Procedural             | Object-oriented
 -----------------------+---------------------------------------
 Focus on functions     | Focus on objects (data + behaviour)
 Data is global/shared  | Data is hidden (encapsulation)
 Top-down design        | Bottom-up design
 Hard to reuse/extend   | Inheritance and polymorphism for reuse
 e.g. C                 | e.g. Java, C++, Python
*/
