# Unit 2: Control Structures and Methods

**Author:** sandeeprsuthar

**Syllabus topics:** Control flow statements and loops (for, while, do-while), console input and output, formatting output, constructors and methods, overloading of methods and constructors, recursion, parameter passing, static fields and methods, access control, this reference, garbage collection.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

> P05, P06, P17 and P18 read from the keyboard. P08 uses command-line arguments (`java unit02.P08_CommandLineArguments 12 45 7 x 30`).

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_IfElseAndSwitch](src/unit02/P01_IfElseAndSwitch.java) | Decision making: if, if-else, else-if ladder, nested if, switch (int and String), ternary |  |
| [P02_Loops](src/unit02/P02_Loops.java) | Loops: for, while, do-while and the enhanced for (for-each) |  |
| [P03_NestedLoopPatterns](src/unit02/P03_NestedLoopPatterns.java) | Lab experiment 1 (part 1): programs using NESTED for loops | Lab |
| [P04_BreakContinueLabels](src/unit02/P04_BreakContinueLabels.java) | Jump statements: break, continue, labelled break/continue, and return |  |
| [P05_ScannerInput](src/unit02/P05_ScannerInput.java) | Console input with java.util.Scanner: reading int, double, a word and a full line, and checking the input before... |  |
| [P06_BufferedReaderInput](src/unit02/P06_BufferedReaderInput.java) | Console input with BufferedReader (the classic, fast way) |  |
| [P07_FormattingOutput](src/unit02/P07_FormattingOutput.java) | Formatting output: printf / String.format format specifiers, DecimalFormat and NumberFormat |  |
| [P08_CommandLineArguments](src/unit02/P08_CommandLineArguments.java) | Lab experiment 2: programs using COMMAND-LINE ARGUMENTS | Lab |
| [P09_MethodsParameterPassing](src/unit02/P09_MethodsParameterPassing.java) | Methods and parameter passing |  |
| [P10_MethodOverloading](src/unit02/P10_MethodOverloading.java) | Method overloading: same method name, different parameter lists (number, type or order) |  |
| [P11_Constructors](src/unit02/P11_Constructors.java) | Constructors and constructor overloading |  |
| [P12_Recursion](src/unit02/P12_Recursion.java) | Lab experiment 1 (part 2): RECURSION - a method that calls itself | Lab |
| [P13_StaticMembers](src/unit02/P13_StaticMembers.java) | Static fields, static methods and static blocks |  |
| [P14_AccessControl](src/unit02/P14_AccessControl.java) | Access control: public, protected, default (package-private) and private |  |
| [P15_ThisKeyword](src/unit02/P15_ThisKeyword.java) | The 'this' reference: the current object |  |
| [P16_GarbageCollection](src/unit02/P16_GarbageCollection.java) | Garbage collection: Java frees memory automatically |  |
| [P17_ATMMenu](src/unit02/P17_ATMMenu.java) | ATM console menu | Real world |
| [P18_NumberGuessingGame](src/unit02/P18_NumberGuessingGame.java) | Number guessing game | Real world |

## Run from the command line

From this folder (`unit-02-control-structures-methods`):

```bash
javac -d out src/unit02/*.java src/unit02/*/*.java
java -cp out unit02.P01_IfElseAndSwitch
```

Single-file programs can also run directly (Java 11+): `java src/unit02/P01_IfElseAndSwitch.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
