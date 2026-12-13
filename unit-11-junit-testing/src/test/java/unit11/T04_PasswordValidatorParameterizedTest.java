package unit11;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * T04 - Parameterized tests: ONE test method runs many times with different data.
 *   @ValueSource(strings = {...})   one argument per run
 *   @CsvSource({"input, expected"}) several arguments per run (a test table)
 *   @NullAndEmptySource             adds null and "" as inputs
 * Saves writing the same test 10 times, and the report shows every case separately.
 *
 * @author sandeeprsuthar
 */
@DisplayName("PasswordValidator")
class T04_PasswordValidatorParameterizedTest {

    private final PasswordValidator v = new PasswordValidator();

    @ParameterizedTest(name = "valid: {0}")
    @ValueSource(strings = {"Java@2026", "S@ndeep#99", "Ddu!Nadiad1", "Ab1$abcd"})
    void validPasswords(String p) {
        assertTrue(v.isValid(p));
    }

    @ParameterizedTest(name = "invalid: \"{0}\"")
    @NullAndEmptySource
    @ValueSource(strings = {"short1!", "alllowercase1!", "ALLUPPER1!", "NoDigits!!", "NoSpecial123", "Has Space1!", "Waytoolong@123456789012"})
    void invalidPasswords(String p) {
        assertFalse(v.isValid(p));
    }

    @ParameterizedTest(name = "\"{0}\" -> first problem: {1}")
    @CsvSource({
        "abc,              length must be 8-20",
        "abcdefgh1!,       needs an upper-case letter",
        "ABCDEFGH1!,       needs a lower-case letter",
        "Abcdefgh!,        needs a digit",
        "Abcdefgh1,        needs a special character"
    })
    void reportsTheRightProblem(String password, String expectedProblem) {
        assertEquals(expectedProblem, v.problems(password).get(0));
    }

    @ParameterizedTest(name = "strength of \"{0}\" is {1}")
    @CsvSource({"abc, 0", "abcdefgh, 1", "Abcdefgh, 2", "Abcdefgh1, 3", "Abcdefgh1!, 4", "Abcdefgh1!xyz, 5"})
    void strength(String password, int expected) {
        assertEquals(expected, v.strength(password));
    }
}

/*
=================================== OUTPUT ===================================
Command: mvn test -Dtest=T04_PasswordValidatorParameterizedTest   (or right-click the class > Run in IntelliJ/NetBeans)
--------------------------------------------------------------------------------
.
+-- JUnit Platform Suite [OK]
'-- JUnit Jupiter [OK]
  '-- PasswordValidator [OK]
    +-- reportsTheRightProblem(String, String) [OK]
    | +-- "abc" -> first problem: length must be 8-20 [OK]
    | +-- "abcdefgh1!" -> first problem: needs an upper-case letter [OK]
    | +-- "ABCDEFGH1!" -> first problem: needs a lower-case letter [OK]
    | +-- "Abcdefgh!" -> first problem: needs a digit [OK]
    | '-- "Abcdefgh1" -> first problem: needs a special character [OK]
    +-- invalidPasswords(String) [OK]
    | +-- invalid: "null" [OK]
    | +-- invalid: "" [OK]
    | +-- invalid: "short1!" [OK]
    | +-- invalid: "alllowercase1!" [OK]
    | +-- invalid: "ALLUPPER1!" [OK]
    | +-- invalid: "NoDigits!!" [OK]
    | +-- invalid: "NoSpecial123" [OK]
    | +-- invalid: "Has Space1!" [OK]
    | '-- invalid: "Waytoolong@123456789012" [OK]
    +-- strength(String, int) [OK]
    | +-- strength of "abc" is 0 [OK]
    | +-- strength of "abcdefgh" is 1 [OK]
    | +-- strength of "Abcdefgh" is 2 [OK]
    | +-- strength of "Abcdefgh1" is 3 [OK]
    | +-- strength of "Abcdefgh1!" is 4 [OK]
    | '-- strength of "Abcdefgh1!xyz" is 5 [OK]
    '-- validPasswords(String) [OK]
      +-- valid: Java@2026 [OK]
      +-- valid: S@ndeep#99 [OK]
      +-- valid: Ddu!Nadiad1 [OK]
      '-- valid: Ab1$abcd [OK]
Test run finished after 193 ms
[         7 containers found      ]
[         7 containers started    ]
[         7 containers successful ]
[        24 tests found           ]
[        24 tests started         ]
[        24 tests successful      ]
*/
