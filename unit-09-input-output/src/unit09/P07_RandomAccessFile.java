package unit09;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/**
 * P07 - Random access file operations: jump to any position with seek() and read or write there,
 * without reading the whole file. Works best with FIXED-LENGTH records:
 *
 *   record = id (int, 4 bytes) + name (20 chars x 2 bytes = 40 bytes) + balance (double, 8 bytes) = 52 bytes
 *   record i starts at byte i * 52
 *
 * Real world: a small bank-account database file - read record 3 directly, update one balance in place.
 *
 * @author sandeeprsuthar
 */
public class P07_RandomAccessFile {

    static final int NAME_LEN = 20, RECORD = 4 + NAME_LEN * 2 + 8;

    public static void main(String[] args) throws IOException {
        new File("output").mkdirs();
        File db = new File("output/accounts.dat");
        db.delete();

        try (RandomAccessFile raf = new RandomAccessFile(db, "rw")) {        // "r" = read only, "rw" = read/write
            String[] names = {"Sandeep", "Priya", "Rahul", "Kavya", "Mehul"};
            double[] balances = {15000, 42000.5, 800, 23999, 5100};
            for (int i = 0; i < names.length; i++) write(raf, i, 1001 + i, names[i], balances[i]);
            System.out.println("Created " + raf.length() / RECORD + " records of " + RECORD + " bytes, file length " + raf.length());

            System.out.println("\nAll records:");
            for (int i = 0; i < raf.length() / RECORD; i++) System.out.println("  " + read(raf, i));

            System.out.println("\nDirect read of record #3 (seek to byte " + 3 * RECORD + "): " + read(raf, 3));

            System.out.println("Update balance of record #2 in place: +5000 deposit");
            raf.seek(2L * RECORD + 4 + NAME_LEN * 2);                         // jump straight to the balance field
            double bal = raf.readDouble();
            raf.seek(2L * RECORD + 4 + NAME_LEN * 2);
            raf.writeDouble(bal + 5000);
            System.out.println("  now: " + read(raf, 2));

            System.out.println("Append a new record at the end (seek to length):");
            write(raf, (int) (raf.length() / RECORD), 1006, "Ananya", 61000);
            System.out.println("  " + read(raf, 5) + ", file length now " + raf.length());
            System.out.println("getFilePointer() after the last write = " + raf.getFilePointer());
        }
    }

    static void write(RandomAccessFile raf, int index, int id, String name, double balance) throws IOException {
        raf.seek((long) index * RECORD);
        raf.writeInt(id);
        StringBuilder padded = new StringBuilder(name.length() > NAME_LEN ? name.substring(0, NAME_LEN) : name);
        while (padded.length() < NAME_LEN) padded.append(' ');               // fixed length
        raf.writeChars(padded.toString());
        raf.writeDouble(balance);
    }

    static String read(RandomAccessFile raf, int index) throws IOException {
        raf.seek((long) index * RECORD);
        int id = raf.readInt();
        char[] name = new char[NAME_LEN];
        for (int i = 0; i < NAME_LEN; i++) name[i] = raf.readChar();
        double bal = raf.readDouble();
        return String.format("#%d id=%d name=%-8s balance=%10.2f", index, id, new String(name).trim(), bal);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P07_RandomAccessFile
--------------------------------------------------------------------------------
Created 5 records of 52 bytes, file length 260

All records:
  #0 id=1001 name=Sandeep  balance=  15000.00
  #1 id=1002 name=Priya    balance=  42000.50
  #2 id=1003 name=Rahul    balance=    800.00
  #3 id=1004 name=Kavya    balance=  23999.00
  #4 id=1005 name=Mehul    balance=   5100.00

Direct read of record #3 (seek to byte 156): #3 id=1004 name=Kavya    balance=  23999.00
Update balance of record #2 in place: +5000 deposit
  now: #2 id=1003 name=Rahul    balance=   5800.00
Append a new record at the end (seek to length):
  #5 id=1006 name=Ananya   balance=  61000.00, file length now 312
getFilePointer() after the last write = 312
*/
