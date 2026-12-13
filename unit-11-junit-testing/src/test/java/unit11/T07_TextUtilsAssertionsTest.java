package unit11;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * T07 - More of the Assertions class: arrays, collections, references, null, timeouts and fail().
 * The last test is @Disabled: remove that line and run again to SEE what a failing test report looks
 * like (expected vs actual).
 *
 * @author sandeeprsuthar
 */
@DisplayName("TextUtils and the Assertions class")
class T07_TextUtilsAssertionsTest {

    @Test @DisplayName("assertTrue / assertFalse - palindromes")
    void palindromes() {
        assertTrue(TextUtils.isPalindrome("Malayalam"));
        assertTrue(TextUtils.isPalindrome("A man, a plan, a canal: Panama"));
        assertFalse(TextUtils.isPalindrome("Java"));
        assertFalse(TextUtils.isPalindrome(null));
    }

    @Test @DisplayName("assertArrayEquals - splitting words")
    void arrays() {
        assertArrayEquals(new String[]{"Core", "Java", "Lab"}, TextUtils.splitWords("  Core   Java Lab "));
        assertArrayEquals(new String[0], TextUtils.splitWords("   "));
    }

    @Test @DisplayName("assertIterableEquals - sorted unique words")
    void collections() {
        List<String> expected = Arrays.asList("c", "java", "python");
        assertIterableEquals(expected, TextUtils.sortedUnique("Java", "python", "C", "JAVA"));
    }

    @Test @DisplayName("assertSame / assertNotSame / assertNull - references")
    void references() {
        String a = "java", b = "java", c = new String("java");
        assertSame(a, b);               // the same pooled String object
        assertNotSame(a, c);            // equal text, different objects
        assertEquals(a, c);
        assertNull(System.getProperty("no.such.property"));
    }

    @Test @DisplayName("assertTimeout - initials are computed quickly")
    void timeout() {
        String result = assertTimeout(java.time.Duration.ofMillis(200), () -> TextUtils.initials("sandeep r suthar"));
        assertEquals("SRS", result);
    }

    @Test @DisplayName("fail() - mark code that must never be reached")
    void neverReached() {
        try {
            TextUtils.splitWords(null);
        } catch (Exception e) {
            fail("splitWords(null) should return an empty array, not throw " + e);
        }
    }

    @Test
    @Disabled("Remove this line to see a FAILING test report")
    @DisplayName("deliberately wrong expectation")
    void deliberatelyFailing() {
        assertEquals("SS", TextUtils.initials("Sandeep R Suthar"), "initials of a 3-word name");
    }
}

/*
=================================== OUTPUT ===================================
Command: mvn test -Dtest=T07_TextUtilsAssertionsTest   (or right-click the class > Run in IntelliJ/NetBeans)
--------------------------------------------------------------------------------
.
+-- JUnit Platform Suite [OK]
'-- JUnit Jupiter [OK]
  '-- TextUtils and the Assertions class [OK]
    +-- assertArrayEquals - splitting words [OK]
    +-- assertTimeout - initials are computed quickly [OK]
    +-- deliberately wrong expectation [S] Remove this line to see a FAILING test report
    +-- fail() - mark code that must never be reached [OK]
    +-- assertTrue / assertFalse - palindromes [OK]
    +-- assertSame / assertNotSame / assertNull - references [OK]
    '-- assertIterableEquals - sorted unique words [OK]
Test run finished after 103 ms
[         3 containers found      ]
[         3 containers started    ]
[         3 containers successful ]
[         7 tests found           ]
[         1 tests skipped         ]
[         6 tests started         ]
[         6 tests successful      ]
*/
