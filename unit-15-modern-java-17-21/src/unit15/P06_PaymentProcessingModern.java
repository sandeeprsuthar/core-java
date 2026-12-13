package unit15;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * P06 - Real world: payment processing written in modern Java - sealed interface + records +
 * pattern-matching switch + streams + text block. Compare with unit 3's P04 (interfaces and classes).
 * Adding a new payment type forces the compiler to show every switch that must handle it.
 *
 * @author sandeeprsuthar
 */
public class P06_PaymentProcessingModern {

    sealed interface Payment permits Upi, Card, NetBanking, Wallet { double amount(); }
    record Upi(String vpa, double amount) implements Payment { }
    record Card(String number, String network, double amount) implements Payment { }
    record NetBanking(String bank, double amount) implements Payment { }
    record Wallet(String provider, double balance, double amount) implements Payment { }

    sealed interface Result permits Success, Failure { }
    record Success(String ref, double fee) implements Result { }
    record Failure(String reason) implements Result { }

    static Result process(Payment p) {
        return switch (p) {
            case Upi u when u.amount() > 100_000 -> new Failure("UPI limit is Rs. 1,00,000");
            case Upi u -> new Success("UPI-" + Math.floorMod(u.vpa().hashCode(), 1000), 0);
            case Card(String num, String net, double amt) when !luhn(num) -> new Failure("invalid " + net + " card number");
            case Card c -> new Success("CRD-" + c.number().substring(c.number().length() - 4), c.amount() * ("AMEX".equals(c.network()) ? 0.025 : 0.018));
            case NetBanking nb -> new Success("NB-" + nb.bank(), 10);
            case Wallet w when w.amount() > w.balance() -> new Failure(w.provider() + " balance too low");
            case Wallet w -> new Success("WAL-" + w.provider(), 0);
        };
    }

    /** Luhn checksum used by every real card number. */
    static boolean luhn(String number) {
        int sum = 0;
        boolean dbl = false;
        for (int i = number.length() - 1; i >= 0; i--) {
            int d = number.charAt(i) - '0';
            if (dbl) { d *= 2; if (d > 9) d -= 9; }
            sum += d;
            dbl = !dbl;
        }
        return sum % 10 == 0;
    }

    public static void main(String[] args) {
        var payments = List.<Payment>of(
                new Upi("sandeep@okbank", 799), new Upi("bulk@okbank", 250_000),
                new Card("4111111111111111", "VISA", 15_499), new Card("4111111111111112", "VISA", 999),
                new Card("378282246310005", "AMEX", 42_000), new NetBanking("SBI", 3_200),
                new Wallet("Paytm", 500, 1_200), new Wallet("PhonePe", 5_000, 650));

        double fees = 0;
        for (Payment p : payments) {
            Result r = process(p);
            String line = switch (r) {
                case Success(String ref, double fee) -> "OK    ref " + ref + (fee > 0 ? String.format(", fee Rs. %.2f", fee) : "");
                case Failure(String reason) -> "FAIL  " + reason;
            };
            if (r instanceof Success s) fees += s.fee();
            System.out.printf("%-11s Rs. %,10.2f  %s%n", p.getClass().getSimpleName(), p.amount(), line);
        }

        Map<String, Double> byType = payments.stream().filter(p -> process(p) instanceof Success)
                .collect(Collectors.groupingBy(p -> p.getClass().getSimpleName(), java.util.TreeMap::new, Collectors.summingDouble(Payment::amount)));
        System.out.printf("""

                ---------- Settlement ----------
                Successful amount by type : %s
                Gateway fees collected    : Rs. %.2f
                """, byType, fees);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit15.P06_PaymentProcessingModern
--------------------------------------------------------------------------------
Upi         Rs.     799.00  OK    ref UPI-348
Upi         Rs. 250,000.00  FAIL  UPI limit is Rs. 1,00,000
Card        Rs.  15,499.00  OK    ref CRD-1111, fee Rs. 278.98
Card        Rs.     999.00  FAIL  invalid VISA card number
Card        Rs.  42,000.00  OK    ref CRD-0005, fee Rs. 1050.00
NetBanking  Rs.   3,200.00  OK    ref NB-SBI, fee Rs. 10.00
Wallet      Rs.   1,200.00  FAIL  Paytm balance too low
Wallet      Rs.     650.00  OK    ref WAL-PhonePe

---------- Settlement ----------
Successful amount by type : {Card=57499.0, NetBanking=3200.0, Upi=799.0, Wallet=650.0}
Gateway fees collected    : Rs. 1338.98
*/
