# Unit 1: Introduction to Programming Language - Java

**Author:** sandeeprsuthar

**Syllabus topics:** History of Java, primitive data types, variables, constants, scope and lifetime of variables, comments, operators, operator hierarchy, expressions, type conversion and casting.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_HelloJava](src/unit01/P01_HelloJava.java) | Hello Java: the structure of a Java program, the three kinds of comments, and a short history of Java |  |
| [P02_PrimitiveDataTypes](src/unit01/P02_PrimitiveDataTypes.java) | The 8 primitive data types: size, range, default values and literal forms |  |
| [P03_VariablesConstantsScope](src/unit01/P03_VariablesConstantsScope.java) | Variables, constants, scope and lifetime |  |
| [P04_ArithmeticOperators](src/unit01/P04_ArithmeticOperators.java) | Arithmetic, assignment and increment/decrement operators |  |
| [P05_RelationalLogicalBitwise](src/unit01/P05_RelationalLogicalBitwise.java) | Relational, logical and bitwise operators |  |
| [P06_OperatorPrecedence](src/unit01/P06_OperatorPrecedence.java) | Operator precedence (hierarchy), associativity, expressions and the ternary operator |  |
| [P07_TypeConversionCasting](src/unit01/P07_TypeConversionCasting.java) | Type conversion and casting |  |
| [P08_ExpressionsAndMath](src/unit01/P08_ExpressionsAndMath.java) | Expressions and the Math class |  |
| [P09_CharAndUnicode](src/unit01/P09_CharAndUnicode.java) | The char type: characters are 16-bit Unicode numbers, so you can do arithmetic on them |  |
| [P10_ElectricityBill](src/unit01/P10_ElectricityBill.java) | Electricity bill with slab rates | Real world |
| [P11_UnitConverter](src/unit01/P11_UnitConverter.java) | Unit converter | Real world |
| [P12_SalarySlip](src/unit01/P12_SalarySlip.java) | Monthly salary slip | Real world |

## Run from the command line

From this folder (`unit-01-introduction`):

```bash
javac -d out src/unit01/*.java
java -cp out unit01.P01_HelloJava
```

Single-file programs can also run directly (Java 11+): `java src/unit01/P01_HelloJava.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
