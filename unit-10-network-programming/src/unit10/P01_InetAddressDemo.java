package unit10;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * P01 - InetAddress: an IP address (and optionally its host name).
 *   getByName("host")  - DNS lookup (needs internet for public names)
 *   getLocalHost()     - this computer
 *   getLoopbackAddress() - 127.0.0.1, "localhost"
 *   getByAddress(bytes)  - build from raw bytes, no lookup
 * Also classifies addresses: loopback, private (site-local), multicast.
 *
 * Usage: java unit10.P01_InetAddressDemo [host names...]   e.g.  www.ddu.ac.in google.com
 * Sample args : localhost www.ddu.ac.in
 *
 * @author sandeeprsuthar
 */
public class P01_InetAddressDemo {

    public static void main(String[] args) throws UnknownHostException {
        InetAddress loop = InetAddress.getLoopbackAddress();
        System.out.println("Loopback: " + loop.getHostName() + " / " + loop.getHostAddress());

        InetAddress local = InetAddress.getLocalHost();
        System.out.println("This computer has a name and an IP address: " + !local.getHostName().isEmpty() + " (values differ per machine)");

        System.out.println("\nLooking up host names:");
        for (String host : args) {
            try {
                InetAddress[] all = InetAddress.getAllByName(host);
                for (InetAddress a : all) System.out.println("  " + host + " -> " + a.getHostAddress());
            } catch (UnknownHostException e) {
                System.out.println("  " + host + " -> could not resolve (no internet/DNS on this computer?)");
            }
        }

        System.out.println("\nClassifying addresses (no lookup needed):");
        byte[][] samples = {{127, 0, 0, 1}, {(byte) 192, (byte) 168, 1, 10}, {10, 0, 0, 5}, {(byte) 224, 0, 0, (byte) 251}, {8, 8, 8, 8}};
        for (byte[] b : samples) {
            InetAddress a = InetAddress.getByAddress(b);
            String kind = a.isLoopbackAddress() ? "loopback (this machine)" : a.isSiteLocalAddress() ? "private LAN address"
                    : a.isMulticastAddress() ? "multicast group" : "public internet address";
            System.out.printf("  %-15s %s%n", a.getHostAddress(), kind);
        }
        System.out.println("\nIPv4 = 4 bytes (" + InetAddress.getByAddress(new byte[]{8, 8, 4, 4}).getAddress().length
                + "), IPv6 = 16 bytes (" + InetAddress.getByName("::1").getAddress().length + ")");
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit10.P01_InetAddressDemo localhost www.ddu.ac.in
--------------------------------------------------------------------------------
Loopback: localhost / 127.0.0.1
This computer has a name and an IP address: true (values differ per machine)

Looking up host names:
  localhost -> 127.0.0.1
  www.ddu.ac.in -> could not resolve (no internet/DNS on this computer?)

Classifying addresses (no lookup needed):
  127.0.0.1       loopback (this machine)
  192.168.1.10    private LAN address
  10.0.0.5        private LAN address
  224.0.0.251     multicast group
  8.8.8.8         public internet address

IPv4 = 4 bytes (4), IPv6 = 16 bytes (16)
*/
