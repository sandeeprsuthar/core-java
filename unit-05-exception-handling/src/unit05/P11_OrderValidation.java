package unit05;

import java.util.ArrayList;
import java.util.List;

/**
 * P11 - Real world: e-commerce order validation with a custom exception HIERARCHY.
 *
 *   OrderException (checked, base)
 *     +-- OutOfStockException
 *     +-- InvalidAddressException
 *     +-- PaymentDeclinedException
 *
 * Callers can catch one specific type or the whole family through the base class. Every failed
 * order gets an error code, and successful orders continue.
 *
 * @author sandeeprsuthar
 */
public class P11_OrderValidation {

    static class OrderException extends Exception {
        final String code;
        OrderException(String code, String msg) { super(msg); this.code = code; }
    }
    static class OutOfStockException extends OrderException {
        OutOfStockException(String item, int asked, int left) { super("E-STOCK", item + ": asked " + asked + ", only " + left + " left"); }
    }
    static class InvalidAddressException extends OrderException {
        InvalidAddressException(String why) { super("E-ADDR", why); }
    }
    static class PaymentDeclinedException extends OrderException {
        PaymentDeclinedException(String why) { super("E-PAY", why); }
    }

    static class Order {
        final int id; final String item; final int qty; final String pincode; final double walletBalance; final double price;
        Order(int id, String item, int qty, String pincode, double price, double walletBalance) {
            this.id = id; this.item = item; this.qty = qty; this.pincode = pincode; this.price = price; this.walletBalance = walletBalance;
        }
    }

    static int stockOf(String item) { return item.equals("Laptop") ? 2 : item.equals("Mouse") ? 50 : 0; }

    static void place(Order o) throws OrderException {
        if (o.qty > stockOf(o.item)) throw new OutOfStockException(o.item, o.qty, stockOf(o.item));
        if (!o.pincode.matches("[1-9][0-9]{5}")) throw new InvalidAddressException("pincode '" + o.pincode + "' is not a 6-digit Indian PIN");
        double total = o.price * o.qty;
        if (total > o.walletBalance) throw new PaymentDeclinedException(String.format("needs Rs. %.0f, wallet has Rs. %.0f", total, o.walletBalance));
        System.out.printf("  Order #%d CONFIRMED: %d x %s = Rs. %.0f%n", o.id, o.qty, o.item, total);
    }

    public static void main(String[] args) {
        Order[] orders = {
            new Order(1, "Mouse", 2, "387001", 599, 5000),
            new Order(2, "Laptop", 3, "387001", 55000, 200000),
            new Order(3, "Mouse", 1, "38700", 599, 5000),
            new Order(4, "Laptop", 1, "380015", 55000, 30000),
            new Order(5, "Laptop", 1, "380015", 55000, 60000)
        };
        List<String> errors = new ArrayList<>();
        for (Order o : orders) {
            try {
                place(o);
            } catch (OutOfStockException e) {
                System.out.println("  Order #" + o.id + " out of stock - added to waitlist (" + e.getMessage() + ")");
                errors.add(e.code);
            } catch (OrderException e) {                    // all other order problems in one place
                System.out.println("  Order #" + o.id + " rejected [" + e.code + "] " + e.getMessage());
                errors.add(e.code);
            }
        }
        System.out.println("Confirmed " + (orders.length - errors.size()) + " of " + orders.length + " orders. Error codes: " + errors);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P11_OrderValidation
--------------------------------------------------------------------------------
  Order #1 CONFIRMED: 2 x Mouse = Rs. 1198
  Order #2 out of stock - added to waitlist (Laptop: asked 3, only 2 left)
  Order #3 rejected [E-ADDR] pincode '38700' is not a 6-digit Indian PIN
  Order #4 rejected [E-PAY] needs Rs. 55000, wallet has Rs. 30000
  Order #5 CONFIRMED: 1 x Laptop = Rs. 55000
Confirmed 2 of 5 orders. Error codes: [E-STOCK, E-ADDR, E-PAY]
*/
