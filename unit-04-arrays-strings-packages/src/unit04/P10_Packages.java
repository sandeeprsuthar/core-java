package unit04;

import java.util.Date;                                // single-type import
import unit04.college.model.*;                         // import every public class of a package
import unit04.college.util.GradeUtil;
import static unit04.college.util.GradeUtil.PASS_PERCENT;   // static import of a constant
import static unit04.college.util.GradeUtil.grade;          // static import of a method

/**
 * P10 - Packages: defining, creating and accessing a package; importing; static import;
 * fully qualified names; and how the CLASSPATH finds classes.
 *
 * Folder structure must match the package name:
 *   src/unit04/college/model/Student.java   ->  package unit04.college.model;
 *   src/unit04/college/util/GradeUtil.java  ->  package unit04.college.util;
 *
 * Compile and run from the unit folder (javac -d puts each class in its package folder):
 *   javac -d out src/unit04/*.java src/unit04/college/model/*.java src/unit04/college/util/*.java
 *   java -cp out unit04.P10_Packages              (-cp / -classpath = where to look for packages)
 *   set CLASSPATH=out   (Windows)   export CLASSPATH=out   (Linux/macOS)   then: java unit04.P10_Packages
 *
 * @author sandeeprsuthar
 */
public class P10_Packages {

    public static void main(String[] args) {
        Student s = new Student("22IT001", "Sandeep", 82, 74, 91);
        System.out.println("Student class comes from package: " + Student.class.getPackage().getName());
        System.out.println("Fully qualified name: " + Student.class.getName());
        System.out.printf("%s -> %.1f%% grade %s%n", s, s.percentage(), GradeUtil.grade(s.percentage()));

        Student weak = new Student("22IT045", "Ravi", 30, 41, 35);
        System.out.printf("%s -> %.1f%% grade %s (static import: grade(..), PASS_PERCENT = %d)%n",
                weak, weak.percentage(), grade(weak.percentage()), PASS_PERCENT);

        // Two classes with the same simple name in different packages: use the fully qualified name.
        Date utilDate = new Date(0);
        java.sql.Date sqlDate = java.sql.Date.valueOf("2026-12-13");
        System.out.println("java.util.Date millis: " + utilDate.getTime() + " (" + utilDate.getClass().getName()
                + "), java.sql.Date: " + sqlDate + " (" + sqlDate.getClass().getName() + ")");

        System.out.println("\njava.lang is imported automatically: " + String.class.getName() + ", " + Math.class.getName());
        System.out.println("Package naming convention: reversed domain, e.g. com.sandeeprsuthar.college.model");
        System.out.println("Access: only PUBLIC classes/members are visible outside their package.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P10_Packages
--------------------------------------------------------------------------------
Student class comes from package: unit04.college.model
Fully qualified name: unit04.college.model.Student
Student 22IT001 Sandeep -> 82.3% grade A
Student 22IT045 Ravi -> 35.3% grade F (static import: grade(..), PASS_PERCENT = 40)
java.util.Date millis: 0 (java.util.Date), java.sql.Date: 2026-12-13 (java.sql.Date)

java.lang is imported automatically: java.lang.String, java.lang.Math
Package naming convention: reversed domain, e.g. com.sandeeprsuthar.college.model
Access: only PUBLIC classes/members are visible outside their package.
*/
