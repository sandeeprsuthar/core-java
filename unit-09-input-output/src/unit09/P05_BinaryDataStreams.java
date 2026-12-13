package unit09;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * P05 - Binary input/output with DataOutputStream / DataInputStream.
 * Primitive values are stored in their binary form (an int is always 4 bytes, a double 8 bytes), which
 * is compact and fast. They must be read back in EXACTLY the same order and types.
 * Real world: save and load a game's high-score table.
 *
 * @author sandeeprsuthar
 */
public class P05_BinaryDataStreams {

    public static void main(String[] args) throws IOException {
        new File("output").mkdirs();
        String[] players = {"Asha", "Bhavin", "Charmi", "Dev"};
        int[] scores = {98450, 87200, 91310, 65000};
        double[] accuracy = {92.5, 88.1, 95.0, 71.3};
        boolean[] pro = {true, false, true, false};

        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream("output/highscores.dat")))) {
            out.writeInt(players.length);                     // a header saying how many records follow
            for (int i = 0; i < players.length; i++) {
                out.writeUTF(players[i]);                     // 2-byte length + UTF-8 bytes
                out.writeInt(scores[i]);                      // 4 bytes
                out.writeDouble(accuracy[i]);                 // 8 bytes
                out.writeBoolean(pro[i]);                     // 1 byte
            }
            System.out.println("Saved " + players.length + " records, file size " + out.size() + " bytes");
        }

        System.out.println("\nLoaded from output/highscores.dat:");
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(new FileInputStream("output/highscores.dat")))) {
            int n = in.readInt();
            System.out.printf("  %-8s %7s %8s %s%n", "Player", "Score", "Accuracy", "Pro");
            for (int i = 0; i < n; i++) {
                System.out.printf("  %-8s %7d %7.1f%% %s%n", in.readUTF(), in.readInt(), in.readDouble(), in.readBoolean() ? "yes" : "no");
            }
            try {
                in.readInt();                                 // nothing left
            } catch (EOFException e) {
                System.out.println("  reading past the end -> EOFException (how binary readers detect the end)");
            }
        }

        File txt = new File("output/same-as-text.txt");
        try (java.io.PrintWriter pw = new java.io.PrintWriter(txt)) {
            for (int s : scores) pw.println(s);
        }
        System.out.println("\nThe 4 scores as binary ints = 16 bytes; as text lines = " + txt.length() + " bytes");
        System.out.println("Binary files are not human-readable (open highscores.dat in a text editor to see).");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit09.P05_BinaryDataStreams
--------------------------------------------------------------------------------
Saved 4 records, file size 83 bytes

Loaded from output/highscores.dat:
  Player     Score Accuracy Pro
  Asha       98450    92.5% yes
  Bhavin     87200    88.1% no
  Charmi     91310    95.0% yes
  Dev        65000    71.3% no
  reading past the end -> EOFException (how binary readers detect the end)

The 4 scores as binary ints = 16 bytes; as text lines = 24 bytes
Binary files are not human-readable (open highscores.dat in a text editor to see).
*/
