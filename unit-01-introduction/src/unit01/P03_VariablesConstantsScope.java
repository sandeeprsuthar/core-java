package unit01;

/**
 * P03 - Variables, constants, scope and lifetime.
 *
 *   static variable   : one copy per class, lives while the class is loaded
 *   instance variable : one copy per object, lives as long as the object
 *   local variable    : lives only inside its block { }
 *   final             : a constant, can be assigned once
 *
 * @author sandeeprsuthar
 */
public class P03_VariablesConstantsScope {

    static final double GST_RATE = 0.18;           // constant: UPPER_CASE by convention
    static int objectsCreated = 0;                  // static (class) variable
    String name;                                    // instance variable

    P03_VariablesConstantsScope(String name) {
        this.name = name;
        objectsCreated++;
    }

    public static void main(String[] args) {
        int price = 1000;                           // local variable of main
        System.out.println("Price " + price + " + GST = " + (price + price * GST_RATE));

        for (int i = 1; i <= 2; i++) {              // i exists only inside this loop
            int square = i * i;                     // re-created on every iteration
            System.out.println("i=" + i + " square=" + square);
        }
        // System.out.println(i);  // compile error: i is out of scope here

        {
            int blockOnly = 42;                     // a block creates a new scope
            System.out.println("Inside block: " + blockOnly);
        }

        P03_VariablesConstantsScope a = new P03_VariablesConstantsScope("Asha");
        P03_VariablesConstantsScope b = new P03_VariablesConstantsScope("Bhavin");
        System.out.println("Instance variables: " + a.name + ", " + b.name);
        System.out.println("Static variable shared by all objects: " + objectsCreated);

        final int maxAttempts = 3;                  // final local variable
        // maxAttempts = 4;                         // compile error: cannot assign a value to final variable
        System.out.println("maxAttempts = " + maxAttempts);

        a.shadowDemo();
    }

    void shadowDemo() {
        String name = "local name";                 // a local variable can hide (shadow) a field
        System.out.println("local: " + name + " | field via this.name: " + this.name);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P03_VariablesConstantsScope
--------------------------------------------------------------------------------
Price 1000 + GST = 1180.0
i=1 square=1
i=2 square=4
Inside block: 42
Instance variables: Asha, Bhavin
Static variable shared by all objects: 2
maxAttempts = 3
local: local name | field via this.name: Asha
*/
