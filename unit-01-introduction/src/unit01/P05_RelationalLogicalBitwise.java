package unit01;

/**
 * P05 - Relational, logical and bitwise operators.
 * Real world: file permissions stored as bits (like Linux rwx).
 *
 * @author sandeeprsuthar
 */
public class P05_RelationalLogicalBitwise {

    static final int READ = 0b100, WRITE = 0b010, EXECUTE = 0b001;

    static boolean check(String name, boolean value) {
        System.out.println("    evaluated " + name);
        return value;
    }

    public static void main(String[] args) {
        int age = 20, marks = 72;
        System.out.println("Relational: age=" + age + ", marks=" + marks);
        System.out.println("  age >= 18 : " + (age >= 18));
        System.out.println("  marks == 72: " + (marks == 72) + ", marks != 72: " + (marks != 72));

        System.out.println("\nLogical");
        boolean eligible = age >= 18 && marks >= 60;
        System.out.println("  Scholarship eligible (age>=18 && marks>=60): " + eligible);
        System.out.println("  !eligible = " + !eligible);

        System.out.println("  Short-circuit && (second check is skipped when the first is false):");
        boolean r1 = check("first", false) && check("second", true);
        System.out.println("  result " + r1);
        System.out.println("  Non short-circuit & (both are evaluated):");
        boolean r2 = check("first", false) & check("second", true);
        System.out.println("  result " + r2);

        System.out.println("\nBitwise on a = 12 (1100) and b = 10 (1010)");
        int a = 12, b = 10;
        System.out.println("  a & b  = " + (a & b) + " (" + bin(a & b) + ")");
        System.out.println("  a | b  = " + (a | b) + " (" + bin(a | b) + ")");
        System.out.println("  a ^ b  = " + (a ^ b) + " (" + bin(a ^ b) + ")");
        System.out.println("  ~a     = " + (~a));
        System.out.println("  a << 2 = " + (a << 2) + "  (multiply by 4)");
        System.out.println("  a >> 2 = " + (a >> 2) + "   (divide by 4)");
        System.out.println("  -16 >> 2 = " + (-16 >> 2) + ", -16 >>> 28 = " + (-16 >>> 28) + "  (>>> fills with 0)");

        System.out.println("\nReal world: permissions as bits");
        int perm = READ | WRITE;                    // give read and write
        System.out.println("  perm = " + bin(perm) + ", can write? " + ((perm & WRITE) != 0) + ", can execute? " + ((perm & EXECUTE) != 0));
        perm |= EXECUTE;                            // add execute
        perm &= ~WRITE;                             // remove write
        System.out.println("  after +x and -w: " + bin(perm));
        System.out.println("  Even/odd with & 1: 37 is " + ((37 & 1) == 0 ? "even" : "odd"));
        int p = 5, q = 9;                           // swap without a temp variable using XOR
        p ^= q; q ^= p; p ^= q;
        System.out.println("  XOR swap of 5 and 9 -> " + p + ", " + q);
    }

    static String bin(int n) {
        return String.format("%3s", Integer.toBinaryString(n)).replace(' ', '0');
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P05_RelationalLogicalBitwise
--------------------------------------------------------------------------------
Relational: age=20, marks=72
  age >= 18 : true
  marks == 72: true, marks != 72: false

Logical
  Scholarship eligible (age>=18 && marks>=60): true
  !eligible = false
  Short-circuit && (second check is skipped when the first is false):
    evaluated first
  result false
  Non short-circuit & (both are evaluated):
    evaluated first
    evaluated second
  result false

Bitwise on a = 12 (1100) and b = 10 (1010)
  a & b  = 8 (1000)
  a | b  = 14 (1110)
  a ^ b  = 6 (110)
  ~a     = -13
  a << 2 = 48  (multiply by 4)
  a >> 2 = 3   (divide by 4)
  -16 >> 2 = -4, -16 >>> 28 = 15  (>>> fills with 0)

Real world: permissions as bits
  perm = 110, can write? true, can execute? false
  after +x and -w: 101
  Even/odd with & 1: 37 is odd
  XOR swap of 5 and 9 -> 9, 5
*/
