# Unit 15 (extra): Modern Java 17 to 21

**Author:** sandeeprsuthar

**Why this extra chapter:** var, text blocks, switch expressions, records, sealed classes, pattern matching for instanceof and switch, record patterns, virtual threads.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

> **Needs JDK 21.** All other units also work with Java 8+.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_VarAndTextBlocks](src/unit15/P01_VarAndTextBlocks.java) | Modern Java (needs JDK 21): 'var' (Java 10) and text blocks (Java 15), plus handy newer String methods (Java 11+) |  |
| [P02_SwitchExpressions](src/unit15/P02_SwitchExpressions.java) | Switch expressions (Java 14): switch can RETURN a value, uses arrows (no fall-through, no break), several labels per... |  |
| [P03_Records](src/unit15/P03_Records.java) | Records (Java 16): immutable data classes in ONE line |  |
| [P04_SealedAndPatternMatching](src/unit15/P04_SealedAndPatternMatching.java) | Sealed classes (Java 17) and pattern matching (instanceof Java 16, switch and record patterns Java 21) |  |
| [P05_VirtualThreads](src/unit15/P05_VirtualThreads.java) | Virtual threads (Java 21): very lightweight threads managed by the JVM, not the OS |  |
| [P06_PaymentProcessingModern](src/unit15/P06_PaymentProcessingModern.java) | Payment processing written in modern Java - sealed interface + records + pattern-matching switch + streams + text block | Real world |

## Run from the command line

From this folder (`unit-15-modern-java-17-21`):

```bash
javac -d out src/unit15/*.java
java -cp out unit15.P01_VarAndTextBlocks
```

Single-file programs can also run directly (Java 11+): `java src/unit15/P01_VarAndTextBlocks.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup). Minimum Java version: **21**.
