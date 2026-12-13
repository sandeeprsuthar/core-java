package unit04.college.model;

/**
 * Faculty member. (Used by P13.)
 *
 * @author sandeeprsuthar
 */
public class Faculty extends Person {
    private final String subject;

    public Faculty(String id, String name, String subject) {
        super(id, name);
        this.subject = subject;
    }

    public String getSubject() { return subject; }

    @Override
    public String role() { return "Faculty"; }
}
