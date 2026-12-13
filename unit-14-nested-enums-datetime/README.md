# Unit 14 (extra): Nested Classes, Enums, Date-Time, BigDecimal, Annotations

**Author:** sandeeprsuthar

**Why this extra chapter:** Static nested, inner, local and anonymous classes; enums; java.time; BigDecimal and BigInteger; built-in and custom annotations; shallow vs deep copy.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_NestedClasses](src/unit14/P01_NestedClasses.java) | Nested classes (classes inside classes) - used everywhere in GUI and collection code |  |
| [P02_Enums](src/unit14/P02_Enums.java) | Enums: a fixed set of named constants that is type-safe (better than int or String constants) |  |
| [P03_OrderStatusStateMachine](src/unit14/P03_OrderStatusStateMachine.java) | An online order's life cycle as an enum STATE MACHINE | Real world |
| [P04_DateTimeApi](src/unit14/P04_DateTimeApi.java) | The java.time API (Java 8): immutable, clear date and time classes |  |
| [P05_BigDecimalBigInteger](src/unit14/P05_BigDecimalBigInteger.java) | BigDecimal (exact decimal money) and BigInteger (integers of any size) |  |
| [P06_Annotations](src/unit14/P06_Annotations.java) | Annotations: metadata attached to code |  |
| [P07_ShallowDeepCopy](src/unit14/P07_ShallowDeepCopy.java) | Copying objects: reference copy vs shallow copy vs deep copy |  |
| [P08_LibraryFineCalculator](src/unit14/P08_LibraryFineCalculator.java) | A library fine calculator combining enums, java.time and BigDecimal | Real world |

## Run from the command line

From this folder (`unit-14-nested-enums-datetime`):

```bash
javac -d out src/unit14/*.java
java -cp out unit14.P01_NestedClasses
```

Single-file programs can also run directly (Java 11+): `java src/unit14/P01_NestedClasses.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
