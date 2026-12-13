package unit10;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.zip.CRC32;

/**
 * P08 - Real world: send a file over a TCP socket (like a simple file-sharing app).
 * Protocol (both sides must agree):
 *   client -> server :  UTF file name, long file size, then the file bytes
 *   server -> client :  UTF "OK <crc>"  (a checksum so the client knows the file arrived intact)
 * Combines socket programming (unit 10) with byte streams and DataStreams (unit 9).
 *
 * @author sandeeprsuthar
 */
public class P08_FileTransfer {

    public static void main(String[] args) throws Exception {
        File source = new File("output/lab-report.txt");
        source.getParentFile().mkdirs();
        try (java.io.PrintWriter pw = new java.io.PrintWriter(source)) {
            for (int i = 1; i <= 500; i++) pw.println("Line " + i + ": Java network programming lab report by sandeeprsuthar");
        }

        ServerSocket ss = new ServerSocket(0);
        Thread server = new Thread(() -> receive(ss), "receiver");
        server.start();

        long crc;
        try (Socket s = new Socket("localhost", ss.getLocalPort());
             DataOutputStream out = new DataOutputStream(new BufferedOutputStream(s.getOutputStream()));
             DataInputStream in = new DataInputStream(s.getInputStream());
             InputStream file = new BufferedInputStream(new FileInputStream(source))) {
            out.writeUTF(source.getName());
            out.writeLong(source.length());
            CRC32 c = new CRC32();
            byte[] buf = new byte[4096];
            int n;
            long sent = 0;
            while ((n = file.read(buf)) != -1) { out.write(buf, 0, n); c.update(buf, 0, n); sent += n; }
            out.flush();
            crc = c.getValue();
            System.out.println("[sender]   sent " + source.getName() + " (" + sent + " bytes), CRC " + Long.toHexString(crc));
            String reply = in.readUTF();
            System.out.println("[sender]   server replied: " + reply + " -> " + (reply.equals("OK " + Long.toHexString(crc)) ? "transfer verified" : "CORRUPTED"));
        }
        server.join();
        ss.close();
    }

    static void receive(ServerSocket ss) {
        try (Socket s = ss.accept();
             DataInputStream in = new DataInputStream(new BufferedInputStream(s.getInputStream()));
             DataOutputStream out = new DataOutputStream(s.getOutputStream())) {
            String name = in.readUTF();
            long size = in.readLong();
            File target = new File("output/received", name);
            target.getParentFile().mkdirs();
            CRC32 c = new CRC32();
            try (BufferedOutputStream file = new BufferedOutputStream(new FileOutputStream(target))) {
                byte[] buf = new byte[4096];
                long left = size;
                while (left > 0) {
                    int n = in.read(buf, 0, (int) Math.min(buf.length, left));
                    if (n == -1) throw new IOException("connection closed early");
                    file.write(buf, 0, n);
                    c.update(buf, 0, n);
                    left -= n;
                }
            }
            System.out.println("[receiver] saved " + target.getPath() + " (" + target.length() + " of " + size + " bytes)");
            out.writeUTF("OK " + Long.toHexString(c.getValue()));
        } catch (IOException e) {
            System.out.println("[receiver] error: " + e.getMessage());
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit10.P08_FileTransfer
--------------------------------------------------------------------------------
[receiver] saved output/received/lab-report.txt (31892 of 31892 bytes)
[sender]   sent lab-report.txt (31892 bytes), CRC 6e155cb1
[sender]   server replied: OK 6e155cb1 -> transfer verified
*/
