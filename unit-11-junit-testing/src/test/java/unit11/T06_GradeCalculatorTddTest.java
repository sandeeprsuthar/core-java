package unit11;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * T06 - TEST DRIVEN DEVELOPMENT (TDD): write the test FIRST, then just enough code to pass it.
 *
 *   1. RED      write a test for the next small rule -> it fails (the code does not exist yet)
 *   2. GREEN    write the simplest code that makes it pass
 *   3. REFACTOR clean up the code; the tests prove nothing broke
 *   repeat for the next rule
 *
 * How GradeCalculator was built (each step = one test below):
 *   step 1  test: 95 -> "O"           code: return "O";                                   (fake it)
 *   step 2  test: 45 -> "C"           code: if (marks >= 90) "O" else "C"
 *   step 3  test: all grade limits    code: if-else ladder for O, A+, A, B+, B, C, F
 *   step 4  test: -1 and 101 throw    code: validation at the top
 *   step 5  test: grade points        code: second if-else ladder (duplicated!)
 *   step 6  REFACTOR                  code: one table (LIMITS/GRADES/POINTS) + index() used by both
 *   step 7  test: SGPA                code: sgpa() built on gradePoint()
 *
 * @author sandeeprsuthar
 */
@DisplayName("GradeCalculator (built test-first)")
class T06_GradeCalculatorTddTest {

    private final GradeCalculator g = new GradeCalculator();

    @Test @DisplayName("step 1: 95 is grade O")
    void step1() { assertEquals("O", g.grade(95)); }

    @Test @DisplayName("step 2: 45 is grade C")
    void step2() { assertEquals("C", g.grade(45)); }

    @ParameterizedTest(name = "step 3: {0} marks -> {1}")
    @CsvSource({"100,O", "90,O", "89,A+", "80,A+", "79,A", "70,A", "69,B+", "60,B+", "59,B", "50,B", "49,C", "40,C", "39,F", "0,F"})
    void step3(int marks, String grade) { assertEquals(grade, g.grade(marks)); }

    @ParameterizedTest(name = "step 4: {0} is rejected")
    @ValueSource(ints = {-1, 101, 500})
    void step4(int marks) { assertThrows(IllegalArgumentException.class, () -> g.grade(marks)); }

    @ParameterizedTest(name = "step 5: {0} marks -> {1} points")
    @CsvSource({"95,10", "85,9", "75,8", "65,7", "55,6", "45,5", "20,0"})
    void step5(int marks, int points) { assertEquals(points, g.gradePoint(marks)); }

    @Test @DisplayName("step 7: SGPA = sum(credit x point) / sum(credit)")
    void step7() {
        // (9x5 + 8x4 + 8x4 + 9x3 + 7x4) / 20 = 164 / 20 = 8.2
        assertEquals(8.2, g.sgpa(new int[]{82, 74, 71, 88, 68}, new int[]{5, 4, 4, 3, 4}));
        assertThrows(IllegalArgumentException.class, () -> g.sgpa(new int[]{80}, new int[]{4, 3}));
    }
}

/*
=================================== OUTPUT ===================================
Command: mvn test -Dtest=T06_GradeCalculatorTddTest   (or right-click the class > Run in IntelliJ/NetBeans)
--------------------------------------------------------------------------------
.
+-- JUnit Platform Suite [OK]
'-- JUnit Jupiter [OK]
  '-- GradeCalculator (built test-first) [OK]
    +-- step 1: 95 is grade O [OK]
    +-- step 2: 45 is grade C [OK]
    +-- step3(int, String) [OK]
    | +-- step 3: 100 marks -> O [OK]
    | +-- step 3: 90 marks -> O [OK]
    | +-- step 3: 89 marks -> A+ [OK]
    | +-- step 3: 80 marks -> A+ [OK]
    | +-- step 3: 79 marks -> A [OK]
    | +-- step 3: 70 marks -> A [OK]
    | +-- step 3: 69 marks -> B+ [OK]
    | +-- step 3: 60 marks -> B+ [OK]
    | +-- step 3: 59 marks -> B [OK]
    | +-- step 3: 50 marks -> B [OK]
    | +-- step 3: 49 marks -> C [OK]
    | +-- step 3: 40 marks -> C [OK]
    | +-- step 3: 39 marks -> F [OK]
    | '-- step 3: 0 marks -> F [OK]
    +-- step4(int) [OK]
    | +-- step 4: -1 is rejected [OK]
    | +-- step 4: 101 is rejected [OK]
    | '-- step 4: 500 is rejected [OK]
    +-- step5(int, int) [OK]
    | +-- step 5: 95 marks -> 10 points [OK]
    | +-- step 5: 85 marks -> 9 points [OK]
    | +-- step 5: 75 marks -> 8 points [OK]
    | +-- step 5: 65 marks -> 7 points [OK]
    | +-- step 5: 55 marks -> 6 points [OK]
    | +-- step 5: 45 marks -> 5 points [OK]
    | '-- step 5: 20 marks -> 0 points [OK]
    '-- step 7: SGPA = sum(credit x point) / sum(credit) [OK]
Test run finished after 168 ms
[         6 containers found      ]
[         6 containers started    ]
[         6 containers successful ]
[        27 tests found           ]
[        27 tests started         ]
[        27 tests successful      ]
*/
