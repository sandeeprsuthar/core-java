package unit05;

/**
 * P09 - Creating and using your own exception subclasses: a bank account.
 *   InsufficientFundsException  (checked: caller must deal with it)
 *   InvalidAmountException      (unchecked: a programming/input error)
 *   AccountFrozenException      (checked)
 * Custom exceptions can carry extra data (here: how much money is missing).
 *
 * @author sandeeprsuthar
 */
public class P09_UserDefinedExceptions {

    static class InsufficientFundsException extends Exception {
        private final double shortBy;
        InsufficientFundsException(double needed, double available) {
            super(String.format("Need Rs. %.2f but only Rs. %.2f available", needed, available));
            this.shortBy = needed - available;
        }
        double getShortBy() { return shortBy; }
    }

    static class InvalidAmountException extends RuntimeException {
        InvalidAmountException(double amount) { super("Amount must be positive, got " + amount); }
    }

    static class AccountFrozenException extends Exception {
        AccountFrozenException(String accNo) { super("Account " + accNo + " is frozen. Visit the branch with KYC documents."); }
    }

    static class Account {
        final String accNo; private double balance; boolean frozen;
        Account(String accNo, double balance) { this.accNo = accNo; this.balance = balance; }

        void withdraw(double amount) throws InsufficientFundsException, AccountFrozenException {
            if (frozen) throw new AccountFrozenException(accNo);
            if (amount <= 0) throw new InvalidAmountException(amount);
            if (amount > balance) throw new InsufficientFundsException(amount, balance);
            balance -= amount;
        }

        double getBalance() { return balance; }
    }

    public static void main(String[] args) {
        Account acc = new Account("SB-1001", 5000);
        double[] requests = {1200, 7000, -50, 3000};
        for (double amt : requests) {
            try {
                acc.withdraw(amt);
                System.out.printf("Withdraw %8.2f : OK, balance %.2f%n", amt, acc.getBalance());
            } catch (InsufficientFundsException e) {
                System.out.printf("Withdraw %8.2f : FAILED - %s (short by %.2f)%n", amt, e.getMessage(), e.getShortBy());
            } catch (InvalidAmountException e) {
                System.out.printf("Withdraw %8.2f : INVALID - %s%n", amt, e.getMessage());
            } catch (AccountFrozenException e) {
                System.out.println("Frozen: " + e.getMessage());
            }
        }

        acc.frozen = true;
        try {
            acc.withdraw(100);
        } catch (InsufficientFundsException | AccountFrozenException e) {
            System.out.println("After freezing -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        System.out.println("\nGuidelines for custom exceptions:");
        System.out.println("  * name ends with 'Exception'");
        System.out.println("  * extend Exception for recoverable conditions, RuntimeException for programming errors");
        System.out.println("  * provide a message (and a cause constructor if you wrap other exceptions)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P09_UserDefinedExceptions
--------------------------------------------------------------------------------
Withdraw  1200.00 : OK, balance 3800.00
Withdraw  7000.00 : FAILED - Need Rs. 7000.00 but only Rs. 3800.00 available (short by 3200.00)
Withdraw   -50.00 : INVALID - Amount must be positive, got -50.0
Withdraw  3000.00 : OK, balance 800.00
After freezing -> AccountFrozenException: Account SB-1001 is frozen. Visit the branch with KYC documents.

Guidelines for custom exceptions:
  * name ends with 'Exception'
  * extend Exception for recoverable conditions, RuntimeException for programming errors
  * provide a message (and a cause constructor if you wrap other exceptions)
*/
