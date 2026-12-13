package unit15;

import java.util.List;

/**
 * P04 - Sealed classes (Java 17) and pattern matching (instanceof Java 16, switch and record patterns Java 21).
 *   sealed interface Shape permits Circle, Rectangle, Triangle  -> ONLY these classes may implement it
 *   if (obj instanceof String s)          -> test and cast in one step
 *   switch (shape) { case Circle c -> ... } -> the compiler knows all subtypes, so no default is needed
 *   case Rectangle(double w, double h)    -> a record pattern takes the record apart
 *   case Circle c when c.r() > 10         -> a guard
 *
 * @author sandeeprsuthar
 */
public class P04_SealedAndPatternMatching {

    sealed interface Shape permits Circle, Rectangle, Triangle { }
    record Circle(double r) implements Shape { }
    record Rectangle(double w, double h) implements Shape { }
    record Triangle(double a, double b, double c) implements Shape { }
    // record Hexagon(double s) implements Shape { }   // ERROR: class is not allowed to extend sealed class Shape

    static double area(Shape s) {
        return switch (s) {                                          // exhaustive: no default required
            case Circle c -> Math.PI * c.r() * c.r();
            case Rectangle(double w, double h) -> w * h;             // record pattern
            case Triangle(double a, double b, double c) -> {
                double p = (a + b + c) / 2;
                yield Math.sqrt(p * (p - a) * (p - b) * (p - c));    // Heron's formula
            }
        };
    }

    static String describe(Shape s) {
        return switch (s) {
            case Circle c when c.r() > 10 -> "a big circle";
            case Circle c -> "a small circle";
            case Rectangle(double w, double h) when w == h -> "a square";
            case Rectangle r -> "a rectangle";
            case Triangle t -> "a triangle";
        };
    }

    static String inspect(Object o) {
        if (o instanceof String str && !str.isEmpty()) return "String of length " + str.length();   // instanceof pattern
        return switch (o) {                                          // type patterns on any object
            case null -> "null value";
            case Integer i when i < 0 -> "negative int " + i;
            case Integer i -> "int " + i;
            case Double d -> "double " + d;
            case List<?> list -> "list with " + list.size() + " elements";
            case Shape sh -> "shape with area " + String.format("%.2f", area(sh));
            default -> "something else: " + o.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        List<Shape> shapes = List.of(new Circle(2), new Circle(12), new Rectangle(4, 5), new Rectangle(3, 3), new Triangle(3, 4, 5));
        for (Shape s : shapes) System.out.printf("%-30s is %-14s area %8.2f%n", s, describe(s), area(s));

        System.out.println();
        for (Object o : new Object[]{"Java 21", 42, -7, 3.14, List.of(1, 2, 3), new Rectangle(2, 8), null, 'c'})
            System.out.println("inspect(" + o + ") -> " + inspect(o));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit15.P04_SealedAndPatternMatching
--------------------------------------------------------------------------------
Circle[r=2.0]                  is a small circle area    12.57
Circle[r=12.0]                 is a big circle   area   452.39
Rectangle[w=4.0, h=5.0]        is a rectangle    area    20.00
Rectangle[w=3.0, h=3.0]        is a square       area     9.00
Triangle[a=3.0, b=4.0, c=5.0]  is a triangle     area     6.00

inspect(Java 21) -> String of length 7
inspect(42) -> int 42
inspect(-7) -> negative int -7
inspect(3.14) -> double 3.14
inspect([1, 2, 3]) -> list with 3 elements
inspect(Rectangle[w=2.0, h=8.0]) -> shape with area 16.00
inspect(null) -> null value
inspect(c) -> something else: Character
*/
