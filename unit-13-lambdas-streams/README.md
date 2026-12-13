# Unit 13 (extra): Lambda Expressions and the Stream API

**Author:** sandeeprsuthar

**Why this extra chapter:** Functional interfaces, lambdas, java.util.function, method references, streams, Collectors, Optional. The course objectives mention the Stream API.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_LambdaBasics](src/unit13/P01_LambdaBasics.java) | Functional programming basics: functional interfaces and lambda expressions (Java 8) |  |
| [P02_BuiltInFunctionalInterfaces](src/unit13/P02_BuiltInFunctionalInterfaces.java) | The built-in functional interfaces of java.util.function and how to COMBINE them |  |
| [P03_MethodReferences](src/unit13/P03_MethodReferences.java) | Method references: a shorter lambda when it only calls an existing method |  |
| [P04_StreamBasics](src/unit13/P04_StreamBasics.java) | Stream processing with the Collection framework |  |
| [P05_CollectorsGrouping](src/unit13/P05_CollectorsGrouping.java) | Collectors: turning a stream into lists, sets, maps, groups, strings and statistics |  |
| [P06_OptionalClass](src/unit13/P06_OptionalClass.java) | Optional<T>: a box that may or may not contain a value - a clear alternative to returning null |  |
| [P07_EmployeeAnalytics](src/unit13/P07_EmployeeAnalytics.java) | An HR analytics dashboard written with streams, lambdas and method references | Real world |

## Run from the command line

From this folder (`unit-13-lambdas-streams`):

```bash
javac -d out src/unit13/*.java
java -cp out unit13.P01_LambdaBasics
```

Single-file programs can also run directly (Java 11+): `java src/unit13/P01_LambdaBasics.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
