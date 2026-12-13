package unit09;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * P02 - Byte streams: read/write raw bytes (images, PDFs, any file).
 *   InputStream  -> FileInputStream, BufferedInputStream, ...
 *   OutputStream -> FileOutputStream, BufferedOutputStream, ...
 * Shows: writing bytes, a hex dump, copying a file byte-by-byte vs with a buffer, and appending.
 *
 * @author sandeeprsuthar
 */
public class P02_ByteStreams {

    public static void main(String[] args) throws IOException {
        new File("output").mkdirs();

        // 1) Write bytes: a tiny "file header" like real formats use
        byte[] header = {(byte) 0xCA, (byte) 0xFE, (byte) 0xBA, (byte) 0xBE, 0, 0, 0, 52};   // the .class file magic number!
        try (OutputStream out = new FileOutputStream("output/header.bin")) {
            out.write(header);
            out.write("Hello".getBytes("UTF-8"));
        }
        System.out.println("Wrote output/header.bin (" + new File("output/header.bin").length() + " bytes)");

        // 2) Read bytes back and show a hex dump
        System.out.print("Hex dump: ");
        try (InputStream in = new FileInputStream("output/header.bin")) {
            int b;
            while ((b = in.read()) != -1) System.out.printf("%02X ", b);          // read() returns 0-255, or -1 at the end
        }
        System.out.println("\n  (CA FE BA BE is the first 4 bytes of every compiled Java .class file)");

        // 3) Copy a file: one byte at a time vs a buffer
        File src = new File("data/students.csv");
        long t1 = System.nanoTime();
        int count = 0;
        try (InputStream in = new FileInputStream(src); OutputStream out = new FileOutputStream("output/copy1.csv")) {
            int b;
            while ((b = in.read()) != -1) { out.write(b); count++; }
        }
        long t2 = System.nanoTime();
        try (InputStream in = new BufferedInputStream(new FileInputStream(src));
             OutputStream out = new BufferedOutputStream(new FileOutputStream("output/copy2.csv"))) {
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) != -1) out.write(buf, 0, n);               // write only the bytes actually read
        }
        long t3 = System.nanoTime();
        System.out.println("\nCopied students.csv (" + count + " bytes) twice: byte-by-byte and with an 8 KB buffer");
        System.out.println("  both copies identical to the original? " + sameBytes(src, new File("output/copy1.csv")) + ", " + sameBytes(src, new File("output/copy2.csv")));
        System.out.println("  buffered copy faster? " + (t3 - t2 < t2 - t1) + " (difference grows with file size)");

        // 4) Append mode
        try (OutputStream out = new FileOutputStream("output/visits.log", true)) { out.write("visit 1\n".getBytes()); }
        try (OutputStream out = new FileOutputStream("output/visits.log", true)) { out.write("visit 2\n".getBytes()); }
        System.out.println("\nAppend mode (new FileOutputStream(file, true)) -> visits.log has " + new File("output/visits.log").length() + " bytes (2 lines)");
    }

    static boolean sameBytes(File a, File b) throws IOException {
        if (a.length() != b.length()) return false;
        try (InputStream x = new BufferedInputStream(new FileInputStream(a)); InputStream y = new BufferedInputStream(new FileInputStream(b))) {
            int p;
            while ((p = x.read()) != -1) if (p != y.read()) return false;
        }
        return true;
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P02_ByteStreams
--------------------------------------------------------------------------------
Wrote output/header.bin (13 bytes)
Hex dump: CA FE BA BE 00 00 00 34 48 65 6C 6C 6F 
  (CA FE BA BE is the first 4 bytes of every compiled Java .class file)

Copied students.csv (310 bytes) twice: byte-by-byte and with an 8 KB buffer
  both copies identical to the original? true, true
  buffered copy faster? true (difference grows with file size)

Append mode (new FileOutputStream(file, true)) -> visits.log has 16 bytes (2 lines)
*/
