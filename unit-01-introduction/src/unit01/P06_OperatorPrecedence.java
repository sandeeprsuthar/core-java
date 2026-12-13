package unit01;

/**
 * P06 - Operator precedence (hierarchy), associativity, expressions and the ternary operator.
 *
 * @author sandeeprsuthar
 */
public class P06_OperatorPrecedence {

    public static void main(String[] args) {
        System.out.println("Precedence, highest first");
        String[][] table = {
            {"1", "postfix", "expr++ expr--"},
            {"2", "unary", "++expr --expr + - ~ !"},
            {"3", "cast", "(type)"},
            {"4", "multiplicative", "* / %"},
            {"5", "additive", "+ -"},
            {"6", "shift", "<< >> >>>"},
            {"7", "relational", "< > <= >= instanceof"},
            {"8", "equality", "== !="},
            {"9", "bitwise AND / XOR / OR", "&  ^  |"},
            {"10", "logical AND / OR", "&&  ||"},
            {"11", "ternary", "? :"},
            {"12", "assignment (right to left)", "= += -= *= /= ..."},
        };
        for (String[] r : table) System.out.printf("  %-3s %-28s %s%n", r[0], r[1], r[2]);

        System.out.println("\nExamples");
        System.out.println("  2 + 3 * 4       = " + (2 + 3 * 4) + "   (* before +)");
        System.out.println("  (2 + 3) * 4     = " + ((2 + 3) * 4) + "   (brackets first)");
        System.out.println("  20 / 5 * 2      = " + (20 / 5 * 2) + "   (left to right: (20/5)*2)");
        System.out.println("  10 - 4 - 3      = " + (10 - 4 - 3) + "    (left to right)");
        System.out.println("  5 > 3 == true   = " + (5 > 3 == true) + " (> before ==)");
        System.out.println("  1 + 2 + \"3\"     = " + (1 + 2 + "3") + "   (left to right: 3 + \"3\")");
        System.out.println("  \"1\" + 2 + 3     = " + ("1" + 2 + 3) + "  (string concatenation from the start)");
        int a, b, c;
        a = b = c = 7;                               // assignment is right to left
        System.out.println("  a = b = c = 7   -> " + a + " " + b + " " + c);

        System.out.println("\nTernary operator  condition ? valueIfTrue : valueIfFalse");
        int marks = 38;
        String result = marks >= 40 ? "PASS" : "FAIL";
        System.out.println("  marks " + marks + " -> " + result);
        int x = 15, y = 42, z = 27;
        int max = x > y ? (x > z ? x : z) : (y > z ? y : z);
        System.out.println("  largest of 15, 42, 27 = " + max);

        System.out.println("\nReal world: quadratic formula for 2x^2 - 8x + 6 = 0");
        double qa = 2, qb = -8, qc = 6;
        double d = qb * qb - 4 * qa * qc;
        double root1 = (-qb + Math.sqrt(d)) / (2 * qa), root2 = (-qb - Math.sqrt(d)) / (2 * qa);
        System.out.println("  discriminant = " + d + ", roots = " + root1 + " and " + root2);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit01.P06_OperatorPrecedence
--------------------------------------------------------------------------------
Precedence, highest first
  1   postfix                      expr++ expr--
  2   unary                        ++expr --expr + - ~ !
  3   cast                         (type)
  4   multiplicative               * / %
  5   additive                     + -
  6   shift                        << >> >>>
  7   relational                   < > <= >= instanceof
  8   equality                     == !=
  9   bitwise AND / XOR / OR       &  ^  |
  10  logical AND / OR             &&  ||
  11  ternary                      ? :
  12  assignment (right to left)   = += -= *= /= ...

Examples
  2 + 3 * 4       = 14   (* before +)
  (2 + 3) * 4     = 20   (brackets first)
  20 / 5 * 2      = 8   (left to right: (20/5)*2)
  10 - 4 - 3      = 3    (left to right)
  5 > 3 == true   = true (> before ==)
  1 + 2 + "3"     = 33   (left to right: 3 + "3")
  "1" + 2 + 3     = 123  (string concatenation from the start)
  a = b = c = 7   -> 7 7 7

Ternary operator  condition ? valueIfTrue : valueIfFalse
  marks 38 -> FAIL
  largest of 15, 42, 27 = 42

Real world: quadratic formula for 2x^2 - 8x + 6 = 0
  discriminant = 16.0, roots = 3.0 and 1.0
*/
