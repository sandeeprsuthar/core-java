package unit05;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * P06 - Checked vs unchecked exceptions.
 *   checked   : extends Exception (not RuntimeException). Checked at COMPILE time; usually caused by
 *               things outside the program (missing file, network down). Must catch or declare.
 *   unchecked : extends RuntimeException. Not checked by the compiler; usually a programming bug
 *               (null, bad index, bad cast). Fix the code rather than catching everywhere.
 *
 * @author sandeeprsuthar
 */
public class P06_CheckedVsUnchecked {

    public static void main(String[] args) {
        System.out.println("Checked: reading a file that does not exist");
        try (BufferedReader r = new BufferedReader(new FileReader("no-such-marks-file.txt"))) {
            System.out.println(r.readLine());
        } catch (FileNotFoundException e) {
            System.out.println("  FileNotFoundException: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("  IOException: " + e.getMessage());
        }

        System.out.println("Checked: Thread.sleep can be interrupted");
        try {
            Thread.sleep(10);
            System.out.println("  slept 10 ms (InterruptedException had to be handled)");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Checked: Class.forName with a wrong name");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("  MySQL driver found");
        } catch (ClassNotFoundException e) {
            System.out.println("  ClassNotFoundException: " + e.getMessage() + " (driver jar not on the classpath)");
        }

        System.out.println("\nUnchecked: better PREVENTED than caught");
        String name = null;
        System.out.println("  Bug version would throw NullPointerException; safe version: length = " + (name == null ? 0 : name.length()));
        int[] arr = {1, 2, 3};
        int index = 5;
        System.out.println("  Check index before use: " + (index < arr.length ? String.valueOf(arr[index]) : "index " + index + " not available"));
        Object o = "text";
        System.out.println("  Check type before cast: " + (o instanceof Integer ? "Integer" : "not an Integer, cast skipped"));

        System.out.println("\n           | Checked                       | Unchecked");
        System.out.println(" Parent    | Exception                     | RuntimeException");
        System.out.println(" Compiler  | forces catch or throws        | no check");
        System.out.println(" Cause     | outside world (file, network) | bug in code");
        System.out.println(" Examples  | IOException, SQLException     | NullPointer, ArithmeticException");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P06_CheckedVsUnchecked
--------------------------------------------------------------------------------
Checked: reading a file that does not exist
  FileNotFoundException: no-such-marks-file.txt (No such file or directory)
Checked: Thread.sleep can be interrupted
  slept 10 ms (InterruptedException had to be handled)
Checked: Class.forName with a wrong name
  ClassNotFoundException: com.mysql.cj.jdbc.Driver (driver jar not on the classpath)

Unchecked: better PREVENTED than caught
  Bug version would throw NullPointerException; safe version: length = 0
  Check index before use: index 5 not available
  Check type before cast: not an Integer, cast skipped

           | Checked                       | Unchecked
 Parent    | Exception                     | RuntimeException
 Compiler  | forces catch or throws        | no check
 Cause     | outside world (file, network) | bug in code
 Examples  | IOException, SQLException     | NullPointer, ArithmeticException
*/
