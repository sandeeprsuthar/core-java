# Core Java: Object Oriented Programming using Java

**Author:** sandeeprsuthar
**Syllabus:** B.Tech IT Semester III, Object Oriented Programming using Java (PCC-CS503), Dharmsinh Desai University, Nadiad

There are **170 practical programs** organised by unit. Each unit goes from basic to advanced and ends with real-world programs.
Every program ends with an **`OUTPUT` comment block** that shows exactly what it printed when it was run.
GUI programs also have screenshots. Units 1-11 follow the syllabus. Units 12-16 add chapters the syllabus leaves out.

## Units

| Unit | Topic | Programs | |
|---|---|---|---|
| Unit 1 | [Introduction to Programming Language - Java](unit-01-introduction/) | 12 | syllabus |
| Unit 2 | [Control Structures and Methods](unit-02-control-structures-methods/) | 18 | syllabus |
| Unit 3 | [Object Oriented Programming Principles](unit-03-oop-principles/) | 16 | syllabus |
| Unit 4 | [Arrays, String and Packages](unit-04-arrays-strings-packages/) | 15 | syllabus |
| Unit 5 | [Exception Handling](unit-05-exception-handling/) | 12 | syllabus |
| Unit 6 | [Multithreading](unit-06-multithreading/) | 14 | syllabus |
| Unit 7 | [Getting Started with Graphic Programming (AWT and events)](unit-07-awt-events/) | 10 | syllabus |
| Unit 8 | [Creating User Interface and Advanced Graphics](unit-08-awt-components-graphics/) | 13 | syllabus |
| Unit 9 | [Input and Output](unit-09-input-output/) | 11 | syllabus |
| Unit 10 | [Network Programming](unit-10-network-programming/) | 9 | syllabus |
| Unit 11 | [Java Unit Testing - JUnit](unit-11-junit-testing/) | 7 | syllabus |
| Unit 12 (extra) | [Generics and Collections](unit-12-generics-collections/) | 7 | extra |
| Unit 13 (extra) | [Lambda Expressions and the Stream API](unit-13-lambdas-streams/) | 7 | extra |
| Unit 14 (extra) | [Nested Classes, Enums, Date-Time, BigDecimal, Annotations](unit-14-nested-enums-datetime/) | 8 | extra |
| Unit 15 (extra) | [Modern Java 17 to 21](unit-15-modern-java-17-21/) | 6 | extra |
| Unit 16 (extra) | [Swing Basics](unit-16-swing-basics/) | 5 | extra |

## Lab experiments (List of Experiments)

| Lab | Experiment | Where |
|---|---|---|
| 1 | Programs using nested for loops and recursion | unit-02: P03_NestedLoopPatterns, P12_Recursion |
| 2 | Programs using command-line arguments | unit-02: P08_CommandLineArguments |
| 3 | Programs using arrays and the StringBuffer class | unit-04: P01-P05 (arrays), P08_StringBufferAndBuilder |
| 4 | Generic class, inheritance, interface and package | unit-04: P13_Lab4GenericInheritanceInterfacePackage (+ unit-12: P01) |
| 5 | Unit testing using JUnit | unit-11: T01-T07 |
| 6 | Frame that implements MouseListener | unit-07: P05_MouseListenerFrame |
| 7 | GUI calculator and drawing figures on a Canvas | unit-08: P11_CalculatorGridLayout, P04_CanvasShapes |
| 8 | Traffic lights and a calculator using GridBagLayout | unit-08: P12_TrafficLightGridBag, P13_CalculatorGridBag |
| 9 | Exception handling | unit-05: P01-P12 |
| 10 | Threads | unit-06: P01-P14 |
| 11 | File I/O and socket programming | unit-09: P01-P11, unit-10: P01-P09 |

## Folder structure

