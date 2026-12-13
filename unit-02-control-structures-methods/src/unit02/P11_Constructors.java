package unit02;

/**
 * P11 - Constructors and constructor overloading.
 *   - default constructor (no arguments)
 *   - parameterized constructors (overloaded)
 *   - copy constructor
 *   - constructor chaining with this(...)
 *   - instance initializer block (runs before the constructor body)
 *
 * @author sandeeprsuthar
 */
public class P11_Constructors {

    static class Student {
        private static int nextRoll = 1;
        private final int roll;
        private String name;
        private String branch;
        private double cgpa;

        {   // instance initializer: runs for every object, before the constructor body
            roll = nextRoll++;
        }

        Student() {
            this("Unknown");                         // chain to the next constructor
            System.out.println("   Student() finished");
        }

        Student(String name) {
            this(name, "IT", 0.0);
            System.out.println("   Student(name) finished");
        }

        Student(String name, String branch, double cgpa) {
            this.name = name;
            this.branch = branch;
            this.cgpa = cgpa;
            System.out.println("   Student(name, branch, cgpa) finished");
        }

        Student(Student other) {                     // copy constructor: a new object with the same data
            this(other.name, other.branch, other.cgpa);
            System.out.println("   copy constructor finished");
        }

        @Override
        public String toString() {
            return "Student{roll=" + roll + ", name=" + name + ", branch=" + branch + ", cgpa=" + cgpa + "}";
        }
    }

    public static void main(String[] args) {
        System.out.println("new Student():");
        Student s1 = new Student();
        System.out.println("   -> " + s1);

        System.out.println("new Student(\"Kavya\"):");
        Student s2 = new Student("Kavya");
        System.out.println("   -> " + s2);

        System.out.println("new Student(\"Rahul\", \"CE\", 8.6):");
        Student s3 = new Student("Rahul", "CE", 8.6);
        System.out.println("   -> " + s3);

        System.out.println("new Student(s3) - copy:");
        Student s4 = new Student(s3);
        System.out.println("   -> " + s4);
        System.out.println("s3 == s4 ? " + (s3 == s4) + " (two different objects)");

        System.out.println("\nRules:");
        System.out.println(" * A constructor has the class name and no return type.");
        System.out.println(" * If you write no constructor, Java adds an empty default one.");
        System.out.println(" * If you write any constructor, the default one is NOT added.");
        System.out.println(" * this(...) must be the first statement in a constructor.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P11_Constructors
--------------------------------------------------------------------------------
new Student():
   Student(name, branch, cgpa) finished
   Student(name) finished
   Student() finished
   -> Student{roll=1, name=Unknown, branch=IT, cgpa=0.0}
new Student("Kavya"):
   Student(name, branch, cgpa) finished
   Student(name) finished
   -> Student{roll=2, name=Kavya, branch=IT, cgpa=0.0}
new Student("Rahul", "CE", 8.6):
   Student(name, branch, cgpa) finished
   -> Student{roll=3, name=Rahul, branch=CE, cgpa=8.6}
new Student(s3) - copy:
   Student(name, branch, cgpa) finished
   copy constructor finished
   -> Student{roll=4, name=Rahul, branch=CE, cgpa=8.6}
s3 == s4 ? false (two different objects)

Rules:
 * A constructor has the class name and no return type.
 * If you write no constructor, Java adds an empty default one.
 * If you write any constructor, the default one is NOT added.
 * this(...) must be the first statement in a constructor.
*/
