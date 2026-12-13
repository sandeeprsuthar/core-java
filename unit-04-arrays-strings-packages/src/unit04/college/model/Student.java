package unit04.college.model;

/**
 * A public class in package unit04.college.model. (Used by P10 and P13.)
 *
 * @author sandeeprsuthar
 */
public class Student extends Person {
    private final int[] marks;

    public Student(String id, String name, int... marks) {
        super(id, name);
        this.marks = marks.clone();
    }

    public double percentage() {
        int sum = 0;
        for (int m : marks) sum += m;
        return marks.length == 0 ? 0 : (double) sum / marks.length;
    }

    @Override
    public String role() { return "Student"; }
}
