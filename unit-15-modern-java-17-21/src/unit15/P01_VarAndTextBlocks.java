package unit15;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * P01 - Modern Java (needs JDK 21): 'var' (Java 10) and text blocks (Java 15), plus handy newer String
 * methods (Java 11+).
 *   var     : the compiler infers the type of a LOCAL variable from its initial value (still statically typed)
 *   """...""" : a multi-line string literal - no \n and + needed (JSON, SQL, HTML)
 *
 * @author sandeeprsuthar
 */
public class P01_VarAndTextBlocks {

    public static void main(String[] args) {
        var name = "Sandeep";                          // String
        var marks = 87;                                // int
        var cgpa = 8.75;                               // double
        var subjects = new ArrayList<String>();        // ArrayList<String>
        subjects.add("Java");
        subjects.add("DBMS");
        var byCity = new HashMap<String, List<String>>();
        byCity.computeIfAbsent("Nadiad", k -> new ArrayList<>()).add(name);
        System.out.println("var types: " + ((Object) name).getClass().getSimpleName() + ", " + ((Object) marks).getClass().getSimpleName()
                + ", " + ((Object) cgpa).getClass().getSimpleName() + ", " + subjects.getClass().getSimpleName() + " " + subjects + ", " + byCity);
        for (var s : subjects) System.out.print(s.toUpperCase() + " ");
        System.out.println("<- var in a for-each loop");
        // var x;           // ERROR: cannot infer type without an initializer
        // var y = null;    // ERROR: variable initializer is 'null'
        // name = 42;       // ERROR: name is a String, var does not make Java dynamic

        String json = """
                {
                  "enrollment": "22IT001",
                  "name": "%s",
                  "subjects": ["Java", "DBMS"],
                  "cgpa": %.2f
                }
                """.formatted(name, cgpa);
        System.out.println("\nJSON text block:\n" + json);

        String sql = """
                SELECT s.name, AVG(m.marks) AS avg_marks
                FROM student s JOIN marks m ON m.student_id = s.id
                WHERE s.branch = 'IT'
                GROUP BY s.name
                ORDER BY avg_marks DESC;""";
        System.out.println("SQL text block (" + sql.lines().count() + " lines):\n" + sql);

        System.out.println("\nNewer String methods:");
        System.out.println("  \"  hi  \".strip() = [" + "  hi  ".strip() + "], isBlank(\"   \") = " + "   ".isBlank());
        System.out.println("  \"ab\".repeat(3) = " + "ab".repeat(3) + ", \"Java\".indent(4) = [" + "Java".indent(4).stripTrailing() + "]");
        System.out.println("  List.of / Map.of (immutable): " + List.of(1, 2, 3) + " " + java.util.Map.of("k", "v"));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit15.P01_VarAndTextBlocks
--------------------------------------------------------------------------------
var types: String, Integer, Double, ArrayList [Java, DBMS], {Nadiad=[Sandeep]}
JAVA DBMS <- var in a for-each loop

JSON text block:
{
  "enrollment": "22IT001",
  "name": "Sandeep",
  "subjects": ["Java", "DBMS"],
  "cgpa": 8.75
}

SQL text block (5 lines):
SELECT s.name, AVG(m.marks) AS avg_marks
FROM student s JOIN marks m ON m.student_id = s.id
WHERE s.branch = 'IT'
GROUP BY s.name
ORDER BY avg_marks DESC;

Newer String methods:
  "  hi  ".strip() = [hi], isBlank("   ") = true
  "ab".repeat(3) = ababab, "Java".indent(4) = [    Java]
  List.of / Map.of (immutable): [1, 2, 3] {k=v}
*/
