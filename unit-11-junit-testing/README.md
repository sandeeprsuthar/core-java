# Unit 11: Java Unit Testing - JUnit

**Author:** sandeeprsuthar

**Syllabus topics:** Types of testing, test driven development, the Assertions (Assert) class, test cases.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [T01_CalculatorTest](src/test/java/unit11/T01_CalculatorTest.java) | Lab experiment 5: the first JUnit test class | Lab |
| [T02_LifecycleTest](src/test/java/unit11/T02_LifecycleTest.java) | The test life cycle (fixtures) |  |
| [T03_BankAccountTest](src/test/java/unit11/T03_BankAccountTest.java) | Testing business rules: normal cases, boundary values and exceptions |  |
| [T04_PasswordValidatorParameterizedTest](src/test/java/unit11/T04_PasswordValidatorParameterizedTest.java) | Parameterized tests: ONE test method runs many times with different data |  |
| [T05_ShoppingCartNestedTest](src/test/java/unit11/T05_ShoppingCartNestedTest.java) | Organising tests like specifications with @Nested classes ("given ... when ... then") |  |
| [T06_GradeCalculatorTddTest](src/test/java/unit11/T06_GradeCalculatorTddTest.java) | TEST DRIVEN DEVELOPMENT (TDD): write the test FIRST, then just enough code to pass it |  |
| [T07_TextUtilsAssertionsTest](src/test/java/unit11/T07_TextUtilsAssertionsTest.java) | More of the Assertions class: arrays, collections, references, null, timeouts and fail() |  |

## Classes under test (`src/main/java/unit11`)

| Class | Used by | Rules it implements |
|---|---|---|
| Calculator | T01, T02 | arithmetic, divide-by-zero and negative square root errors |
| BankAccount | T03 | minimum balance Rs. 1000, positive amounts, transfers, read-only statement |
| PasswordValidator | T04 | 8-20 chars, upper, lower, digit, special, no spaces; strength 0-5 |
| ShoppingCart | T05 | coupons SAVE10 (max Rs. 500) and FLAT200, free delivery from Rs. 499 |
| GradeCalculator | T06 | built with TDD: grades, grade points, SGPA |
| TextUtils | T07 | palindrome, split words, sorted unique, initials |

## Types of testing (theory)

| Type | Who / when | Example in this project |
|---|---|---|
| Unit testing | developer, every change | each T0x class tests ONE class |
| Integration testing | after units work | BankAccount.transferTo uses two accounts together (T03) |
| System testing | whole application | running the full app (e.g. unit 9 P09 report) |
| Acceptance testing | client / user | "a student can register only with a valid password" |
| Regression testing | after every change | re-running all 89 tests with `mvn test` |
| White-box / black-box | knows the code / only inputs and outputs | T06 step tests / T04 parameterized inputs |

## Test Driven Development (TDD)

**RED** (write a failing test), then **GREEN** (write the simplest code that passes), then **REFACTOR** (clean up while the tests stay green). `T06_GradeCalculatorTddTest` documents each step used to build `GradeCalculator`.

## Run the tests

* **Maven:** `mvn test` (all classes) or `mvn test -Dtest=T03_BankAccountTest`
* **IntelliJ IDEA:** File > Open > select this folder (it is a Maven project). Right-click `src/test/java` > **Run 'All Tests'**, or click the green arrow next to a test class or method.
* **NetBeans:** File > Open Project > select this folder. Right-click the project > **Test** (Alt+F6), or right-click a test class > **Test File** (Ctrl+F6).

Result of all classes together: **89 tests successful, 2 skipped (@Disabled on purpose), 0 failed**.

To see what a FAILING test looks like, remove the `@Disabled` line from `deliberatelyFailing()` in T07 and run it again. You will get `expected: <SS> but was: <SRS>`.
