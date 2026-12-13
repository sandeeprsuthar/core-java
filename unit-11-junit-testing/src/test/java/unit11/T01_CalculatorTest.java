package unit11;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * T01 - Lab experiment 5: the first JUnit test class. Basic test cases and the Assert class.
 *
 *   @Test marks a test method. Each test: ARRANGE (create objects) -> ACT (call the method) -> ASSERT (check).
 *   assertEquals(expected, actual)        assertEquals(expected, actual, delta) for doubles
 *   assertTrue / assertFalse               assertNotNull / assertNotEquals
 *   assertThrows(Exception.class, code)   the code must throw that exception
 * A test PASSES when no assertion fails.
 *
 * @author sandeeprsuthar
 */
class T01_CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void addsTwoNumbers() {
        assertEquals(5, calc.add(2, 3));
        assertEquals(-1, calc.add(2, -3));
        assertEquals(0, calc.add(0, 0));
    }

    @Test
    void subtracts() {
        assertEquals(7, calc.subtract(10, 3), "10 - 3 should be 7");    // the message is shown only when it fails
    }

    @Test
    void multiplyDoesNotOverflow() {
        assertEquals(4_000_000_000L, calc.multiply(2_000_000, 2_000));
    }

    @Test
    void dividesDecimals() {
        assertEquals(3.333, calc.divide(10, 3), 0.001);                   // doubles need a tolerance (delta)
    }

    @Test
    void divideByZeroThrows() {
        ArithmeticException e = assertThrows(ArithmeticException.class, () -> calc.divide(5, 0));
        assertEquals("Cannot divide by zero", e.getMessage());
    }

    @Test
    void evenAndOdd() {
        assertTrue(calc.isEven(42));
        assertFalse(calc.isEven(7));
        assertTrue(calc.isEven(0));
        assertFalse(calc.isEven(-3));
    }

    @Test
    void squareRootOfNegativeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> calc.squareRoot(-9));
        assertEquals(12.0, calc.squareRoot(144));
    }

    @Test
    void percentageHandlesZeroWhole() {
        assertEquals(75.0, calc.percentage(30, 40));
        assertEquals(0.0, calc.percentage(5, 0));
        assertNotEquals(100.0, calc.percentage(1, 3));
        assertNotNull(calc);
    }
}

/*
=================================== OUTPUT ===================================
Command: mvn test -Dtest=T01_CalculatorTest   (or right-click the class > Run in IntelliJ/NetBeans)
--------------------------------------------------------------------------------
.
+-- JUnit Platform Suite [OK]
'-- JUnit Jupiter [OK]
  '-- T01_CalculatorTest [OK]
    +-- divideByZeroThrows() [OK]
    +-- addsTwoNumbers() [OK]
    +-- squareRootOfNegativeIsRejected() [OK]
    +-- evenAndOdd() [OK]
    +-- percentageHandlesZeroWhole() [OK]
    +-- dividesDecimals() [OK]
    +-- subtracts() [OK]
    '-- multiplyDoesNotOverflow() [OK]
Test run finished after 103 ms
[         3 containers found      ]
[         3 containers started    ]
[         3 containers successful ]
[         8 tests found           ]
[         8 tests started         ]
[         8 tests successful      ]
*/
