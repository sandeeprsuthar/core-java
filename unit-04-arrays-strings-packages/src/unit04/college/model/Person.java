package unit04.college.model;

/**
 * Base class for people in the college. (Used by P10 and P13.)
 *
 * @author sandeeprsuthar
 */
public abstract class Person implements Identifiable {
    protected final String id;
    protected final String name;

    protected Person(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public abstract String role();

    @Override
    public String toString() { return role() + " " + id + " " + name; }
}
