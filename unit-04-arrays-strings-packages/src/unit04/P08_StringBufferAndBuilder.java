package unit04;

/**
 * P08 - Lab experiment 3 (StringBuffer): a MUTABLE sequence of characters.
 * StringBuffer is thread-safe (synchronized); StringBuilder (Java 5) is the same API without
 * synchronization, so it is faster in single-threaded code.
 *
 * Note: timing numbers differ on every computer.
 *
 * @author sandeeprsuthar
 */
public class P08_StringBufferAndBuilder {

    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Java");
        System.out.println("Start          : " + sb + "  length " + sb.length() + ", capacity " + sb.capacity() + " (16 + initial length)");

        sb.append(" Programming");
        System.out.println("append         : " + sb);
        sb.insert(0, "Core ");
        System.out.println("insert(0, ..)  : " + sb);
        sb.replace(0, 4, "Advanced");
        System.out.println("replace(0,4,..): " + sb);
        sb.delete(8, 13);
        System.out.println("delete(8, 13)  : " + sb);
        sb.deleteCharAt(sb.length() - 1);
        System.out.println("deleteCharAt   : " + sb);
        sb.setCharAt(0, 'a');
        System.out.println("setCharAt(0,a) : " + sb);
        System.out.println("indexOf(\"Prog\"): " + sb.indexOf("Prog") + ", charAt(2): " + sb.charAt(2));
        System.out.println("reverse        : " + new StringBuffer("stressed").reverse());
        sb.setLength(4);
        System.out.println("setLength(4)   : " + sb);

        StringBuffer chained = new StringBuffer().append("Roll: ").append(101).append(", CGPA: ").append(8.75).append(", Passed: ").append(true);
        System.out.println("Method chaining: " + chained);

        StringBuffer cap = new StringBuffer();
        System.out.print("Capacity growth while appending: " + cap.capacity());
        for (int i = 0; i < 40; i++) {
            int before = cap.capacity();
            cap.append('x');
            if (cap.capacity() != before) System.out.print(" -> " + cap.capacity());
        }
        System.out.println("  (new = old * 2 + 2)");

        System.out.println("\nReal world: build a CSV line and an HTML table row");
        String[] cols = {"22IT001", "Sandeep", "IT", "8.75"};
        StringBuilder csv = new StringBuilder();
        StringBuilder html = new StringBuilder("<tr>");
        for (int i = 0; i < cols.length; i++) {
            if (i > 0) csv.append(',');
            csv.append(cols[i]);
            html.append("<td>").append(cols[i]).append("</td>");
        }
        html.append("</tr>");
        System.out.println("  " + csv);
        System.out.println("  " + html);

        System.out.println("\nWhy not String in a loop? Joining 20,000 numbers:");
        int n = 20000;
        long t1 = System.nanoTime();
        String s = "";
        for (int i = 0; i < n; i++) s += i;               // creates a new String every time
        long t2 = System.nanoTime();
        StringBuffer buf = new StringBuffer();
        for (int i = 0; i < n; i++) buf.append(i);
        long t3 = System.nanoTime();
        StringBuilder bld = new StringBuilder();
        for (int i = 0; i < n; i++) bld.append(i);
        long t4 = System.nanoTime();
        System.out.printf("  String concatenation: %6d ms%n", (t2 - t1) / 1_000_000);
        System.out.printf("  StringBuffer        : %6d ms%n", (t3 - t2) / 1_000_000);
        System.out.printf("  StringBuilder       : %6d ms%n", (t4 - t3) / 1_000_000);
        System.out.println("  Same result? " + (s.equals(buf.toString()) && s.contentEquals(bld)));

        System.out.println("\n             | String          | StringBuffer       | StringBuilder");
        System.out.println(" Mutable     | no              | yes                | yes");
        System.out.println(" Thread-safe | yes (immutable) | yes (synchronized) | no");
        System.out.println(" Speed       | slow in loops   | fast               | fastest");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit04.P08_StringBufferAndBuilder
--------------------------------------------------------------------------------
Start          : Java  length 4, capacity 20 (16 + initial length)
append         : Java Programming
insert(0, ..)  : Core Java Programming
replace(0,4,..): Advanced Java Programming
delete(8, 13)  : Advanced Programming
deleteCharAt   : Advanced Programmin
setCharAt(0,a) : advanced Programmin
indexOf("Prog"): 9, charAt(2): v
reverse        : desserts
setLength(4)   : adva
Method chaining: Roll: 101, CGPA: 8.75, Passed: true
Capacity growth while appending: 16 -> 34 -> 70  (new = old * 2 + 2)

Real world: build a CSV line and an HTML table row
  22IT001,Sandeep,IT,8.75
  <tr><td>22IT001</td><td>Sandeep</td><td>IT</td><td>8.75</td></tr>

Why not String in a loop? Joining 20,000 numbers:
  String concatenation:    584 ms
  StringBuffer        :      1 ms
  StringBuilder       :      1 ms
  Same result? true

             | String          | StringBuffer       | StringBuilder
 Mutable     | no              | yes                | yes
 Thread-safe | yes (immutable) | yes (synchronized) | no
 Speed       | slow in loops   | fast               | fastest
*/
