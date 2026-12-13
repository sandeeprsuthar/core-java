# Unit 5: Exception Handling

**Author:** sandeeprsuthar

**Syllabus topics:** Benefits and classification of exceptions, Throwable hierarchy, checked and unchecked exceptions, try, catch, throw, throws and finally, re-throwing, exception specification, built-in exceptions, user-defined exception subclasses (plus try-with-resources).

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

> P12 reads from the keyboard.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_WhyExceptionHandling](src/unit05/P01_WhyExceptionHandling.java) | Benefits of exception handling |  |
| [P02_ExceptionHierarchy](src/unit05/P02_ExceptionHierarchy.java) | Classification of exceptions and the Throwable hierarchy |  |
| [P03_TryCatchMultiple](src/unit05/P03_TryCatchMultiple.java) | Try with multiple catch blocks, multi-catch (Java 7) and nested try |  |
| [P04_FinallyBlock](src/unit05/P04_FinallyBlock.java) | Finally: runs whether an exception happens or not - used to release resources (close files, database connections,... |  |
| [P05_ThrowAndThrows](src/unit05/P05_ThrowAndThrows.java) | Throw and throws |  |
| [P06_CheckedVsUnchecked](src/unit05/P06_CheckedVsUnchecked.java) | Checked vs unchecked exceptions |  |
| [P07_RethrowAndChaining](src/unit05/P07_RethrowAndChaining.java) | Re-throwing exceptions and exception chaining (wrapping with a cause) |  |
| [P08_BuiltInExceptions](src/unit05/P08_BuiltInExceptions.java) | A tour of Java's built-in exceptions: each one is triggered on purpose and caught, with the real message the JVM... |  |
| [P09_UserDefinedExceptions](src/unit05/P09_UserDefinedExceptions.java) | Creating and using your own exception subclasses: a bank account |  |
| [P10_TryWithResources](src/unit05/P10_TryWithResources.java) | Try-with-resources (Java 7): any AutoCloseable declared in try ( ... ) is closed automatically, in REVERSE order,... |  |
| [P11_OrderValidation](src/unit05/P11_OrderValidation.java) | E-commerce order validation with a custom exception HIERARCHY | Real world |
| [P12_RobustInputReader](src/unit05/P12_RobustInputReader.java) | A robust console form that never crashes on bad input | Real world |

## Run from the command line

From this folder (`unit-05-exception-handling`):

```bash
javac -d out src/unit05/*.java
java -cp out unit05.P01_WhyExceptionHandling
```

Single-file programs can also run directly (Java 11+): `java src/unit05/P01_WhyExceptionHandling.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
