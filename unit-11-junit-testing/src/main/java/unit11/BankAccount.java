package unit11;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Class under test for T03: a bank account with business rules.
 *   - deposits and withdrawals must be positive
 *   - minimum balance of Rs. 1000 must remain
 *   - every successful operation is recorded in the statement
 *
 * @author sandeeprsuthar
 */
public class BankAccount {

    public static final double MIN_BALANCE = 1000;

    private final String accountNo;
    private final String holder;
    private double balance;
    private final List<String> statement = new ArrayList<>();

    public BankAccount(String accountNo, String holder, double opening) {
        if (opening < MIN_BALANCE) throw new IllegalArgumentException("Opening balance must be at least " + MIN_BALANCE);
        this.accountNo = accountNo;
        this.holder = holder;
        this.balance = opening;
        statement.add("OPEN " + opening);
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive");
        balance += amount;
        statement.add("CR " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be positive");
        if (balance - amount < MIN_BALANCE) throw new IllegalStateException("Insufficient balance: minimum " + MIN_BALANCE + " must remain");
        balance -= amount;
        statement.add("DR " + amount);
    }

    public void transferTo(BankAccount other, double amount) {
        withdraw(amount);
        other.deposit(amount);
    }

    public double getBalance() { return balance; }
    public String getAccountNo() { return accountNo; }
    public String getHolder() { return holder; }
    public List<String> getStatement() { return Collections.unmodifiableList(statement); }
}
