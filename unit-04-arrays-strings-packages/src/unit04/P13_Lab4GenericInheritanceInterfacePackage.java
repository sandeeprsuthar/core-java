package unit04;

import unit04.college.model.Faculty;
import unit04.college.model.Identifiable;
import unit04.college.model.Person;
import unit04.college.model.Student;
import unit04.college.util.Repository;

/**
 * P13 - Lab experiment 4: one program that uses a GENERIC class, INHERITANCE, an INTERFACE and a PACKAGE.
 *
 *   package     : unit04.college.model and unit04.college.util
 *   interface   : Identifiable (getId)
 *   inheritance : Person (abstract) <- Student, Faculty
 *   generic     : Repository<T extends Identifiable> works for Student, Faculty, Person or any Identifiable
 *
 * @author sandeeprsuthar
 */
public class P13_Lab4GenericInheritanceInterfacePackage {

    /** A local type that also implements the interface - the same generic Repository can store it. */
    static class Course implements Identifiable {
        final String code, title;
        Course(String code, String title) { this.code = code; this.title = title; }
        public String getId() { return code; }
        @Override public String toString() { return code + " " + title; }
    }

    public static void main(String[] args) {
        Repository<Student> students = new Repository<>();
        students.add(new Student("22IT001", "Sandeep", 82, 74, 91));
        students.add(new Student("22IT002", "Priya", 95, 88, 92));
        boolean dup = students.add(new Student("22IT001", "Duplicate", 10));
        System.out.println("Students: " + students.all() + " (duplicate id added? " + dup + ")");

        Repository<Faculty> faculty = new Repository<>();
        faculty.add(new Faculty("F01", "Dr. Mehta", "Java"));
        faculty.add(new Faculty("F02", "Prof. Desai", "DBMS"));
        System.out.println("Faculty : " + faculty.all());

        Repository<Course> courses = new Repository<>();
        courses.add(new Course("IT301", "Object Oriented Programming using Java"));
        System.out.println("Courses : " + courses.all());

        Repository<Person> everyone = new Repository<>();         // parent type holds both children
        for (Student s : students.all()) everyone.add(s);
        for (Faculty f : faculty.all()) everyone.add(f);
        System.out.println("\nEveryone (polymorphic role()):");
        for (Person p : everyone.all()) System.out.println("  " + p.role() + " -> " + p.getName());

        Student topper = students.findById("22IT002");
        System.out.printf("%nfindById(\"22IT002\") -> %s with %.1f%%%n", topper.getName(), topper.percentage());
        Faculty javaTeacher = faculty.findById("F01");
        System.out.println("findById(\"F01\") -> " + javaTeacher.getName() + " teaches " + javaTeacher.getSubject()
                + " (no cast needed: the generic type is Faculty)");
        // students.add(new Faculty("F03", "X", "Y"));   // ERROR: Faculty is not a Student - generics catch it at compile time
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P13_Lab4GenericInheritanceInterfacePackage
--------------------------------------------------------------------------------
Students: [Student 22IT001 Sandeep, Student 22IT002 Priya] (duplicate id added? false)
Faculty : [Faculty F01 Dr. Mehta, Faculty F02 Prof. Desai]
Courses : [IT301 Object Oriented Programming using Java]

Everyone (polymorphic role()):
  Student -> Sandeep
  Student -> Priya
  Faculty -> Dr. Mehta
  Faculty -> Prof. Desai

findById("22IT002") -> Priya with 91.7%
findById("F01") -> Dr. Mehta teaches Java (no cast needed: the generic type is Faculty)
*/
