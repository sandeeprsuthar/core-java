package unit03;

/**
 * P10 - Polymorphism: method overriding and dynamic binding (runtime polymorphism).
 * A parent reference can point to a child object. Which overridden method runs is decided at
 * RUNTIME by the actual object, not by the reference type.
 *
 * Overriding rules: same name and parameters; return type same or a subtype (covariant);
 * cannot reduce visibility; cannot throw broader checked exceptions; @Override lets the compiler check.
 *
 * @author sandeeprsuthar
 */
public class P10_OverridingDynamicBinding {

    static class Notification {
        protected final String to;
        Notification(String to) { this.to = to; }
        void send(String msg) { System.out.println("  [generic] to " + to + ": " + msg); }
        Notification copy() { return new Notification(to); }
        int cost() { return 0; }
    }

    static class SmsNotification extends Notification {
        SmsNotification(String to) { super(to); }
        @Override void send(String msg) {
            String text = msg.length() > 40 ? msg.substring(0, 37) + "..." : msg;   // SMS is short
            System.out.println("  [SMS]   to " + to + ": " + text);
        }
        @Override SmsNotification copy() { return new SmsNotification(to); }   // covariant return type
        @Override int cost() { return 25; }                                        // paise per SMS
    }

    static class EmailNotification extends Notification {
        EmailNotification(String to) { super(to); }
        @Override void send(String msg) { System.out.println("  [Email] to " + to + "\n          Subject: Update\n          " + msg); }
    }

    static class PushNotification extends Notification {
        PushNotification(String to) { super(to); }
        @Override void send(String msg) {
            super.send(msg);                                // reuse the parent's behaviour, then add more
            System.out.println("  [Push]  badge +1 on " + to + "'s phone");
        }
    }

    public static void main(String[] args) {
        Notification[] list = {
            new SmsNotification("98250 12345"),
            new EmailNotification("sandeep@example.com"),
            new PushNotification("device-7f3a"),
            new Notification("admin")
        };
        String message = "Your order #4521 has been shipped and will arrive by Friday evening.";

        System.out.println("Same call n.send(message), different behaviour:");
        int totalCost = 0;
        for (Notification n : list) {                       // reference type: Notification
            n.send(message);                                // dynamic binding picks the object's method
            totalCost += n.cost();
        }
        System.out.println("Total cost: " + totalCost + " paise");

        Notification n = new SmsNotification("1234");
        System.out.println("\nReference type Notification, object type " + n.getClass().getSimpleName());
        System.out.println("copy() returns: " + n.copy().getClass().getSimpleName() + " (covariant return)");

        System.out.println("\nUpcasting is automatic; downcasting needs a cast and an instanceof check:");
        for (Notification x : list) {
            if (x instanceof SmsNotification) {
                SmsNotification sms = (SmsNotification) x;
                System.out.println("  found an SMS notification costing " + sms.cost() + " paise");
            }
        }
        System.out.println("\nOverloading = compile-time polymorphism (unit 2), overriding = runtime polymorphism.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P10_OverridingDynamicBinding
--------------------------------------------------------------------------------
Same call n.send(message), different behaviour:
  [SMS]   to 98250 12345: Your order #4521 has been shipped and...
  [Email] to sandeep@example.com
          Subject: Update
          Your order #4521 has been shipped and will arrive by Friday evening.
  [generic] to device-7f3a: Your order #4521 has been shipped and will arrive by Friday evening.
  [Push]  badge +1 on device-7f3a's phone
  [generic] to admin: Your order #4521 has been shipped and will arrive by Friday evening.
Total cost: 25 paise

Reference type Notification, object type SmsNotification
copy() returns: SmsNotification (covariant return)

Upcasting is automatic; downcasting needs a cast and an instanceof check:
  found an SMS notification costing 25 paise

Overloading = compile-time polymorphism (unit 2), overriding = runtime polymorphism.
*/
