package unit10;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * P04 - TCP client-server with Socket and ServerSocket (Lab 11, socket programming).
 *   Server: new ServerSocket(port) -> accept() waits for a client -> read/write through the socket's streams
 *   Client: new Socket(host, port) -> write a line -> read the reply
 * TCP is connection-oriented and reliable: data arrives complete and in order.
 *
 * Run both sides in ONE program (default), or in two terminals:
 *   java unit10.P04_TcpEchoServerClient server 5000
 *   java unit10.P04_TcpEchoServerClient client 5000
 *
 * @author sandeeprsuthar
 */
public class P04_TcpEchoServerClient {

    public static void main(String[] args) throws Exception {
        if (args.length == 2 && args[0].equals("server")) { runServer(new ServerSocket(Integer.parseInt(args[1])), false); return; }
        if (args.length == 2 && args[0].equals("client")) { runClient(Integer.parseInt(args[1])); return; }

        ServerSocket ss = new ServerSocket(0);                       // 0 = let the OS pick a free port
        int port = ss.getLocalPort();
        Thread server = new Thread(() -> { try { runServer(ss, true); } catch (IOException e) { e.printStackTrace(); } }, "server");
        server.start();
        runClient(port);
        server.join();
    }

    static void runServer(ServerSocket ss, boolean once) throws IOException {
        System.out.println("[server] listening on port " + (once ? "<auto>" : String.valueOf(ss.getLocalPort())));
        do {
            try (Socket client = ss.accept();                        // blocks until a client connects
                 BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream(), "UTF-8"));
                 PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {   // true = auto-flush on println
                System.out.println("[server] client connected from " + client.getInetAddress().getHostAddress());
                String line;
                while ((line = in.readLine()) != null) {
                    System.out.println("[server] received: " + line);
                    if (line.equalsIgnoreCase("bye")) { out.println("Goodbye!"); break; }
                    out.println(reply(line));
                }
                System.out.println("[server] client disconnected");
            }
        } while (!once);
        ss.close();
    }

    static String reply(String msg) {
        if (msg.startsWith("UPPER ")) return msg.substring(6).toUpperCase();
        if (msg.equals("TIME")) return "Server time is " + new java.text.SimpleDateFormat("HH:mm").format(new java.util.Date());
        if (msg.startsWith("ADD ")) {
            int sum = 0;
            for (String n : msg.substring(4).split(" ")) sum += Integer.parseInt(n);
            return "Sum = " + sum;
        }
        return "Echo: " + msg;
    }

    static void runClient(int port) throws IOException {
        try (Socket s = new Socket("localhost", port);
             PrintWriter out = new PrintWriter(s.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream(), "UTF-8"))) {
            System.out.println("[client] connected to localhost, local port is chosen by the OS");
            for (String msg : new String[]{"Hello server", "UPPER core java", "ADD 10 20 30", "TIME", "bye"}) {
                out.println(msg);
                System.out.println("[client] sent: " + msg + "  ->  reply: " + in.readLine());
            }
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit10.P04_TcpEchoServerClient
--------------------------------------------------------------------------------
[server] listening on port <auto>
[client] connected to localhost, local port is chosen by the OS
[server] client connected from 127.0.0.1
[server] received: Hello server
[client] sent: Hello server  ->  reply: Echo: Hello server
[server] received: UPPER core java
[client] sent: UPPER core java  ->  reply: CORE JAVA
[server] received: ADD 10 20 30
[client] sent: ADD 10 20 30  ->  reply: Sum = 60
[server] received: TIME
[client] sent: TIME  ->  reply: Server time is 11:12
[server] received: bye
[server] client disconnected
[client] sent: bye  ->  reply: Goodbye!
*/
