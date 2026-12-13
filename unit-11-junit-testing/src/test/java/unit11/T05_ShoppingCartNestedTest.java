package unit11;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * T05 - Organising tests like specifications with @Nested classes ("given ... when ... then").
 * Also: @Disabled (skip a test with a reason), @Tag (group tests: run only "fast" ones),
 * @RepeatedTest, @Timeout, and assumptions (skip when a condition is not met).
 *
 * @author sandeeprsuthar
 */
@DisplayName("ShoppingCart")
class T05_ShoppingCartNestedTest {

    private ShoppingCart cart;

    @BeforeEach
    void newCart() { cart = new ShoppingCart(); }

    @Nested
    @DisplayName("when empty")
    class WhenEmpty {
        @Test @DisplayName("has no items and total 0")
        void emptyTotals() {
            assertTrue(cart.isEmpty());
            assertEquals(0, cart.total());
        }

        @Test @DisplayName("removing an item fails")
        void removeFails() {
            assertThrows(IllegalArgumentException.class, () -> cart.remove("Pen"));
        }
    }

    @Nested
    @DisplayName("with a small order (Rs. 300)")
    class SmallOrder {
        @BeforeEach
        void fill() { cart.add("Notebook", 60, 5); }

        @Test @DisplayName("charges Rs. 49 delivery")
        void delivery() { assertEquals(49, cart.delivery()); }

        @Test @DisplayName("FLAT200 gives nothing below Rs. 1000")
        void flatNotApplicable() {
            cart.applyCoupon("FLAT200");
            assertEquals(349, cart.total());
        }

        @Test @DisplayName("adding the same item again increases its quantity")
        void merge() {
            cart.add("Notebook", 60, 2);
            assertEquals(7, cart.itemCount());
        }
    }

    @Nested
    @DisplayName("with a large order (Rs. 7,500)")
    class LargeOrder {
        @BeforeEach
        void fill() { cart.add("Monitor", 7000, 1); cart.add("Mouse", 500, 1); }

        @Test @DisplayName("delivery is free")
        void freeDelivery() { assertEquals(0, cart.delivery()); }

        @Test @DisplayName("SAVE10 is capped at Rs. 500")
        void save10Cap() {
            cart.applyCoupon("SAVE10");
            assertEquals(500, cart.discount());
            assertEquals(7000, cart.total());
        }

        @Test @DisplayName("an unknown coupon is rejected")
        void badCoupon() {
            assertThrows(IllegalArgumentException.class, () -> cart.applyCoupon("FREE100"));
        }
    }

    @Tag("fast")
    @RepeatedTest(3)
    @DisplayName("subtotal is stable")
    void repeated() {
        cart.add("Pen", 10, 3);
        assertEquals(30, cart.subtotal());
    }

    @Test
    @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
    @DisplayName("total of 1,000 items is calculated within 500 ms")
    void performance() {
        for (int i = 0; i < 1000; i++) cart.add("item" + i, i, 1);
        assertEquals(499500, cart.subtotal());
    }

    @Test
    @DisplayName("runs only on a developer machine (assumption)")
    void onlyWithJava() {
        assumeTrue(System.getProperty("java.version") != null, "Java version unknown - skipping");
        assertTrue(cart.isEmpty());
    }

    @Test
    @Disabled("GST calculation not implemented yet - see issue #12")
    @DisplayName("adds 18% GST")
    void gst() {
        cart.add("Book", 100, 1);
        assertEquals(118, cart.total());          // would fail today, so it is disabled
    }
}

/*
=================================== OUTPUT ===================================
Command: mvn test -Dtest=T05_ShoppingCartNestedTest   (or right-click the class > Run in IntelliJ/NetBeans)
--------------------------------------------------------------------------------
.
+-- JUnit Platform Suite [OK]
'-- JUnit Jupiter [OK]
  '-- ShoppingCart [OK]
    +-- total of 1,000 items is calculated within 500 ms [OK]
    +-- subtotal is stable [OK]
    | +-- repetition 1 of 3 [OK]
    | +-- repetition 2 of 3 [OK]
    | '-- repetition 3 of 3 [OK]
    +-- adds 18% GST [S] GST calculation not implemented yet - see issue #12
    +-- runs only on a developer machine (assumption) [OK]
    +-- with a large order (Rs. 7,500) [OK]
    | +-- SAVE10 is capped at Rs. 500 [OK]
    | +-- an unknown coupon is rejected [OK]
    | '-- delivery is free [OK]
    +-- with a small order (Rs. 300) [OK]
    | +-- FLAT200 gives nothing below Rs. 1000 [OK]
    | +-- adding the same item again increases its quantity [OK]
    | '-- charges Rs. 49 delivery [OK]
    '-- when empty [OK]
      +-- removing an item fails [OK]
      '-- has no items and total 0 [OK]
Test run finished after 109 ms
[         7 containers found      ]
[         7 containers started    ]
[         7 containers successful ]
[        14 tests found           ]
[         1 tests skipped         ]
[        13 tests started         ]
[        13 tests successful      ]
*/
