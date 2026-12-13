package unit10;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;

/**
 * P07 - Real world: a multi-client chat server (client-server + multi-threaded application).
 * The server keeps every connected client's writer in a thread-safe map and BROADCASTS each message.
 * Commands: /users (who is online), /msg name text (private message), /quit.
 *
 * Demo mode (no arguments): starts the server and three scripted users inside one program.
 * Real use in separate terminals:
 *   java unit10.P07_ChatServerClient server 6000
 *   java unit10.P07_ChatServerClient client 6000 Sandeep      (type messages, /users, /msg Priya hi, /quit)
 *
 * Note: in demo mode lines from different threads can appear in a slightly different order.
 *
 * @author sandeeprsuthar
 */
public class P07_ChatServerClient {

    static final Map<String, PrintWriter> online = new ConcurrentHashMap<>();

    public static void main(String[] args) throws Exception {
        if (args.length >= 2 && args[0].equals("server")) { serve(new ServerSocket(Integer.parseInt(args[1]))); return; }
        if (args.length >= 3 && args[0].equals("client")) { interactiveClient(Integer.parseInt(args[1]), args[2]); return; }

        ServerSocket ss = new ServerSocket(0);
        Thread server = new Thread(() -> serve(ss), "server");
        server.setDaemon(true);
        server.start();
        int port = ss.getLocalPort();

        Thread a = scripted(port, "Sandeep", 0, "Hi everyone!", "/users", "/msg Priya Lab at 10 tomorrow?", "/quit");
        Thread b = scripted(port, "Priya", 150, "Hello Sandeep", "Yes, see you at 10", "/quit");
        Thread c = scripted(port, "Rahul", 300, "Hey! Can someone share the notes?", "/quit");
        a.join(); b.join(); c.join();
        ss.close();
    }

    // ------------------------------------------------------------------ server
    static void serve(ServerSocket ss) {
        System.out.println("[server] chat server started");
        try {
            while (true) {
                Socket s = ss.accept();
                new Thread(() -> handle(s)).start();                      // one thread per client
            }
        } catch (IOException e) {
            System.out.println("[server] stopped");
        }
    }

    static void handle(Socket s) {
        String name = null;
        try (Socket sock = s;
             BufferedReader in = new BufferedReader(new InputStreamReader(sock.getInputStream(), "UTF-8"));
             PrintWriter out = new PrintWriter(new java.io.OutputStreamWriter(sock.getOutputStream(), "UTF-8"), true)) {
            name = in.readLine();
            if (name == null || online.containsKey(name)) { out.println("ERROR name taken"); return; }
            online.put(name, out);
            broadcast("*** " + name + " joined (" + online.size() + " online)", null);
            String line;
            while ((line = in.readLine()) != null) {
                if (line.equals("/quit")) break;
                if (line.equals("/users")) { out.println("Online: " + new java.util.TreeSet<>(online.keySet())); continue; }
                if (line.startsWith("/msg ")) {
                    String[] p = line.split(" ", 3);
                    PrintWriter to = online.get(p[1]);
                    if (to != null) { to.println("(private) " + name + ": " + p[2]); out.println("(private to " + p[1] + ") " + p[2]); }
                    else out.println("No such user: " + p[1]);
                    continue;
                }
                broadcast(name + ": " + line, name);
            }
        } catch (IOException e) {
            // client vanished
        } finally {
            if (name != null && online.remove(name) != null) broadcast("*** " + name + " left", null);
        }
    }

    static void broadcast(String msg, String except) {
        System.out.println("[server] " + msg);
        for (Map.Entry<String, PrintWriter> e : online.entrySet()) if (!e.getKey().equals(except)) e.getValue().println(msg);
    }

    // ------------------------------------------------------------------ clients
    static Thread scripted(int port, String name, long delay, String... lines) {
        Thread t = new Thread(() -> {
            try (Socket s = new Socket("localhost", port);
                 PrintWriter out = new PrintWriter(new java.io.OutputStreamWriter(s.getOutputStream(), "UTF-8"), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream(), "UTF-8"))) {
                Thread reader = new Thread(() -> {
                    try { String l; while ((l = in.readLine()) != null) System.out.println("    {" + name + "'s screen} " + l); } catch (IOException ignored) { }
                });
                reader.setDaemon(true);
                Thread.sleep(delay);
                out.println(name);
                reader.start();
                Thread.sleep(500);
                for (String l : lines) { out.println(l); Thread.sleep(400); }
                Thread.sleep(200);
            } catch (Exception e) {
                System.out.println(name + " error: " + e.getMessage());
            }
        }, name);
        t.start();
        return t;
    }

    static void interactiveClient(int port, String name) throws IOException {
        try (Socket s = new Socket("localhost", port);
             PrintWriter out = new PrintWriter(new java.io.OutputStreamWriter(s.getOutputStream(), "UTF-8"), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream(), "UTF-8"));
             Scanner keyboard = new Scanner(System.in)) {
            out.println(name);
            Thread reader = new Thread(() -> { try { String l; while ((l = in.readLine()) != null) System.out.println(l); } catch (IOException ignored) { } });
            reader.setDaemon(true);
            reader.start();
            while (keyboard.hasNextLine()) {
                String l = keyboard.nextLine();
                out.println(l);
                if (l.equals("/quit")) break;
            }
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit10.P07_ChatServerClient
--------------------------------------------------------------------------------
[server] chat server started
[server] *** Sandeep joined (1 online)
    {Sandeep's screen} *** Sandeep joined (1 online)
[server] *** Priya joined (2 online)
    {Sandeep's screen} *** Priya joined (2 online)
    {Priya's screen} *** Priya joined (2 online)
[server] *** Rahul joined (3 online)
    {Priya's screen} *** Rahul joined (3 online)
    {Sandeep's screen} *** Rahul joined (3 online)
    {Rahul's screen} *** Rahul joined (3 online)
[server] Sandeep: Hi everyone!
    {Rahul's screen} Sandeep: Hi everyone!
    {Priya's screen} Sandeep: Hi everyone!
[server] Priya: Hello Sandeep
    {Rahul's screen} Priya: Hello Sandeep
    {Sandeep's screen} Priya: Hello Sandeep
[server] Rahul: Hey! Can someone share the notes?
    {Sandeep's screen} Rahul: Hey! Can someone share the notes?
    {Priya's screen} Rahul: Hey! Can someone share the notes?
    {Sandeep's screen} Online: [Priya, Rahul, Sandeep]
[server] Priya: Yes, see you at 10
    {Rahul's screen} Priya: Yes, see you at 10
    {Sandeep's screen} Priya: Yes, see you at 10
[server] *** Rahul left
    {Priya's screen} *** Rahul left
    {Sandeep's screen} *** Rahul left
    {Priya's screen} (private) Sandeep: Lab at 10 tomorrow?
    {Sandeep's screen} (private to Priya) Lab at 10 tomorrow?
[server] *** Priya left
    {Sandeep's screen} *** Priya left
[server] *** Sandeep left
[server] stopped
*/
