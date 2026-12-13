package unit03;

/**
 * P04 - Data abstraction: show WHAT an object does, hide HOW it does it.
 * The checkout code below only knows the PaymentMethod abstraction; the details of UPI, cards and
 * wallets are hidden inside their classes. New payment types can be added without changing checkout.
 *
 * @author sandeeprsuthar
 */
public class P04_DataAbstraction {

    /** The abstraction: what every payment method can do. */
    interface PaymentMethod {
        boolean pay(double amount);
        String name();
    }

    static class UpiPayment implements PaymentMethod {
        private final String upiId;
        UpiPayment(String upiId) { this.upiId = upiId; }
        public boolean pay(double amount) {
            // hidden details: create a collect request, wait for PIN, verify with the bank...
            System.out.println("    UPI request sent to " + upiId + ", approved");
            return amount <= 100000;                       // UPI per-transaction limit
        }
        public String name() { return "UPI"; }
    }

    static class CardPayment implements PaymentMethod {
        private final String cardNumber;
        CardPayment(String cardNumber) { this.cardNumber = cardNumber; }
        public boolean pay(double amount) {
            String masked = "XXXX-XXXX-XXXX-" + cardNumber.substring(cardNumber.length() - 4);
            System.out.println("    Card " + masked + ": OTP verified, charged");
            return true;
        }
        public String name() { return "Card"; }
    }

    static class WalletPayment implements PaymentMethod {
        private double walletBalance;
        WalletPayment(double balance) { this.walletBalance = balance; }
        public boolean pay(double amount) {
            if (amount > walletBalance) { System.out.println("    Wallet balance too low (" + walletBalance + ")"); return false; }
            walletBalance -= amount;
            System.out.println("    Wallet debited, remaining " + walletBalance);
            return true;
        }
        public String name() { return "Wallet"; }
    }

    /** Uses only the abstraction - does not know or care which class it gets. */
    static void checkout(String orderId, double amount, PaymentMethod method) {
        System.out.println("Order " + orderId + " Rs. " + amount + " via " + method.name());
        System.out.println("    -> " + (method.pay(amount) ? "PAID" : "FAILED, choose another method"));
    }

    public static void main(String[] args) {
        checkout("ORD-1", 799, new UpiPayment("sandeep@okbank"));
        checkout("ORD-2", 15499, new CardPayment("4111111111111111"));
        checkout("ORD-3", 1200, new WalletPayment(500));

        System.out.println("\nAbstraction vs encapsulation:");
        System.out.println("  abstraction  = hiding complexity (design level: interfaces, abstract classes)");
        System.out.println("  encapsulation = hiding data (code level: private fields + methods)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P04_DataAbstraction
--------------------------------------------------------------------------------
Order ORD-1 Rs. 799.0 via UPI
    UPI request sent to sandeep@okbank, approved
    -> PAID
Order ORD-2 Rs. 15499.0 via Card
    Card XXXX-XXXX-XXXX-1111: OTP verified, charged
    -> PAID
Order ORD-3 Rs. 1200.0 via Wallet
    Wallet balance too low (500.0)
    -> FAILED, choose another method

Abstraction vs encapsulation:
  abstraction  = hiding complexity (design level: interfaces, abstract classes)
  encapsulation = hiding data (code level: private fields + methods)
*/
