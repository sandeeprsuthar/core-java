package unit09;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * P09 - Real world (Lab 11, File I/O): read student marks from a CSV file, compute results, and write
 * two output files: a formatted result report (TXT) and a CSV of failed students for re-exam.
 * Bad lines are reported and skipped instead of crashing the program.
 *
 * @author sandeeprsuthar
 */
public class P09_CsvStudentReport {

    static class Result {
        String id, name, branch; int total, min; double pct;
        String grade() { return min < 40 ? "FAIL" : pct >= 85 ? "A+" : pct >= 70 ? "A" : pct >= 55 ? "B" : "C"; }
    }

    public static void main(String[] args) throws IOException {
        List<Result> results = new ArrayList<>();
        String[] subjects;
        try (BufferedReader in = new BufferedReader(new FileReader("data/students.csv"))) {
            String[] header = in.readLine().split(",");
            subjects = java.util.Arrays.copyOfRange(header, 3, header.length);
            String line;
            int lineNo = 1;
            while ((line = in.readLine()) != null) {
                lineNo++;
                try {
                    String[] f = line.split(",");
                    Result r = new Result();
                    r.id = f[0]; r.name = f[1]; r.branch = f[2]; r.min = 100;
                    for (int i = 3; i < f.length; i++) { int m = Integer.parseInt(f[i].trim()); r.total += m; r.min = Math.min(r.min, m); }
                    r.pct = r.total / (double) subjects.length;
                    results.add(r);
                } catch (RuntimeException e) {
                    System.out.println("Skipping bad line " + lineNo + ": " + e.getMessage());
                }
            }
        }
        results.sort((a, b) -> Double.compare(b.pct, a.pct));                       // rank by percentage

        new File("output").mkdirs();
        try (PrintWriter rep = new PrintWriter("output/result-report.txt"); PrintWriter fail = new PrintWriter("output/re-exam.csv")) {
            rep.println("SEMESTER RESULT REPORT  (subjects: " + String.join(", ", subjects) + ")");
            rep.printf("%-4s %-8s %-15s %-3s %6s %7s %s%n", "Rank", "ID", "Name", "Br", "Total", "%", "Grade");
            fail.println("enrollment,name,lowest_mark");
            int rank = 0, failed = 0;
            for (Result r : results) {
                rep.printf("%-4d %-8s %-15s %-3s %6d %6.1f%% %s%n", ++rank, r.id, r.name, r.branch, r.total, r.pct, r.grade());
                if (r.min < 40) { fail.println(r.id + "," + r.name + "," + r.min); failed++; }
            }
            rep.printf("%nStudents: %d, passed: %d, failed: %d, topper: %s%n", results.size(), results.size() - failed, failed, results.get(0).name);
        }

        System.out.println("Input : data/students.csv (" + results.size() + " students)");
        System.out.println("Output: output/result-report.txt and output/re-exam.csv\n");
        for (String f : new String[]{"output/result-report.txt", "output/re-exam.csv"}) {
            System.out.println("----- " + f);
            try (BufferedReader r = new BufferedReader(new FileReader(f))) {
                String l;
                while ((l = r.readLine()) != null) System.out.println(l);
            }
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P09_CsvStudentReport
--------------------------------------------------------------------------------
Input : data/students.csv (7 students)
Output: output/result-report.txt and output/re-exam.csv

----- output/result-report.txt
SEMESTER RESULT REPORT  (subjects: oop, dbms, ds, maths, cn)
Rank ID       Name            Br   Total       % Grade
1    22IT002  Priya Shah      IT     451   90.2% A+
2    22IT006  Ananya Rao      IT     448   89.6% A+
3    22CE004  Kavya Joshi     CE     403   80.6% A
4    22IT001  Sandeep Suthar  IT     392   78.4% A
5    22CE005  Mehul Desai     CE     293   58.6% FAIL
6    22CE007  Harsh Modi      CE     271   54.2% C
7    22IT003  Rahul Patel     IT     225   45.0% FAIL

Students: 7, passed: 5, failed: 2, topper: Priya Shah
----- output/re-exam.csv
enrollment,name,lowest_mark
22CE005,Mehul Desai,35
22IT003,Rahul Patel,38
*/
