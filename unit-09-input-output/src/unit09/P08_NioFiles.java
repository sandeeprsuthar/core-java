package unit09;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * P08 - Extra: the modern file API java.nio.file (Java 7/8): Path, Paths and the Files helper class.
 * Many tasks that need a loop with java.io become one line.
 *
 * @author sandeeprsuthar
 */
public class P08_NioFiles {

    public static void main(String[] args) throws IOException {
        Path csv = Paths.get("data", "students.csv");
        System.out.println("Path: " + csv + ", file name: " + csv.getFileName() + ", parent: " + csv.getParent());
        System.out.println("exists=" + Files.exists(csv) + ", size=" + Files.size(csv) + " bytes, readable=" + Files.isReadable(csv));

        List<String> lines = Files.readAllLines(csv, StandardCharsets.UTF_8);       // whole file in one call
        System.out.println("\nreadAllLines -> " + lines.size() + " lines; header: " + lines.get(0));

        try (Stream<String> s = Files.lines(csv)) {                                   // lazy stream of lines (Java 8)
            List<String> itStudents = s.skip(1).filter(l -> l.split(",")[2].equals("IT")).map(l -> l.split(",")[1]).collect(Collectors.toList());
            System.out.println("Files.lines + stream: IT students = " + itStudents);
        }

        Path outDir = Paths.get("output", "nio");
        Files.createDirectories(outDir);
        Path notes = outDir.resolve("notes.txt");
        Files.write(notes, Arrays.asList("line 1", "line 2"), StandardCharsets.UTF_8);
        Files.write(notes, Arrays.asList("line 3 (appended)"), StandardCharsets.UTF_8, StandardOpenOption.APPEND);
        System.out.println("\nWrote and appended " + notes + ": " + Files.readAllLines(notes));

        Path copy = outDir.resolve("students-backup.csv");
        Files.copy(csv, copy, StandardCopyOption.REPLACE_EXISTING);
        Path moved = outDir.resolve("students-old.csv");
        Files.move(copy, moved, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("copy then move -> backup exists? " + Files.exists(copy) + ", old exists? " + Files.exists(moved));

        System.out.println("\nWalking the data folder:");
        try (Stream<Path> walk = Files.walk(Paths.get("data"))) {
            walk.filter(Files::isRegularFile).sorted().forEach(p -> {
                try { System.out.printf("  %-22s %5d bytes%n", p, Files.size(p)); } catch (IOException e) { throw new RuntimeException(e); }
            });
        }
        System.out.println("Absolute vs relative: " + csv.isAbsolute() + " / normalize(\"data/../data/x\") = " + Paths.get("data/../data/x").normalize());
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P08_NioFiles
--------------------------------------------------------------------------------
Path: data/students.csv, file name: students.csv, parent: data
exists=true, size=310 bytes, readable=true

readAllLines -> 8 lines; header: enrollment,name,branch,oop,dbms,ds,maths,cn
Files.lines + stream: IT students = [Sandeep Suthar, Priya Shah, Rahul Patel, Ananya Rao]

Wrote and appended output/nio/notes.txt: [line 1, line 2, line 3 (appended)]
copy then move -> backup exists? false, old exists? true

Walking the data folder:
  data/app.log             923 bytes
  data/quote.txt           168 bytes
  data/students.csv        310 bytes
Absolute vs relative: false / normalize("data/../data/x") = data/x
*/
