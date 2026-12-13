package unit02.bank;

/**
 * Used by P14: a class in ANOTHER package, with members at all four access levels.
 *
 * @author sandeeprsuthar
 */
public class Account {

    public String holder;               // public    : visible everywhere
    protected String branch = "Nadiad"; // protected : same package + subclasses anywhere
    String ifsc = "DDU0000123";         // (default) : same package only
    private double balance;             // private   : this class only

    public Account(String holder, double opening) {
        this.holder = holder;
        this.balance = opening;
    }

    /** The only way to change the balance from outside: rules are enforced here. */
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }

    public double getBalance() { return balance; }

    protected String statementHeader() { return "Statement for " + holder + " (" + branch + ")"; }

    String internalCode() { return ifsc + "-" + holder.length(); }

    /** Same-package helper: default members ARE visible inside package unit02.bank. */
    public static String samePackageCheck(Account a) { return "BankHelper in unit02.bank can read ifsc = " + a.ifsc; }
}
