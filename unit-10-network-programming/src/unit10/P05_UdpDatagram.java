package unit10;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;

/**
 * P05 - UDP with DatagramSocket and DatagramPacket.
 * UDP sends independent packets (datagrams): no connection, no guarantee of delivery or order, but very
 * fast - used for live video, games, DNS and sensor data.
 * Real world: temperature sensors send readings to a monitoring station, which replies with an ACK.
 *
 *   TCP vs UDP:  connection yes/no, reliable yes/no, ordered yes/no, speed slower/faster
 *
 * @author sandeeprsuthar
 */
public class P05_UdpDatagram {

    public static void main(String[] args) throws Exception {
        DatagramSocket station = new DatagramSocket(0, InetAddress.getLoopbackAddress());   // the "server"
        int port = station.getLocalPort();

        Thread monitor = new Thread(() -> {
            byte[] buf = new byte[256];
            try {
                station.setSoTimeout(2000);
                for (int i = 0; i < 4; i++) {
                    DatagramPacket p = new DatagramPacket(buf, buf.length);
                    station.receive(p);                                         // waits for one datagram
                    String msg = new String(p.getData(), 0, p.getLength(), StandardCharsets.UTF_8);
                    String[] f = msg.split(",");
                    double temp = Double.parseDouble(f[1]);
                    String status = temp > 40 ? "ALERT" : "OK";
                    System.out.println("[station] from sensor port <auto>: " + msg + "  -> " + status);
                    byte[] ack = ("ACK " + f[0] + " " + status).getBytes(StandardCharsets.UTF_8);
                    station.send(new DatagramPacket(ack, ack.length, p.getAddress(), p.getPort()));   // reply to the sender
                }
            } catch (SocketTimeoutException e) {
                System.out.println("[station] no more readings");
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                station.close();
            }
        }, "station");
        monitor.start();

        try (DatagramSocket sensor = new DatagramSocket()) {
            sensor.setSoTimeout(2000);
            String[] readings = {"lab-1,24.5", "lab-2,26.1", "server-room,41.8", "library,23.0"};
            for (String r : readings) {
                byte[] data = r.getBytes(StandardCharsets.UTF_8);
                sensor.send(new DatagramPacket(data, data.length, InetAddress.getLoopbackAddress(), port));
                DatagramPacket ack = new DatagramPacket(new byte[100], 100);
                sensor.receive(ack);
                System.out.println("[sensor]  sent " + data.length + " bytes \"" + r + "\", got: " + new String(ack.getData(), 0, ack.getLength(), StandardCharsets.UTF_8));
            }
        }
        monitor.join();
        System.out.println("\nNo connect() or accept() was needed: each packet carries its own destination address and port.");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit10.P05_UdpDatagram
--------------------------------------------------------------------------------
[station] from sensor port <auto>: lab-1,24.5  -> OK
[sensor]  sent 10 bytes "lab-1,24.5", got: ACK lab-1 OK
[station] from sensor port <auto>: lab-2,26.1  -> OK
[sensor]  sent 10 bytes "lab-2,26.1", got: ACK lab-2 OK
[station] from sensor port <auto>: server-room,41.8  -> ALERT
[sensor]  sent 16 bytes "server-room,41.8", got: ACK server-room ALERT
[station] from sensor port <auto>: library,23.0  -> OK
[sensor]  sent 12 bytes "library,23.0", got: ACK library OK

No connect() or accept() was needed: each packet carries its own destination address and port.
*/
