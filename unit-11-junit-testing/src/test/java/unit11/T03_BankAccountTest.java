package unit11;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * T03 - Testing business rules: normal cases, boundary values and exceptions.
 *   assertAll(...) runs every check and reports ALL failures together (not just the first).
 * Good tests cover: the happy path, the edges (exactly the minimum balance), and invalid input.
 *
 * @author sandeeprsuthar
 */
@DisplayName("BankAccount rules")
class T03_BankAccountTest {

    private BankAccount acc;

    @BeforeEach
    void open() { acc = new BankAccount("SB-1001", "Sandeep", 5000); }

    @Test
    @DisplayName("a new account stores holder, number and opening balance")
    void newAccount() {
        assertAll("new account",
            () -> assertEquals("SB-1001", acc.getAccountNo()),
            () -> assertEquals("Sandeep", acc.getHolder()),
            () -> assertEquals(5000, acc.getBalance()),
            () -> assertEquals(1, acc.getStatement().size()));
    }

    @Test
    @DisplayName("deposit increases the balance")
    void deposit() {
        acc.deposit(2500);
        assertEquals(7500, acc.getBalance());
    }

    @Test
    @DisplayName("withdrawal down to exactly the minimum balance is allowed (boundary)")
    void withdrawToMinimum() {
        acc.withdraw(4000);
        assertEquals(BankAccount.MIN_BALANCE, acc.getBalance());
    }

    @Test
    @DisplayName("withdrawal below the minimum balance is refused and the balance is unchanged")
    void withdrawBelowMinimum() {
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> acc.withdraw(4000.01));
        assertTrue(e.getMessage().startsWith("Insufficient balance"));
        assertEquals(5000, acc.getBalance());
    }

    @Test
    @DisplayName("zero or negative amounts are rejected")
    void invalidAmounts() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> acc.deposit(0)),
            () -> assertThrows(IllegalArgumentException.class, () -> acc.deposit(-100)),
            () -> assertThrows(IllegalArgumentException.class, () -> acc.withdraw(-1)));
    }

    @Test
    @DisplayName("an account cannot be opened with less than the minimum")
    void openingTooLow() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("SB-2", "X", 999));
    }

    @Test
    @DisplayName("transfer moves money between accounts and records both sides")
    void transfer() {
        BankAccount other = new BankAccount("SB-1002", "Priya", 1000);
        acc.transferTo(other, 1500);
        assertAll(
            () -> assertEquals(3500, acc.getBalance()),
            () -> assertEquals(2500, other.getBalance()),
            () -> assertIterableEquals(Arrays.asList("OPEN 5000.0", "DR 1500.0"), acc.getStatement()));
    }

    @Test
    @DisplayName("the statement cannot be modified from outside")
    void statementIsReadOnly() {
        assertThrows(UnsupportedOperationException.class, () -> acc.getStatement().add("hack"));
    }
}

/*
=================================== OUTPUT ===================================
Command: mvn test -Dtest=T03_BankAccountTest   (or right-click the class > Run in IntelliJ/NetBeans)
--------------------------------------------------------------------------------
.
+-- JUnit Platform Suite [OK]
'-- JUnit Jupiter [OK]
  '-- BankAccount rules [OK]
    +-- zero or negative amounts are rejected [OK]
    +-- the statement cannot be modified from outside [OK]
    +-- an account cannot be opened with less than the minimum [OK]
    +-- a new account stores holder, number and opening balance [OK]
    +-- transfer moves money between accounts and records both sides [OK]
    +-- deposit increases the balance [OK]
    +-- withdrawal down to exactly the minimum balance is allowed (boundary) [OK]
    '-- withdrawal below the minimum balance is refused and the balance is unchanged [OK]
Test run finished after 96 ms
[         3 containers found      ]
[         3 containers started    ]
[         3 containers successful ]
[         8 tests found           ]
[         8 tests started         ]
[         8 tests successful      ]
*/
