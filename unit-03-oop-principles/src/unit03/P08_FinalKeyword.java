package unit03;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * P08 - Preventing change and inheritance with final.
 *   final variable : value cannot be re-assigned (a constant)
 *   final method   : cannot be overridden
 *   final class    : cannot be extended (e.g. String, Integer, Math)
 * Also: building an IMMUTABLE class.
 *
 * @author sandeeprsuthar
 */
public class P08_FinalKeyword {

    static class Exam {
        static final int PASSING_MARKS = 40;           // constant shared by all
        final String subject;                          // blank final: must be set in the constructor
        Exam(String subject) { this.subject = subject; }

        /** Rule that every subclass must keep exactly as it is. */
        final boolean isPass(int marks) { return marks >= PASSING_MARKS; }

        String grade(int marks) { return marks >= 75 ? "Distinction" : isPass(marks) ? "Pass" : "Fail"; }
    }

    static class PracticalExam extends Exam {
        PracticalExam(String subject) { super(subject); }
        @Override String grade(int marks) { return isPass(marks) ? "Completed" : "Repeat"; }   // allowed
        // boolean isPass(int marks) { return true; }   // ERROR: isPass(int) in Exam cannot be overridden; it is final
    }

    /** An immutable class: final class, private final fields, no setters, defensive copies. */
    static final class Certificate {
        private final String name;
        private final List<String> courses;

        Certificate(String name, List<String> courses) {
            this.name = name;
            this.courses = new ArrayList<>(courses);       // copy, so the caller cannot change our list later
        }
        String getName() { return name; }
        List<String> getCourses() { return Collections.unmodifiableList(courses); }
        Certificate withCourse(String c) {                // "changing" returns a NEW object
            List<String> copy = new ArrayList<>(courses);
            copy.add(c);
            return new Certificate(name, copy);
        }
    }
    // class FakeCertificate extends Certificate { }       // ERROR: cannot inherit from final Certificate

    public static void main(String[] args) {
        final int maxUsers = 100;
        // maxUsers = 200;                                 // ERROR: cannot assign a value to final variable
        System.out.println("final local variable maxUsers = " + maxUsers);

        final StringBuilder sb = new StringBuilder("Java");
        sb.append(" 8");                                   // the OBJECT can still change...
        // sb = new StringBuilder();                        // ...but the reference cannot be re-assigned
        System.out.println("final reference, mutable object: " + sb);

        Exam theory = new Exam("OOP");
        Exam practical = new PracticalExam("OOP Lab");
        System.out.println(theory.subject + ": 38 -> " + theory.grade(38) + ", 80 -> " + theory.grade(80));
        System.out.println(practical.subject + ": 38 -> " + practical.grade(38) + ", 80 -> " + practical.grade(80));

        List<String> list = new ArrayList<>();
        list.add("Core Java");
        Certificate c1 = new Certificate("Sandeep", list);
        list.add("Hacked course");                         // does not affect c1 (defensive copy)
        Certificate c2 = c1.withCourse("Advanced Java");
        System.out.println("c1 courses: " + c1.getCourses() + ", c2 courses: " + c2.getCourses());
        try {
            c1.getCourses().add("Free degree");
        } catch (UnsupportedOperationException e) {
            System.out.println("Changing the returned list is refused: UnsupportedOperationException");
        }
        System.out.println("Built-in final classes: String, Integer, Math, System");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P08_FinalKeyword
--------------------------------------------------------------------------------
final local variable maxUsers = 100
final reference, mutable object: Java 8
OOP: 38 -> Fail, 80 -> Distinction
OOP Lab: 38 -> Repeat, 80 -> Completed
c1 courses: [Core Java], c2 courses: [Core Java, Advanced Java]
Changing the returned list is refused: UnsupportedOperationException
Built-in final classes: String, Integer, Math, System
*/