```
core-java/
├── README.md                  this file
├── .gitignore
├── unit-01-introduction/
│   ├── README.md              program list for the unit
│   └── src/unit01/P01_HelloJava.java ...
├── ...
├── unit-07-awt-events/        (GUI units also have screenshots/)
├── unit-09-input-output/      (data/ has the sample files)
├── unit-11-junit-testing/     Maven project: pom.xml, src/main/java, src/test/java
└── unit-16-swing-basics/
```

Each program file contains:
1. A Javadoc header that explains the concept, plus `@author sandeeprsuthar`
2. The code, with comments on the important lines
3. An `OUTPUT` block at the end. Programs that read input also list the sample input, and GUI programs name their screenshot.

## Requirements

| Software | Version | Notes |
|---|---|---|
| JDK | **17 or 21** (21 recommended) | Units 1-14 and 16 also compile with Java 8. Unit 15 needs **JDK 21** |
| IDE | IntelliJ IDEA (any edition) or Apache NetBeans | Both are free for these programs |
| Maven | only for unit 11 | Already built into IntelliJ and NetBeans |

## Run in IntelliJ IDEA

**Units 1-10 and 12-16 (plain Java):**
1. **File > Open** and select a unit folder, e.g. `unit-03-oop-principles`. Choose **Open as Project**.
2. If the `src` folder is not blue, right-click `src` > **Mark Directory as > Sources Root**.
3. **File > Project Structure > Project**: set the SDK to JDK 21 (or 17) and the language level to the SDK default.
4. Open any program and click the green **Run** arrow next to `main`. The output appears in the Run window. Compare it with the `OUTPUT` block.
5. **Program arguments** (unit 2 P08, unit 10 server/client modes): Run > Edit Configurations > *Program arguments*.
6. **Unit 9 (files):** Run > Edit Configurations > *Working directory* must be the `unit-09-input-output` folder, so that `data/` is found. This is the default when you opened that folder as the project.

You can also open the whole `core-java` folder once and mark each unit's `src` folder as a Sources Root.

**Unit 11 (JUnit):** File > Open > `unit-11-junit-testing` (IntelliJ detects `pom.xml`). Right-click `src/test/java` > **Run 'All Tests'**.

## Run in NetBeans

**Units 1-10 and 12-16:**
1. **File > New Project > Java with Ant > Java Project with Existing Sources** > Next.
2. Project name: e.g. `unit-03`. Project folder: any empty folder (NetBeans keeps its settings there).
3. **Source Package Folders > Add Folder...** and select the unit's `src` folder. Click Finish.
4. Right-click the project > **Properties > Sources**: set *Source/Binary Format* to JDK 21 (or 17).
5. Open a program and press **Shift+F6** (Run File). The output appears in the Output window.
6. Arguments and working directory: right-click the project > **Properties > Run** (*Arguments*, *Working Directory*). Unit 9 needs the working directory set to the `unit-09-input-output` folder.

**Unit 11 (JUnit):** File > Open Project > `unit-11-junit-testing` (opens as a Maven project). Press **Alt+F6** to run all tests.

## Run from the command line

```bash
cd unit-03-oop-principles
javac -d out src/unit03/*.java
java -cp out unit03.P10_OverridingDynamicBinding
```
Each unit README has the exact commands, including the package sub-folders for units 2 and 4. With Java 11+ a single-file program can also run directly: `java src/unit01/P01_HelloJava.java`.

## Notes about the OUTPUT blocks

* Programs that read from the keyboard show the sample input after each prompt. Type the same values to get the same output.
* Values that depend on your computer differ slightly: memory sizes, CPU count, timings, the current time, and the order of lines printed by threads running at the same time.
* Exception messages are from Java 21. Older versions print shorter messages.
* GUI programs were clicked and typed into by a test robot. The console lines it produced are shown, together with the screenshot.

## Upload to GitHub

Copy the `core-java` folder into your repository (for example next to `practicals/`), then:

```bash
git add core-java
git commit -m "Add Core Java practicals (units 1-16)"
git push
```

`.gitignore` already excludes compiled classes (`out/`, `target/`, `*.class`), IDE files and the files that unit 9 creates in `output/`.
