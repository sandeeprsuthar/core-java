package unit04;

/**
 * P06 - The String class: creation, the string pool, immutability, == vs equals, and common methods.
 *
 * @author sandeeprsuthar
 */
public class P06_StringBasics {

    public static void main(String[] args) {
        String s1 = "Java";                  // literal: stored in the String pool and shared
        String s2 = "Java";
        String s3 = new String("Java");      // new: a separate object on the heap
        System.out.println("s1 == s2       : " + (s1 == s2) + "  (same pooled object)");
        System.out.println("s1 == s3       : " + (s1 == s3) + " (different objects)");
        System.out.println("s1.equals(s3)  : " + s1.equals(s3) + "  (same characters)  -> always compare text with equals()");
        System.out.println("s3.intern() == s1 : " + (s3.intern() == s1));

        String course = "core";
        course.toUpperCase();                // result ignored: strings never change (immutable)
        System.out.println("\nAfter course.toUpperCase() without assignment: " + course);
        course = course.toUpperCase();       // a NEW string is created and assigned
        System.out.println("After course = course.toUpperCase(): " + course);

        String t = "  Object Oriented Programming using Java  ";
        String s = t.trim();
        System.out.println("\nText: \"" + s + "\"");
        System.out.println("length()                 = " + s.length());
        System.out.println("charAt(7)                = " + s.charAt(7));
        System.out.println("indexOf(\"Java\")          = " + s.indexOf("Java"));
        System.out.println("lastIndexOf('g')         = " + s.lastIndexOf('g'));
        System.out.println("substring(7, 15)         = " + s.substring(7, 15));
        System.out.println("contains(\"using\")        = " + s.contains("using"));
        System.out.println("startsWith(\"Object\")     = " + s.startsWith("Object") + ", endsWith(\"Java\") = " + s.endsWith("Java"));
        System.out.println("toLowerCase()            = " + s.toLowerCase());
        System.out.println("replace(' ', '_')        = " + s.replace(' ', '_'));
        System.out.println("split(\" \").length        = " + s.split(" ").length);
        System.out.println("equalsIgnoreCase         = " + "JAVA".equalsIgnoreCase("java"));
        System.out.println("compareTo(\"apple\",\"banana\") = " + "apple".compareTo("banana") + " (negative: comes first)");
        System.out.println("isEmpty() on \"\"          = " + "".isEmpty());
        System.out.println("String.join(\", \", ...)   = " + String.join(", ", "C", "C++", "Java"));
        System.out.println("String.valueOf(3.14)     = " + String.valueOf(3.14) + " (number -> text)");
        System.out.println("toCharArray()[0]         = " + s.toCharArray()[0]);
        System.out.println("concat and +             = " + "Hello".concat(" ") + "World" + '!' + 2026);
        System.out.println("1 + 2 + \"3\" + 4 + 5     = " + (1 + 2 + "3" + 4 + 5) + "  (left to right: numbers add until a String appears)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P06_StringBasics
--------------------------------------------------------------------------------
s1 == s2       : true  (same pooled object)
s1 == s3       : false (different objects)
s1.equals(s3)  : true  (same characters)  -> always compare text with equals()
s3.intern() == s1 : true

After course.toUpperCase() without assignment: core
After course = course.toUpperCase(): CORE

Text: "Object Oriented Programming using Java"
length()                 = 38
charAt(7)                = O
indexOf("Java")          = 34
lastIndexOf('g')         = 32
substring(7, 15)         = Oriented
contains("using")        = true
startsWith("Object")     = true, endsWith("Java") = true
toLowerCase()            = object oriented programming using java
replace(' ', '_')        = Object_Oriented_Programming_using_Java
split(" ").length        = 5
equalsIgnoreCase         = true
compareTo("apple","banana") = -1 (negative: comes first)
isEmpty() on ""          = true
String.join(", ", ...)   = C, C++, Java
String.valueOf(3.14)     = 3.14 (number -> text)
toCharArray()[0]         = O
concat and +             = Hello World!2026
1 + 2 + "3" + 4 + 5     = 3345  (left to right: numbers add until a String appears)
*/
