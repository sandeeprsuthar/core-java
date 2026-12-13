package unit01;

/**
 * P01 - Hello Java: the structure of a Java program, the three kinds of comments,
 * and a short history of Java.
 *
 * @author sandeeprsuthar
 */
public class P01_HelloJava {

    // 1) Single-line comment: ignored by the compiler.

    /* 2) Multi-line comment:
          useful for longer notes. */

    /**
     * 3) Documentation (Javadoc) comment: the javadoc tool turns it into HTML documentation.
     *
     * @param args command-line arguments (not used here)
     */
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
        System.out.println("Every Java program starts from: public static void main(String[] args)");
        System.out.println();

        String[][] history = {
            {"1991", "James Gosling's team at Sun starts the 'Green Project' (language named Oak)"},
            {"1995", "Renamed Java; 'Write Once, Run Anywhere' with the JVM"},
            {"1996", "JDK 1.0 released"},
            {"2004", "Java 5: generics, enums, autoboxing, enhanced for loop"},
            {"2010", "Oracle acquires Sun Microsystems"},
            {"2014", "Java 8: lambdas and the Stream API"},
            {"2018", "Java 11 (LTS): new release every 6 months from now on"},
            {"2021", "Java 17 (LTS): records, sealed classes, text blocks"},
            {"2023", "Java 21 (LTS): virtual threads, pattern matching for switch"},
        };
        System.out.println("A short history of Java");
        for (String[] h : history) {
            System.out.printf("  %s  %s%n", h[0], h[1]);
        }

        System.out.println();
        System.out.println("How it runs: Hello.java --javac--> Hello.class (bytecode) --JVM--> any OS");
        System.out.println("Running on Java " + System.getProperty("java.version")
                + " / " + System.getProperty("os.name"));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P01_HelloJava
--------------------------------------------------------------------------------
Hello, Java!
Every Java program starts from: public static void main(String[] args)

A short history of Java
  1991  James Gosling's team at Sun starts the 'Green Project' (language named Oak)
  1995  Renamed Java; 'Write Once, Run Anywhere' with the JVM
  1996  JDK 1.0 released
  2004  Java 5: generics, enums, autoboxing, enhanced for loop
  2010  Oracle acquires Sun Microsystems
  2014  Java 8: lambdas and the Stream API
  2018  Java 11 (LTS): new release every 6 months from now on
  2021  Java 17 (LTS): records, sealed classes, text blocks
  2023  Java 21 (LTS): virtual threads, pattern matching for switch

How it runs: Hello.java --javac--> Hello.class (bytecode) --JVM--> any OS
Running on Java 21.0.13.1 / Linux
*/
