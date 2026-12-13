package unit09;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

/**
 * P03 - Character streams: read/write TEXT as characters (16-bit Unicode), not raw bytes.
 *   Reader -> FileReader, BufferedReader (readLine), InputStreamReader (choose the encoding)
 *   Writer -> FileWriter, BufferedWriter (newLine), OutputStreamWriter
 * Always state the encoding (UTF-8) when the text may contain non-English characters.
 *
 * @author sandeeprsuthar
 */
public class P03_CharacterStreams {

    public static void main(String[] args) throws IOException {
        new File("output").mkdirs();

        System.out.println("1) BufferedReader.readLine() with line numbers (data/quote.txt):");
        try (BufferedReader r = new BufferedReader(new FileReader("data/quote.txt"))) {
            String line;
            int no = 0;
            while ((line = r.readLine()) != null) System.out.printf("  %2d | %s%n", ++no, line);
        }

        System.out.println("\n2) Writing multilingual text in UTF-8:");
        String[] greetings = {"English: Welcome", "Hindi: स्वागत (svagat)", "Gujarati: સ્વાગત (svagat)"};
        try (BufferedWriter w = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("output/welcome.txt"), StandardCharsets.UTF_8))) {
            for (String g : greetings) { w.write(g); w.newLine(); }
        }
        File f = new File("output/welcome.txt");
        int chars = 0;
        try (Reader r = new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8)) {
            while (r.read() != -1) chars++;
        }
        System.out.println("  welcome.txt: " + f.length() + " bytes on disk but " + chars + " characters");
        System.out.println("  (Indian-language letters take 3 bytes each in UTF-8, English letters 1 byte)");

        System.out.println("\n3) Counting characters, words and lines (like the 'wc' command):");
        int lines = 0, words = 0, letters = 0;
        try (BufferedReader r = new BufferedReader(new FileReader("data/quote.txt"))) {
            String line;
            while ((line = r.readLine()) != null) {
                lines++;
                words += line.trim().isEmpty() ? 0 : line.trim().split("\\s+").length;
                for (char c : line.toCharArray()) if (Character.isLetter(c)) letters++;
            }
        }
        System.out.println("  quote.txt -> lines " + lines + ", words " + words + ", letters " + letters);

        System.out.println("\n4) Copy text and convert to UPPER CASE with Reader/Writer:");
        try (Reader in = new FileReader("data/quote.txt"); Writer out = new java.io.FileWriter("output/quote-upper.txt")) {
            char[] buf = new char[256];
            int n;
            while ((n = in.read(buf)) != -1) out.write(new String(buf, 0, n).toUpperCase());
        }
        try (BufferedReader r = new BufferedReader(new FileReader("output/quote-upper.txt"))) {
            System.out.println("  first line now: " + r.readLine());
        }

        System.out.println("\nByte streams vs character streams:");
        System.out.println("  bytes (InputStream/OutputStream) -> images, audio, any binary file");
        System.out.println("  characters (Reader/Writer)       -> text files, handles encodings for you");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P03_CharacterStreams
--------------------------------------------------------------------------------
1) BufferedReader.readLine() with line numbers (data/quote.txt):
   1 | Java: Write once, run anywhere.
   2 | Programs must be written for people to read, and only incidentally for machines to execute.
   3 | Simplicity is prerequisite for reliability.

2) Writing multilingual text in UTF-8:
  welcome.txt: 90 bytes on disk but 66 characters
  (Indian-language letters take 3 bytes each in UTF-8, English letters 1 byte)

3) Counting characters, words and lines (like the 'wc' command):
  quote.txt -> lines 3, words 25, letters 137

4) Copy text and convert to UPPER CASE with Reader/Writer:
  first line now: JAVA: WRITE ONCE, RUN ANYWHERE.

Byte streams vs character streams:
  bytes (InputStream/OutputStream) -> images, audio, any binary file
  characters (Reader/Writer)       -> text files, handles encodings for you
*/
