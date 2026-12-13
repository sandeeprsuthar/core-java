package unit11;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * T02 - The test life cycle (fixtures).
 *   @BeforeAll  - once before all tests (static) : open a database connection, load test data
 *   @BeforeEach - before EVERY test               : create a fresh object so tests do not affect each other
 *   @AfterEach  - after EVERY test                : clean up
 *   @AfterAll   - once after all tests (static)  : close shared resources
 *   @DisplayName gives readable names; @Order fixes the order (normally tests must not depend on order).
 *
 * The println lines show the order JUnit calls the methods.
 *
 * @author sandeeprsuthar
 */
@DisplayName("Calculator life cycle demo")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class T02_LifecycleTest {

    private Calculator calc;
    private static int testsRun;

    @BeforeAll
    static void startAll() { System.out.println(">> @BeforeAll   : connect to test database (once)"); }

    @BeforeEach
    void setUp() {
        calc = new Calculator();
        System.out.println("   @BeforeEach  : new Calculator for test #" + (testsRun + 1));
    }

    @Test
    @Order(1)
    @DisplayName("2 + 2 = 4")
    void first() {
        System.out.println("     @Test      : first");
        assertEquals(4, calc.add(2, 2));
    }

    @Test
    @Order(2)
    @DisplayName("10 - 4 = 6")
    void second() {
        System.out.println("     @Test      : second");
        assertEquals(6, calc.subtract(10, 4));
    }

    @Test
    @Order(3)
    @DisplayName("7 x 6 = 42")
    void third() {
        System.out.println("     @Test      : third");
        assertEquals(42, calc.multiply(7, 6));
    }

    @AfterEach
    void tearDown() {
        testsRun++;
        System.out.println("   @AfterEach   : clean up after test #" + testsRun);
    }

    @AfterAll
    static void endAll() { System.out.println("<< @AfterAll    : close database (" + testsRun + " tests ran)"); }
}

/*
=================================== OUTPUT ===================================
Command: mvn test -Dtest=T02_LifecycleTest   (or right-click the class > Run in IntelliJ/NetBeans)
--------------------------------------------------------------------------------
>> @BeforeAll   : connect to test database (once)
   @BeforeEach  : new Calculator for test #1
     @Test      : first
   @AfterEach   : clean up after test #1
   @BeforeEach  : new Calculator for test #2
     @Test      : second
   @AfterEach   : clean up after test #2
   @BeforeEach  : new Calculator for test #3
     @Test      : third
   @AfterEach   : clean up after test #3
<< @AfterAll    : close database (3 tests ran)
.
+-- JUnit Platform Suite [OK]
'-- JUnit Jupiter [OK]
  '-- Calculator life cycle demo [OK]
    +-- 2 + 2 = 4 [OK]
    +-- 10 - 4 = 6 [OK]
    '-- 7 x 6 = 42 [OK]
Test run finished after 106 ms
[         3 containers found      ]
[         3 containers started    ]
[         3 containers successful ]
[         3 tests found           ]
[         3 tests started         ]
[         3 tests successful      ]
*/
