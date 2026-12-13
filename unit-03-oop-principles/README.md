# Unit 3: Object Oriented Programming Principles

**Author:** sandeeprsuthar

**Syllabus topics:** OOP concepts, classes and objects, data abstraction, encapsulation, inheritance, polymorphism, procedural vs object-oriented paradigm, inheritance types, super and subclasses, member access rules, super keyword, final classes and methods, the Object class, dynamic binding, method overriding, abstract classes, interfaces vs abstract classes, extending interfaces.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_ClassesAndObjects](src/unit03/P01_ClassesAndObjects.java) | Classes and objects |  |
| [P02_ProceduralVsOOP](src/unit03/P02_ProceduralVsOOP.java) | Procedural vs object-oriented programming paradigm |  |
| [P03_Encapsulation](src/unit03/P03_Encapsulation.java) | Encapsulation: keep fields private and expose controlled access through methods |  |
| [P04_DataAbstraction](src/unit03/P04_DataAbstraction.java) | Data abstraction: show WHAT an object does, hide HOW it does it |  |
| [P05_InheritanceTypes](src/unit03/P05_InheritanceTypes.java) | Types of inheritance (IS-A relationship, keyword extends) |  |
| [P06_SuperKeyword](src/unit03/P06_SuperKeyword.java) | The super keyword and the order of constructor calls |  |
| [P07_InheritanceAccessRules](src/unit03/P07_InheritanceAccessRules.java) | Member access rules in inheritance |  |
| [P08_FinalKeyword](src/unit03/P08_FinalKeyword.java) | Preventing change and inheritance with final |  |
| [P09_ObjectClassMethods](src/unit03/P09_ObjectClassMethods.java) | Java.lang.Object: the parent of every class, and its important methods |  |
| [P10_OverridingDynamicBinding](src/unit03/P10_OverridingDynamicBinding.java) | Polymorphism: method overriding and dynamic binding (runtime polymorphism) |  |
| [P11_AbstractClassPayroll](src/unit03/P11_AbstractClassPayroll.java) | Abstract classes and abstract methods: a payroll system |  |
| [P12_Interfaces](src/unit03/P12_Interfaces.java) | Interfaces: defining, implementing, multiple interfaces, interface references, constants, default methods and static... |  |
| [P13_InterfaceVsAbstractClass](src/unit03/P13_InterfaceVsAbstractClass.java) | Extending interfaces, and interface vs abstract class |  |
| [P14_LibraryManagement](src/unit03/P14_LibraryManagement.java) | Library management system | Real world |
| [P15_ShoppingCartDiscounts](src/unit03/P15_ShoppingCartDiscounts.java) | Shopping cart with different discount rules (polymorphism through an interface) | Real world |
| [P16_ParkingLotSystem](src/unit03/P16_ParkingLotSystem.java) | Multi-level parking lot | Real world |

## Run from the command line

From this folder (`unit-03-oop-principles`):

```bash
javac -d out src/unit03/*.java
java -cp out unit03.P01_ClassesAndObjects
```

Single-file programs can also run directly (Java 11+): `java src/unit03/P01_ClassesAndObjects.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
