package unit03;

/**
 * P07 - Member access rules in inheritance.
 *   - private members are NOT visible in the subclass (but they still exist inside the object)
 *   - default, protected and public members are inherited (default only within the same package)
 *   - constructors are never inherited
 *   - static methods are not overridden, they are HIDDEN
 *   - an overriding method cannot reduce visibility (public -> private is an error)
 *
 * @author sandeeprsuthar
 */
public class P07_InheritanceAccessRules {

    static class BankAccount {
        private double balance = 1000;           // hidden from subclasses
        protected String accountNo = "SB-001";   // visible to subclasses
        String branch = "Nadiad";                // default: visible in the same package

        public double getBalance() { return balance; }
        protected void deposit(double amt) { balance += amt; }

        static String bankName() { return "Generic Bank"; }
        public String type() { return "Account"; }
    }

    static class SavingsAccount extends BankAccount {
        void addInterest(double rate) {
            // balance += balance * rate;          // ERROR: balance has private access in BankAccount
            deposit(getBalance() * rate / 100);    // OK: use protected/public methods instead
        }

        String details() { return accountNo + " @ " + branch; }   // protected + default fields are inherited

        static String bankName() { return "DDU Co-op Bank"; }    // HIDES the parent's static method

        @Override
        public String type() { return "Savings"; }               // cannot be made protected/private here
    }

    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount();
        s.addInterest(4);
        System.out.println("Balance after 4% interest: " + s.getBalance() + " (private field changed through the parent's methods)");
        System.out.println("Inherited protected/default fields: " + s.details());

        BankAccount ref = s;
        System.out.println("\nInstance method -> overridden, decided at runtime: ref.type() = " + ref.type());
        System.out.println("Static method -> hidden, decided by the reference type:");
        System.out.println("  BankAccount.bankName()    = " + BankAccount.bankName());
        System.out.println("  SavingsAccount.bankName() = " + SavingsAccount.bankName());

        System.out.println("\nSummary of what a subclass inherits:");
        System.out.println("  private   -> no   (use getters/setters)");
        System.out.println("  default   -> only in the same package");
        System.out.println("  protected -> yes (any package)");
        System.out.println("  public    -> yes");
        System.out.println("  constructors -> never (call them with super(...))");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P07_InheritanceAccessRules
--------------------------------------------------------------------------------
Balance after 4% interest: 1040.0 (private field changed through the parent's methods)
Inherited protected/default fields: SB-001 @ Nadiad

Instance method -> overridden, decided at runtime: ref.type() = Savings
Static method -> hidden, decided by the reference type:
  BankAccount.bankName()    = Generic Bank
  SavingsAccount.bankName() = DDU Co-op Bank

Summary of what a subclass inherits:
  private   -> no   (use getters/setters)
  default   -> only in the same package
  protected -> yes (any package)
  public    -> yes
  constructors -> never (call them with super(...))
*/
