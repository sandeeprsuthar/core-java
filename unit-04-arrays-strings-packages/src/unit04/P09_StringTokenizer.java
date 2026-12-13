package unit04;

import java.util.StringTokenizer;

/**
 * P09 - java.util.StringTokenizer: breaks a string into tokens using delimiter characters.
 * (For new code String.split() with a regular expression is usually preferred; both are shown.)
 *
 * @author sandeeprsuthar
 */
public class P09_StringTokenizer {

    public static void main(String[] args) {
        String sentence = "Java is simple, object-oriented and portable";
        StringTokenizer st = new StringTokenizer(sentence);             // default delimiters: space, tab, newline
        System.out.println("countTokens() = " + st.countTokens());
        int i = 1;
        while (st.hasMoreTokens()) System.out.println("  token " + (i++) + ": " + st.nextToken());

        System.out.println("\nSeveral delimiters at once (space , - ):");
        StringTokenizer multi = new StringTokenizer(sentence, " ,-");
        StringBuilder sb = new StringBuilder();
        while (multi.hasMoreTokens()) sb.append('[').append(multi.nextToken()).append(']');
        System.out.println("  " + sb);

        System.out.println("\nreturnDelims = true keeps the delimiters as tokens (useful for expressions):");
        StringTokenizer expr = new StringTokenizer("12+7*3-4", "+-*/", true);
        StringBuilder parts = new StringBuilder();
        while (expr.hasMoreTokens()) parts.append(expr.nextToken()).append(" | ");
        System.out.println("  " + parts);

        System.out.println("\nReal world: parse CSV records of a student file");
        String[] records = {"22IT001,Sandeep Suthar,IT,8.75", "22IT002,Priya Shah,IT,9.10", "22CE015,Rahul Patel,CE,7.45"};
        double total = 0;
        for (String rec : records) {
            StringTokenizer t = new StringTokenizer(rec, ",");
            String id = t.nextToken(), name = t.nextToken(), branch = t.nextToken();
            double cgpa = Double.parseDouble(t.nextToken());
            total += cgpa;
            System.out.printf("  %-8s %-15s %-3s %.2f%n", id, name, branch, cgpa);
        }
        System.out.printf("  Average CGPA: %.2f%n", total / records.length);

        System.out.println("\nReal world: read key=value settings");
        String config = "host=localhost;port=8080;debug=true";
        StringTokenizer pairs = new StringTokenizer(config, ";");
        while (pairs.hasMoreTokens()) {
            StringTokenizer kv = new StringTokenizer(pairs.nextToken(), "=");
            System.out.println("  " + kv.nextToken() + " -> " + kv.nextToken());
        }

        System.out.println("\nStringTokenizer vs split() with an empty field \"a,,b\":");
        System.out.println("  tokenizer tokens: " + new StringTokenizer("a,,b", ",").countTokens() + " (skips empty fields)");
        System.out.println("  split(\",\") parts: " + "a,,b".split(",").length + " (keeps the empty field)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P09_StringTokenizer
--------------------------------------------------------------------------------
countTokens() = 6
  token 1: Java
  token 2: is
  token 3: simple,
  token 4: object-oriented
  token 5: and
  token 6: portable

Several delimiters at once (space , - ):
  [Java][is][simple][object][oriented][and][portable]

returnDelims = true keeps the delimiters as tokens (useful for expressions):
  12 | + | 7 | * | 3 | - | 4 | 

Real world: parse CSV records of a student file
  22IT001  Sandeep Suthar  IT  8.75
  22IT002  Priya Shah      IT  9.10
  22CE015  Rahul Patel     CE  7.45
  Average CGPA: 8.43

Real world: read key=value settings
  host -> localhost
  port -> 8080
  debug -> true

StringTokenizer vs split() with an empty field "a,,b":
  tokenizer tokens: 2 (skips empty fields)
  split(",") parts: 3 (keeps the empty field)
*/
