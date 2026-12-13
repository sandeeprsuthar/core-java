package unit02;

/**
 * P13 - static fields, static methods and static blocks.
 *   static field  : ONE copy shared by all objects (e.g. a counter, a tax rate)
 *   static method : called on the class, no object needed (cannot use 'this' or instance fields)
 *   static block  : runs once when the class is first loaded
 *
 * @author sandeeprsuthar
 */
public class P13_StaticMembers {

    static class Order {
        static int ordersToday;                      // shared counter
        static final double GST_RATE;                // set in the static block
        static {
            GST_RATE = 0.18;
            System.out.println("[static block] Order class loaded, GST = " + GST_RATE);
        }

        final int orderNo;
        final double amount;

        Order(double amount) {
            ordersToday++;
            this.orderNo = 1000 + ordersToday;
            this.amount = amount;
        }

        double total() { return amount + amount * GST_RATE; }   // instance method may use static fields

        static String summary() {                     // static method: works on class data only
            return ordersToday + " orders placed today";
        }
    }

    /** A utility class: only static methods, private constructor so nobody creates objects. */
    static final class MathUtil {
        private MathUtil() { }
        static boolean isPrime(int n) {
            if (n < 2) return false;
            for (int i = 2; i * i <= n; i++) if (n % i == 0) return false;
            return true;
        }
        static double average(int... v) {
            int s = 0;
            for (int x : v) s += x;
            return v.length == 0 ? 0 : (double) s / v.length;
        }
    }

    public static void main(String[] args) {
        System.out.println("main started (Order class not loaded yet)");
        System.out.println("Before any order: " + Order.summary());

        Order o1 = new Order(1000);
        Order o2 = new Order(250);
        Order o3 = new Order(4999);
        System.out.printf("Order %d total %.2f%n", o1.orderNo, o1.total());
        System.out.printf("Order %d total %.2f%n", o2.orderNo, o2.total());
        System.out.printf("Order %d total %.2f%n", o3.orderNo, o3.total());
        System.out.println("Order.ordersToday = " + Order.ordersToday + " (same value seen through any object)");
        System.out.println(Order.summary());

        System.out.println("\nUtility static methods: MathUtil.isPrime(97) = " + MathUtil.isPrime(97)
                + ", MathUtil.average(4, 8, 9) = " + MathUtil.average(4, 8, 9));
        System.out.println("Built-in examples: Math.max(3, 9) = " + Math.max(3, 9)
                + ", Integer.parseInt(\"42\") = " + Integer.parseInt("42"));
        System.out.println("main itself is static, so the JVM can call it without creating an object.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P13_StaticMembers
--------------------------------------------------------------------------------
main started (Order class not loaded yet)
[static block] Order class loaded, GST = 0.18
Before any order: 0 orders placed today
Order 1001 total 1180.00
Order 1002 total 295.00
Order 1003 total 5898.82
Order.ordersToday = 3 (same value seen through any object)
3 orders placed today

Utility static methods: MathUtil.isPrime(97) = true, MathUtil.average(4, 8, 9) = 7.0
Built-in examples: Math.max(3, 9) = 9, Integer.parseInt("42") = 42
main itself is static, so the JVM can call it without creating an object.
*/
