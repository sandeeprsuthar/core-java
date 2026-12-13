package unit05;

/**
 * P10 - try-with-resources (Java 7): any AutoCloseable declared in try ( ... ) is closed automatically,
 * in REVERSE order, even if an exception occurs. Exceptions thrown while closing are attached to the
 * main exception as "suppressed" exceptions.
 *
 * @author sandeeprsuthar
 */
public class P10_TryWithResources {

    static class DbConnection implements AutoCloseable {
        final String name;
        DbConnection(String name) { this.name = name; System.out.println("  open  " + name); }
        void query(String sql) {
            if (sql.contains("DROP")) throw new IllegalStateException("Dangerous query blocked: " + sql);
            System.out.println("  run   " + sql + " on " + name);
        }
        @Override public void close() { System.out.println("  close " + name); }
    }

    static class FaultyResource implements AutoCloseable {
        void write(String line) { System.out.println("  log   " + line); }
        @Override public void close() throws java.io.IOException { throw new java.io.IOException("disk error while closing log file"); }
    }

    public static void main(String[] args) {
        System.out.println("1) Normal use - both resources closed automatically, last opened is closed first:");
        try (DbConnection main = new DbConnection("main-db"); DbConnection audit = new DbConnection("audit-db")) {
            main.query("SELECT * FROM student");
            audit.query("INSERT INTO log VALUES ('viewed students')");
        }

        System.out.println("\n2) Exception inside try - resources are still closed BEFORE the catch runs:");
        try (DbConnection db = new DbConnection("main-db")) {
            db.query("DROP TABLE student");
        } catch (IllegalStateException e) {
            System.out.println("  catch: " + e.getMessage());
        }

        System.out.println("\n3) Suppressed exceptions:");
        try (FaultyResource log = new FaultyResource()) {
            log.write("generating report...");
            throw new IllegalArgumentException("main error: report generation failed");
        } catch (Exception e) {
            System.out.println("  caught    : " + e.getMessage());
            for (Throwable s : e.getSuppressed()) System.out.println("  suppressed: " + s.getMessage());
        }

        System.out.println("\nBefore Java 7 you had to write try { ... } finally { if (r != null) r.close(); } by hand.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit05.P10_TryWithResources
--------------------------------------------------------------------------------
1) Normal use - both resources closed automatically, last opened is closed first:
  open  main-db
  open  audit-db
  run   SELECT * FROM student on main-db
  run   INSERT INTO log VALUES ('viewed students') on audit-db
  close audit-db
  close main-db

2) Exception inside try - resources are still closed BEFORE the catch runs:
  open  main-db
  close main-db
  catch: Dangerous query blocked: DROP TABLE student

3) Suppressed exceptions:
  log   generating report...
  caught    : main error: report generation failed
  suppressed: disk error while closing log file

Before Java 7 you had to write try { ... } finally { if (r != null) r.close(); } by hand.
*/
