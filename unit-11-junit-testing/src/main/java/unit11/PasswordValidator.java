package unit11;

import java.util.ArrayList;
import java.util.List;

/**
 * Class under test for T04 (parameterized tests): password rules of a college portal.
 * A valid password has 8-20 characters, an upper-case letter, a lower-case letter, a digit,
 * a special character, and no spaces.
 *
 * @author sandeeprsuthar
 */
public class PasswordValidator {

    public boolean isValid(String password) {
        return problems(password).isEmpty();
    }

    public List<String> problems(String p) {
        List<String> list = new ArrayList<>();
        if (p == null) { list.add("missing"); return list; }
        if (p.length() < 8 || p.length() > 20) list.add("length must be 8-20");
        if (!p.matches(".*[A-Z].*")) list.add("needs an upper-case letter");
        if (!p.matches(".*[a-z].*")) list.add("needs a lower-case letter");
        if (!p.matches(".*\\d.*")) list.add("needs a digit");
        if (!p.matches(".*[^A-Za-z0-9\\s].*")) list.add("needs a special character");
        if (p.contains(" ")) list.add("must not contain spaces");
        return list;
    }

    /** 0 = very weak ... 5 = very strong */
    public int strength(String p) {
        if (p == null) return 0;
        int s = 0;
        if (p.length() >= 8) s++;
        if (p.length() >= 12) s++;
        if (p.matches(".*[A-Z].*") && p.matches(".*[a-z].*")) s++;
        if (p.matches(".*\\d.*")) s++;
        if (p.matches(".*[^A-Za-z0-9\\s].*")) s++;
        return s;
    }
}
