package unit09;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

/**
 * P10 - Real world: analyse a server log file (data/app.log) like an operations engineer.
 * Reads line by line (works for huge files too), counts levels, finds the module with most errors,
 * counts repeated failures, and lists the busiest hour.
 *
 * @author sandeeprsuthar
 */
public class P10_LogFileAnalyzer {

    public static void main(String[] args) throws IOException {
        Map<String, Integer> levels = new TreeMap<>(), errorModules = new TreeMap<>(), hours = new TreeMap<>();
        int total = 0, timeouts = 0;
        String firstError = null;

        try (BufferedReader in = new BufferedReader(new FileReader("data/app.log"))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                total++;
                // format: 2026-12-01 09:00:01 INFO  [main] message
                String[] p = line.split("\\s+", 5);
                String level = p[2], module = p[3].replaceAll("[\\[\\]]", ""), hour = p[1].substring(0, 2) + ":00";
                levels.merge(level, 1, Integer::sum);
                hours.merge(hour, 1, Integer::sum);
                if (level.equals("ERROR")) {
                    errorModules.merge(module, 1, Integer::sum);
                    if (firstError == null) firstError = p[1] + " " + p[4];
                }
                if (line.contains("Gateway timeout")) timeouts++;
            }
        }

        System.out.println("Log summary for data/app.log");
        System.out.println("  total lines : " + total);
        for (Map.Entry<String, Integer> e : levels.entrySet())
            System.out.printf("  %-5s : %2d  %s%n", e.getKey(), e.getValue(), bar(e.getValue()));
        System.out.println("  errors by module: " + errorModules);
        String worst = null;
        for (Map.Entry<String, Integer> e : errorModules.entrySet()) if (worst == null || e.getValue() > errorModules.get(worst)) worst = e.getKey();
        System.out.println("  module with most errors: " + worst);
        System.out.println("  first error at " + firstError);
        System.out.println("  payment gateway timeouts: " + timeouts + (timeouts >= 3 ? "  -> ALERT: contact the payment provider" : ""));
        String busiest = null;
        for (Map.Entry<String, Integer> e : hours.entrySet()) if (busiest == null || e.getValue() > hours.get(busiest)) busiest = e.getKey();
        System.out.println("  busiest hour: " + busiest + " (" + hours.get(busiest) + " log lines)");
    }

    static String bar(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append('#');
        return sb.toString();
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P10_LogFileAnalyzer
--------------------------------------------------------------------------------
Log summary for data/app.log
  total lines : 14
  ERROR :  5  #####
  INFO  :  6  ######
  WARN  :  3  ###
  errors by module: {auth=1, db=1, payment=3}
  module with most errors: payment
  first error at 09:13:02 Account 'admin' locked after 3 failed attempts
  payment gateway timeouts: 3  -> ALERT: contact the payment provider
  busiest hour: 09:00 (5 log lines)
*/
