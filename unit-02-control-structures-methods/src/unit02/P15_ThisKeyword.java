package unit02;

/**
 * P15 - The 'this' reference: the current object.
 *   1. this.field     - separate a field from a parameter with the same name
 *   2. this(...)      - call another constructor of the same class
 *   3. pass 'this'    - give the current object to another method/object
 *   4. return this    - allows method chaining (fluent / builder style)
 *
 * @author sandeeprsuthar
 */
public class P15_ThisKeyword {

    static class Pizza {
        private String size;
        private final StringBuilder toppings = new StringBuilder();
        private boolean extraCheese;

        Pizza(String size) {
            this.size = size;                        // 1) field = parameter
        }

        Pizza() {
            this("Medium");                          // 2) constructor chaining
        }

        Pizza add(String topping) {                  // 4) return this for chaining
            if (toppings.length() > 0) toppings.append(", ");
            toppings.append(topping);
            return this;
        }

        Pizza cheese() { this.extraCheese = true; return this; }

        Pizza sendTo(Kitchen kitchen) {
            kitchen.prepare(this);                   // 3) pass the current object
            return this;
        }

        @Override
        public String toString() {
            return size + " pizza [" + toppings + "]" + (extraCheese ? " + extra cheese" : "");
        }
    }

    static class Kitchen {
        void prepare(Pizza p) { System.out.println("Kitchen preparing: " + p); }
    }

    static class Counter {
        int count;
        void increment(int count) {
            count++;                                 // changes the PARAMETER only (shadowing)
            this.count++;                            // changes the FIELD
        }
    }

    public static void main(String[] args) {
        Kitchen k = new Kitchen();
        new Pizza("Large").add("Onion").add("Capsicum").add("Paneer").cheese().sendTo(k);
        Pizza p = new Pizza().add("Corn");
        System.out.println("Default constructor via this(\"Medium\"): " + p);

        Counter c = new Counter();
        c.increment(100);
        c.increment(100);
        System.out.println("Counter field after 2 calls: " + c.count + " (parameter named count did not affect it)");

        System.out.println("'this' and the object reference are the same: " + c.equals(c));
        System.out.println("Note: 'this' cannot be used inside static methods such as main.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P15_ThisKeyword
--------------------------------------------------------------------------------
Kitchen preparing: Large pizza [Onion, Capsicum, Paneer] + extra cheese
Default constructor via this("Medium"): Medium pizza [Corn]
Counter field after 2 calls: 2 (parameter named count did not affect it)
'this' and the object reference are the same: true
Note: 'this' cannot be used inside static methods such as main.
*/
