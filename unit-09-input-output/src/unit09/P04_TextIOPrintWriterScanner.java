package unit09;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * P04 - Text input/output with PrintWriter (write formatted text) and Scanner (read and parse text).
 * Real world: write an invoice file, then read it back and verify the total.
 *
 * @author sandeeprsuthar
 */
public class P04_TextIOPrintWriterScanner {

    public static void main(String[] args) throws FileNotFoundException {
        new File("output").mkdirs();
        String[] items = {"Keyboard", "Mouse", "Monitor 24in", "HDMI cable"};
        int[] qty = {2, 3, 1, 4};
        double[] price = {899.0, 449.5, 10999.0, 299.0};

        try (PrintWriter pw = new PrintWriter("output/invoice.txt")) {        // creates or overwrites the file
            pw.println("# INVOICE INV-2026-1213");
            pw.println("# item;qty;price");
            for (int i = 0; i < items.length; i++) pw.printf("%s;%d;%.2f%n", items[i], qty[i], price[i]);
            pw.println("# end");
        }
        System.out.println("Written output/invoice.txt:");
        try (Scanner show = new Scanner(new File("output/invoice.txt"))) {
            while (show.hasNextLine()) System.out.println("  " + show.nextLine());
        }

        System.out.println("\nReading it back with Scanner and a ';' delimiter:");
        double total = 0;
        int lines = 0;
        try (Scanner sc = new Scanner(new File("output/invoice.txt"))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.startsWith("#")) continue;                             // skip comment lines
                Scanner parts = new Scanner(line).useDelimiter(";");
                String item = parts.next();
                int q = parts.nextInt();
                double p = Double.parseDouble(parts.next());
                parts.close();
                System.out.printf("  %-14s %d x %9.2f = %10.2f%n", item, q, p, q * p);
                total += q * p;
                lines++;
            }
        }
        System.out.printf("  %d items, invoice total Rs. %.2f, with 18%% GST Rs. %.2f%n", lines, total, total * 1.18);

        System.out.println("\nScanner reading numbers from a String:");
        Scanner nums = new Scanner("10 20 abc 30 4.5");
        int sum = 0;
        while (nums.hasNext()) {
            if (nums.hasNextInt()) sum += nums.nextInt();
            else System.out.println("  skipped non-integer token: " + nums.next());
        }
        System.out.println("  sum of integers = " + sum);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P04_TextIOPrintWriterScanner
--------------------------------------------------------------------------------
Written output/invoice.txt:
  # INVOICE INV-2026-1213
  # item;qty;price
  Keyboard;2;899.00
  Mouse;3;449.50
  Monitor 24in;1;10999.00
  HDMI cable;4;299.00
  # end

Reading it back with Scanner and a ';' delimiter:
  Keyboard       2 x    899.00 =    1798.00
  Mouse          3 x    449.50 =    1348.50
  Monitor 24in   1 x  10999.00 =   10999.00
  HDMI cable     4 x    299.00 =    1196.00
  4 items, invoice total Rs. 15341.50, with 18% GST Rs. 18102.97

Scanner reading numbers from a String:
  skipped non-integer token: abc
  skipped non-integer token: 4.5
  sum of integers = 60
*/
