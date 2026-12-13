# Unit 12 (extra): Generics and Collections

**Author:** sandeeprsuthar

**Why this extra chapter:** Generic classes and methods, bounded types and wildcards, List, Set, Map, Queue/Deque/PriorityQueue, Iterator/Enumeration, Comparable/Comparator. Lab experiment 4 asks for a generic class.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_GenericClassesAndMethods](src/unit12/P01_GenericClassesAndMethods.java) | Generics (Lab 4): write a class or method ONCE and use it safely with many types |  |
| [P02_Lists](src/unit12/P02_Lists.java) | List: an ORDERED collection that allows duplicates and access by index |  |
| [P03_Sets](src/unit12/P03_Sets.java) | Set: a collection with NO duplicates |  |
| [P04_Maps](src/unit12/P04_Maps.java) | Map: key -> value pairs; keys are unique |  |
| [P05_QueuesAndDeques](src/unit12/P05_QueuesAndDeques.java) | Queue, Deque and PriorityQueue |  |
| [P06_IteratorComparatorSorting](src/unit12/P06_IteratorComparatorSorting.java) | Iterator, Enumeration, Comparable and Comparator |  |
| [P07_InventoryManagement](src/unit12/P07_InventoryManagement.java) | A shop's inventory built on a GENERIC repository and several collections | Real world |

## Run from the command line

From this folder (`unit-12-generics-collections`):

```bash
javac -d out src/unit12/*.java
java -cp out unit12.P01_GenericClassesAndMethods
```

Single-file programs can also run directly (Java 11+): `java src/unit12/P01_GenericClassesAndMethods.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
