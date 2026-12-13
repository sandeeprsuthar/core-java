# Unit 4: Arrays, String and Packages

**Author:** sandeeprsuthar

**Syllabus topics:** 1-D, 2-D and N-dimensional arrays, jagged arrays, arrays of objects, String, StringBuffer, StringTokenizer, defining/creating/accessing packages, CLASSPATH, importing packages, exploring java.util (plus wrapper classes).

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

> The package demo uses the sub-packages `unit04.college.model` and `unit04.college.util` (see P10 for the CLASSPATH commands).

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_OneDArrays](src/unit04/P01_OneDArrays.java) | One-dimensional arrays: declaring, creating, initialising, traversing and default values |  |
| [P02_ArrayAlgorithms](src/unit04/P02_ArrayAlgorithms.java) | Lab experiment 3 (arrays): searching, sorting and other common array operations, written by hand and with... | Lab |
| [P03_TwoDArrays](src/unit04/P03_TwoDArrays.java) | Two-dimensional arrays (matrices): an array of arrays, accessed with [row][column]. Matrix addition, multiplication,... |  |
| [P04_NDAndJaggedArrays](src/unit04/P04_NDAndJaggedArrays.java) | N-dimensional arrays and jagged arrays |  |
| [P05_ArrayOfObjects](src/unit04/P05_ArrayOfObjects.java) | Arrays of objects: create, fill, search and sort them (Comparable and Comparator) |  |
| [P06_StringBasics](src/unit04/P06_StringBasics.java) | The String class: creation, the string pool, immutability, == vs equals, and common methods |  |
| [P07_StringPrograms](src/unit04/P07_StringPrograms.java) | Classic string programs used in real applications and interviews |  |
| [P08_StringBufferAndBuilder](src/unit04/P08_StringBufferAndBuilder.java) | Lab experiment 3 (StringBuffer): a MUTABLE sequence of characters | Lab |
| [P09_StringTokenizer](src/unit04/P09_StringTokenizer.java) | Java.util.StringTokenizer: breaks a string into tokens using delimiter characters |  |
| [P10_Packages](src/unit04/P10_Packages.java) | Packages: defining, creating and accessing a package; importing; static import; fully qualified names; and how the... |  |
| [P11_JavaUtilTour](src/unit04/P11_JavaUtilTour.java) | Exploring java.util: the most used utility classes in one place |  |
| [P12_WrapperClasses](src/unit04/P12_WrapperClasses.java) | Wrapper classes, autoboxing and unboxing (an extra topic used everywhere with collections) |  |
| [P13_Lab4GenericInheritanceInterfacePackage](src/unit04/P13_Lab4GenericInheritanceInterfacePackage.java) | Lab experiment 4: one program that uses a GENERIC class, INHERITANCE, an INTERFACE and a PACKAGE | Lab |
| [P14_StudentResultSystem](src/unit04/P14_StudentResultSystem.java) | Semester result system using parallel arrays and a 2-D marks array | Real world |
| [P15_TextUtilities](src/unit04/P15_TextUtilities.java) | Small text utilities built with String, StringBuilder and char arrays | Real world |

## Run from the command line

From this folder (`unit-04-arrays-strings-packages`):

```bash
javac -d out src/unit04/*.java src/unit04/college/model/*.java src/unit04/college/util/*.java
java -cp out unit04.P01_OneDArrays
```

Single-file programs can also run directly (Java 11+): `java src/unit04/P01_OneDArrays.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
