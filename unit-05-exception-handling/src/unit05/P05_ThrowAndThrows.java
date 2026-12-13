package unit05;

import java.io.IOException;

/**
 * P05 - throw and throws.
 *   throw  : actually raises an exception object                throw new IllegalArgumentException("...");
 *   throws : in a method header, declares which CHECKED exceptions the caller must handle (exception specification)
 *
 * @author sandeeprsuthar
 */
public class P05_ThrowAndThrows {

    /** Validates input and throws unchecked exceptions for invalid arguments. */
    static double emi(double principal, double annualRate, int months) {
        if (principal <= 0) throw new IllegalArgumentException("principal must be positive: " + principal);
        if (months < 1 || months > 360) throw new IllegalArgumentException("months must be 1-360: " + months);
        double r = annualRate / 12 / 100;
        return r == 0 ? principal / months : principal * r * Math.pow(1 + r, months) / (Math.pow(1 + r, months) - 1);
    }

    /** Declares a checked exception: callers MUST catch it or declare it themselves. */
    static String download(String url) throws IOException {
        if (!url.startsWith("https://")) throw new IOException("Insecure or invalid URL: " + url);
        return "file from " + url;
    }

    /** Passes the checked exception on to its own caller by declaring it again. */
    static String backup(String url) throws IOException {
        return "backup of " + download(url);
    }

    public static void main(String[] args) {
        double[][] loans = {{500000, 9.5, 60}, {-1000, 9, 12}, {200000, 0, 400}};
        for (double[] l : loans) {
            try {
                System.out.printf("EMI for %.0f at %.1f%% for %d months = %.2f%n", l[0], l[1], (int) l[2], emi(l[0], l[1], (int) l[2]));
            } catch (IllegalArgumentException e) {
                System.out.println("Rejected: " + e.getMessage());
            }
        }

        String[] urls = {"https://ddu.ac.in/syllabus.pdf", "ftp://old-server/file"};
        for (String u : urls) {
            try {
                System.out.println(backup(u));
            } catch (IOException e) {
                System.out.println("Backup failed: " + e.getMessage());
            }
        }
        // String s = download("x");   // ERROR: unreported exception IOException; must be caught or declared to be thrown
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P05_ThrowAndThrows
--------------------------------------------------------------------------------
EMI for 500000 at 9.5% for 60 months = 10500.93
Rejected: principal must be positive: -1000.0
Rejected: months must be 1-360: 400
backup of file from https://ddu.ac.in/syllabus.pdf
Backup failed: Insecure or invalid URL: ftp://old-server/file
*/
