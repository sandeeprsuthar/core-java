package unit14;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * P06 - Annotations: metadata attached to code.
 *   Built-in: @Override, @Deprecated, @SuppressWarnings, @FunctionalInterface
 *   Custom  : declared with @interface; @Retention(RUNTIME) keeps it readable by REFLECTION at runtime
 * Real world: a tiny validation framework (like Jakarta Bean Validation) driven by annotations.
 *
 * @author sandeeprsuthar
 */
public class P06_Annotations {

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    @interface NotBlank { String message() default "must not be blank"; }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    @interface Range { int min(); int max(); }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface LabExperiment { int number(); String topic(); }

    static class StudentForm {
        @NotBlank(message = "name is required") String name;
        @NotBlank String city;
        @Range(min = 16, max = 60) int age;
        @Range(min = 0, max = 100) int marks;
        StudentForm(String name, String city, int age, int marks) { this.name = name; this.city = city; this.age = age; this.marks = marks; }
    }

    @FunctionalInterface
    interface Greeter { String greet(String name); }

    /** @deprecated use {@link #newFee(int)} */
    @Deprecated
    static int oldFee(int credits) { return credits * 1000; }
    static int newFee(int credits) { return credits * 1200 + 500; }

    @LabExperiment(number = 5, topic = "JUnit")
    static void lab5() { }
    @LabExperiment(number = 9, topic = "Exception handling")
    static void lab9() { }

    /** Reads the annotations with reflection and checks the values. */
    static void validate(Object form) throws IllegalAccessException {
        boolean ok = true;
        for (Field f : form.getClass().getDeclaredFields()) {
            f.setAccessible(true);
            Object v = f.get(form);
            NotBlank nb = f.getAnnotation(NotBlank.class);
            if (nb != null && (v == null || v.toString().trim().isEmpty())) { System.out.println("    " + f.getName() + ": " + nb.message()); ok = false; }
            Range r = f.getAnnotation(Range.class);
            if (r != null && ((Integer) v < r.min() || (Integer) v > r.max())) { System.out.println("    " + f.getName() + ": must be between " + r.min() + " and " + r.max() + " (was " + v + ")"); ok = false; }
        }
        System.out.println("    -> " + (ok ? "VALID" : "INVALID"));
    }

    @SuppressWarnings("deprecation")
    public static void main(String[] args) throws IllegalAccessException {
        System.out.println("Validating forms with custom annotations:");
        System.out.println("  form 1 (Sandeep, Nadiad, 20, 85):");
        validate(new StudentForm("Sandeep", "Nadiad", 20, 85));
        System.out.println("  form 2 (\"\", \" \", 12, 105):");
        validate(new StudentForm("", " ", 12, 105));

        System.out.println("\nMethods marked @LabExperiment (found by reflection):");
        Method[] methods = P06_Annotations.class.getDeclaredMethods();
        java.util.Arrays.sort(methods, (x, y) -> x.getName().compareTo(y.getName()));
        for (Method m : methods) {
            LabExperiment lab = m.getAnnotation(LabExperiment.class);
            if (lab != null) System.out.println("  " + m.getName() + "() -> lab " + lab.number() + ": " + lab.topic());
        }

        Greeter g = n -> "Namaste, " + n;
        System.out.println("\n@FunctionalInterface lambda: " + g.greet("Priya"));
        System.out.println("@Deprecated oldFee(20) = " + oldFee(20) + " (compiler warns; newFee(20) = " + newFee(20) + ")");
        System.out.println("@Override makes the compiler check that a method really overrides one (see unit 3).");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit14.P06_Annotations
--------------------------------------------------------------------------------
Validating forms with custom annotations:
  form 1 (Sandeep, Nadiad, 20, 85):
    -> VALID
  form 2 ("", " ", 12, 105):
    name: name is required
    city: must not be blank
    age: must be between 16 and 60 (was 12)
    marks: must be between 0 and 100 (was 105)
    -> INVALID

Methods marked @LabExperiment (found by reflection):
  lab5() -> lab 5: JUnit
  lab9() -> lab 9: Exception handling

@FunctionalInterface lambda: Namaste, Priya
@Deprecated oldFee(20) = 20000 (compiler warns; newFee(20) = 24500)
@Override makes the compiler check that a method really overrides one (see unit 3).
*/
