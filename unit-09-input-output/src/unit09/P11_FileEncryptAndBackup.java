package unit09;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * P11 - Real world: protect and back up files with streams.
 *   1. "Encrypt" a file with XOR on every byte (simple and reversible - for learning, NOT real security)
 *   2. Verify the round trip with a CRC32 checksum
 *   3. Back up the whole data folder into a ZIP file (ZipOutputStream) with a dated name
 *
 * @author sandeeprsuthar
 */
public class P11_FileEncryptAndBackup {

    public static void main(String[] args) throws IOException {
        new File("output").mkdirs();
        File plain = new File("data/students.csv"), enc = new File("output/students.enc"), dec = new File("output/students.dec.csv");
        String key = "DDU@Nadiad";

        xor(plain, enc, key);
        xor(enc, dec, key);                                       // XOR twice with the same key = original
        System.out.println("Encrypted " + plain + " -> " + enc + " (" + enc.length() + " bytes)");
        System.out.println("First bytes of encrypted file look like noise: " + preview(enc));
        System.out.println("Decrypted back -> " + dec);
        System.out.printf("CRC32 original %08X, decrypted %08X -> %s%n", crc(plain), crc(dec), crc(plain) == crc(dec) ? "identical" : "DIFFERENT");

        String stamp = new SimpleDateFormat("yyyyMMdd").format(new Date());
        File zip = new File("output/data-backup-" + stamp + ".zip");
        long original = 0;
        try (ZipOutputStream zos = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(zip)))) {
            File[] files = new File("data").listFiles();
            java.util.Arrays.sort(files);
            for (File f : files) {
                zos.putNextEntry(new ZipEntry("data/" + f.getName()));
                try (InputStream in = new BufferedInputStream(new FileInputStream(f))) { copy(in, zos); }
                zos.closeEntry();
                original += f.length();
                System.out.println("  added to zip: " + f.getName());
            }
        }
        System.out.println("Backup " + zip.getName().replace(stamp, "<today>") + ": " + original + " bytes compressed to " + zip.length() + " bytes");
    }

    static void xor(File in, File out, String key) throws IOException {
        byte[] k = key.getBytes("UTF-8");
        try (InputStream is = new BufferedInputStream(new FileInputStream(in)); OutputStream os = new BufferedOutputStream(new FileOutputStream(out))) {
            int b, i = 0;
            while ((b = is.read()) != -1) os.write(b ^ k[i++ % k.length]);
        }
    }

    static long crc(File f) throws IOException {
        CRC32 c = new CRC32();
        try (InputStream in = new BufferedInputStream(new FileInputStream(f))) {
            int b;
            while ((b = in.read()) != -1) c.update(b);
        }
        return c.getValue();
    }

    static String preview(File f) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (InputStream in = new FileInputStream(f)) {
            for (int i = 0; i < 8; i++) sb.append(String.format("%02X ", in.read()));
        }
        return sb.toString().trim();
    }

    static void copy(InputStream in, OutputStream out) throws IOException {
        byte[] buf = new byte[4096];
        int n;
        while ((n = in.read(buf)) != -1) out.write(buf, 0, n);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P11_FileEncryptAndBackup
--------------------------------------------------------------------------------
Encrypted data/students.csv -> output/students.enc (310 bytes)
First bytes of encrypted file look like noise: 21 2A 27 2F 22 0D 09 0C
Decrypted back -> output/students.dec.csv
CRC32 original 377B2B17, decrypted 377B2B17 -> identical
  added to zip: app.log
  added to zip: quote.txt
  added to zip: students.csv
Backup data-backup-<today>.zip: 1401 bytes compressed to 1132 bytes
*/
