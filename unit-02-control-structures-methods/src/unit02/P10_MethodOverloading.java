package unit02;

/**
 * P10 - Method overloading: same method name, different parameter lists (number, type or order).
 * The compiler chooses the method at COMPILE time (static polymorphism).
 * Also: variable arguments (varargs) and how type promotion picks an overload.
 *
 * @author sandeeprsuthar
 */
public class P10_MethodOverloading {

    // area() overloaded for different shapes
    static double area(double radius) { return Math.PI * radius * radius; }
    static int area(int side) { return side * side; }
    static int area(int length, int width) { return length * width; }
    static double area(double base, double height, boolean triangle) { return 0.5 * base * height; }

    // Different ORDER of parameter types
    static String describe(String name, int age) { return name + " is " + age; }
    static String describe(int roll, String name) { return "Roll " + roll + ": " + name; }

    // varargs: any number of ints (seen as an array inside)
    static int sum(int... numbers) {
        int s = 0;
        for (int n : numbers) s += n;
        return s;
    }

    // Overload resolution with promotion
    static void show(int x) { System.out.println("   show(int)    called with " + x); }
    static void show(long x) { System.out.println("   show(long)   called with " + x); }
    static void show(double x) { System.out.println("   show(double) called with " + x); }
    static void show(Object x) { System.out.println("   show(Object) called with " + x); }

    public static void main(String[] args) {
        System.out.printf("area(3.0)            circle    = %.2f%n", area(3.0));
        System.out.println("area(4)              square    = " + area(4));
        System.out.println("area(4, 6)           rectangle = " + area(4, 6));
        System.out.println("area(10, 5, true)    triangle  = " + area(10, 5, true));

        System.out.println(describe("Asha", 20));
        System.out.println(describe(17, "Asha"));

        System.out.println("sum()              = " + sum());
        System.out.println("sum(5)             = " + sum(5));
        System.out.println("sum(1, 2, 3, 4, 5) = " + sum(1, 2, 3, 4, 5));
        System.out.println("sum(new int[]{10, 20}) = " + sum(new int[]{10, 20}));

        System.out.println("Which overload is chosen?");
        byte b = 5;
        show(b);            // byte -> int (closest widening)
        show(5L);           // exact long
        show(5.5f);         // float -> double
        show('A');          // char -> int
        show("text");       // String -> Object
        show(Integer.valueOf(7));   // Integer is an Object (boxing is considered only after widening)

        System.out.println("Real world: one print method, many receipts");
        printReceipt("Tea");
        printReceipt("Sandwich", 2);
        printReceipt("Combo meal", 1, 15.0);
    }

    static void printReceipt(String item) { printReceipt(item, 1); }
    static void printReceipt(String item, int qty) { printReceipt(item, qty, 0); }
    static void printReceipt(String item, int qty, double discountPercent) {
        double price = item.length() * 10.0;     // demo price
        System.out.printf("   %-10s x%d  Rs. %.2f%n", item, qty, price * qty * (1 - discountPercent / 100));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit02.P10_MethodOverloading
--------------------------------------------------------------------------------
area(3.0)            circle    = 28.27
area(4)              square    = 16
area(4, 6)           rectangle = 24
area(10, 5, true)    triangle  = 25.0
Asha is 20
Roll 17: Asha
sum()              = 0
sum(5)             = 5
sum(1, 2, 3, 4, 5) = 15
sum(new int[]{10, 20}) = 30
Which overload is chosen?
   show(int)    called with 5
   show(long)   called with 5
   show(double) called with 5.5
   show(int)    called with 65
   show(Object) called with text
   show(Object) called with 7
Real world: one print method, many receipts
   Tea        x1  Rs. 30.00
   Sandwich   x2  Rs. 160.00
   Combo meal x1  Rs. 85.00
*/
