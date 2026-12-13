package unit09;

import java.io.File;
import java.io.IOException;

/**
 * P01 - File management with java.io.File.
 * A File object is a PATH - it does not open or read the file. It can create, inspect, list, rename
 * and delete files and folders.
 *
 * Run from the unit folder (unit-09-input-output) so the relative path "data" is found.
 * In IntelliJ/NetBeans set the working directory to this folder (see README).
 *
 * @author sandeeprsuthar
 */
public class P01_FileClass {

    public static void main(String[] args) throws IOException {
        File data = new File("data");
        System.out.println("data folder exists? " + data.exists() + ", is directory? " + data.isDirectory());

        System.out.println("\nFiles in data/:");
        String[] names = data.list();
        java.util.Arrays.sort(names);
        for (String n : names) {
            File f = new File(data, n);
            System.out.printf("  %-14s %5d bytes  readable=%b%n", n, f.length(), f.canRead());
        }

        File csv = new File("data/students.csv");
        System.out.println("\nDetails of " + csv.getPath());
        System.out.println("  getName()      = " + csv.getName());
        System.out.println("  getParent()    = " + csv.getParent());
        System.out.println("  isAbsolute()   = " + csv.isAbsolute() + " (a relative path; getAbsolutePath() adds the current folder)");
        System.out.println("  isFile()       = " + csv.isFile() + ", isHidden() = " + csv.isHidden());
        System.out.println("  extension      = " + csv.getName().substring(csv.getName().lastIndexOf('.') + 1));
        System.out.println("  lastModified() is a date: " + (csv.lastModified() > 0));

        File out = new File("output/reports/2026");
        System.out.println("\nmkdirs() output/reports/2026 -> " + out.mkdirs());
        File report = new File(out, "december.txt");
        System.out.println("createNewFile() december.txt -> " + report.createNewFile());
        System.out.println("createNewFile() again        -> " + report.createNewFile() + " (already exists)");
        File renamed = new File(out, "dec-final.txt");
        System.out.println("renameTo(dec-final.txt)      -> " + report.renameTo(renamed));
        System.out.println("exists? december.txt " + report.exists() + ", dec-final.txt " + renamed.exists());

        File[] txt = out.listFiles((dir, name) -> name.endsWith(".txt"));   // FilenameFilter
        System.out.println("listFiles(*.txt) in output/reports/2026 -> " + txt.length + " file(s)");

        System.out.println("delete() dec-final.txt -> " + renamed.delete());
        System.out.println("delete() folder 2026   -> " + out.delete() + " (a folder can be deleted only when empty)");
        new File("output/reports").delete();
        new File("output").delete();

        System.out.println("\nFile.separator on this OS = '" + File.separator + "' (\\ on Windows, / on Linux and macOS)");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P01_FileClass
--------------------------------------------------------------------------------
data folder exists? true, is directory? true

Files in data/:
  app.log          923 bytes  readable=true
  quote.txt        168 bytes  readable=true
  students.csv     310 bytes  readable=true

Details of data/students.csv
  getName()      = students.csv
  getParent()    = data
  isAbsolute()   = false (a relative path; getAbsolutePath() adds the current folder)
  isFile()       = true, isHidden() = false
  extension      = csv
  lastModified() is a date: true

mkdirs() output/reports/2026 -> true
createNewFile() december.txt -> true
createNewFile() again        -> false (already exists)
renameTo(dec-final.txt)      -> true
exists? december.txt false, dec-final.txt true
listFiles(*.txt) in output/reports/2026 -> 1 file(s)
delete() dec-final.txt -> true
delete() folder 2026   -> true (a folder can be deleted only when empty)

File.separator on this OS = '/' (\ on Windows, / on Linux and macOS)
*/
