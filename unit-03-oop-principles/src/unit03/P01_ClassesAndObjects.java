package unit03;

/**
 * P01 - Classes and objects.
 * A CLASS is a blueprint (fields = data, methods = behaviour). An OBJECT is one thing built from it.
 * Each object has its own copy of the fields; reference variables point to objects.
 *
 * @author sandeeprsuthar
 */
public class P01_ClassesAndObjects {

    /** Blueprint of a mobile phone. */
    static class Mobile {
        String brand;           // fields (state)
        String model;
        int batteryPercent;

        void call(String number) {                           // methods (behaviour)
            if (batteryPercent < 5) { System.out.println("  " + model + ": battery too low to call"); return; }
            batteryPercent -= 3;
            System.out.println("  " + model + " calling " + number + "... battery now " + batteryPercent + "%");
        }

        void charge(int minutes) {
            batteryPercent = Math.min(100, batteryPercent + minutes);
            System.out.println("  " + model + " charged for " + minutes + " min -> " + batteryPercent + "%");
        }

        String info() { return brand + " " + model + " (" + batteryPercent + "%)"; }
    }

    public static void main(String[] args) {
        Mobile m1 = new Mobile();               // 'new' creates an object, m1 refers to it
        m1.brand = "Samsung"; m1.model = "Galaxy A55"; m1.batteryPercent = 40;

        Mobile m2 = new Mobile();
        m2.brand = "Apple"; m2.model = "iPhone 15"; m2.batteryPercent = 4;

        System.out.println("Two objects of the same class, each with its own data:");
        System.out.println("  m1 = " + m1.info());
        System.out.println("  m2 = " + m2.info());

        System.out.println("\nCalling methods on objects:");
        m1.call("98250 12345");
        m2.call("99090 54321");
        m2.charge(30);
        m2.call("99090 54321");

        System.out.println("\nReferences:");
        Mobile m3 = m1;                          // no new object: m3 points to the SAME phone as m1
        m3.charge(20);
        System.out.println("  m1 after charging through m3: " + m1.info());
        System.out.println("  m1 == m3 ? " + (m1 == m3) + ",  m1 == m2 ? " + (m1 == m2));

        Mobile m4 = null;                        // a reference that points to nothing
        System.out.println("  m4 is null: " + (m4 == null) + " (calling m4.info() would throw NullPointerException)");

        Mobile[] shop = {m1, m2, new Mobile()};
        shop[2].brand = "OnePlus"; shop[2].model = "Nord 4"; shop[2].batteryPercent = 100;
        System.out.println("\nArray of objects in a shop:");
        for (Mobile m : shop) System.out.println("  " + m.info());
        System.out.println("Default field values for a new object: brand=" + new Mobile().brand + ", battery=" + new Mobile().batteryPercent);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit03.P01_ClassesAndObjects
--------------------------------------------------------------------------------
Two objects of the same class, each with its own data:
  m1 = Samsung Galaxy A55 (40%)
  m2 = Apple iPhone 15 (4%)

Calling methods on objects:
  Galaxy A55 calling 98250 12345... battery now 37%
  iPhone 15: battery too low to call
  iPhone 15 charged for 30 min -> 34%
  iPhone 15 calling 99090 54321... battery now 31%

References:
  Galaxy A55 charged for 20 min -> 57%
  m1 after charging through m3: Samsung Galaxy A55 (57%)
  m1 == m3 ? true,  m1 == m2 ? false
  m4 is null: true (calling m4.info() would throw NullPointerException)

Array of objects in a shop:
  Samsung Galaxy A55 (57%)
  Apple iPhone 15 (31%)
  OnePlus Nord 4 (100%)
Default field values for a new object: brand=null, battery=0
*/
