package unit02;

import unit02.bank.Account;

/**
 * P14 - Access control: public, protected, default (package-private) and private.
 * The Account class lives in another package (unit02.bank), so we can see what is visible from here.
 *
 *   Modifier   | same class | same package | subclass (other pkg) | everywhere
 *   public     |    yes     |     yes      |        yes           |    yes
 *   protected  |    yes     |     yes      |        yes           |    no
 *   (default)  |    yes     |     yes      |        no            |    no
 *   private    |    yes     |     no       |        no            |    no
 *
 * @author sandeeprsuthar
 */
public class P14_AccessControl {

    /** A subclass in a different package can use protected members through inheritance. */
    static class SavingsAccount extends Account {
        SavingsAccount(String holder, double opening) { super(holder, opening); }

        String header() {
            return statementHeader() + " [branch field: " + branch + "]";   // protected: allowed in subclass
        }
    }

    public static void main(String[] args) {
        Account acc = new Account("Sandeep", 5000);

        System.out.println("public field holder  : " + acc.holder);
        System.out.println("public method getBalance(): " + acc.getBalance());
        // System.out.println(acc.balance);     // ERROR: balance has private access in Account
        // System.out.println(acc.ifsc);        // ERROR: ifsc is not public in Account; cannot be accessed from outside package
        // System.out.println(acc.branch);      // ERROR: branch has protected access (we are not a subclass here)
        // acc.internalCode();                  // ERROR: default access, other package

        System.out.println("withdraw(7000) allowed? " + acc.withdraw(7000) + "  -> balance " + acc.getBalance());
        System.out.println("withdraw(1500) allowed? " + acc.withdraw(1500) + "  -> balance " + acc.getBalance());

        SavingsAccount sa = new SavingsAccount("Priya", 12000);
        System.out.println("Subclass using protected members: " + sa.header());

        System.out.println(Account.samePackageCheck(acc));

        System.out.println("\nWhy it matters (encapsulation):");
        System.out.println(" * private balance -> nobody can set a negative balance directly");
        System.out.println(" * public withdraw() -> every change goes through the bank's rules");
        System.out.println(" * Classes themselves can be public (visible everywhere) or default (package only)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P14_AccessControl
--------------------------------------------------------------------------------
public field holder  : Sandeep
public method getBalance(): 5000.0
withdraw(7000) allowed? false  -> balance 5000.0
withdraw(1500) allowed? true  -> balance 3500.0
Subclass using protected members: Statement for Priya (Nadiad) [branch field: Nadiad]
BankHelper in unit02.bank can read ifsc = DDU0000123

Why it matters (encapsulation):
 * private balance -> nobody can set a negative balance directly
 * public withdraw() -> every change goes through the bank's rules
 * Classes themselves can be public (visible everywhere) or default (package only)
*/
