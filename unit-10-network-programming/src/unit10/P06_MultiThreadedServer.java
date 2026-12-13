package unit10;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * P06 - A multi-threaded server: each client is handled in its own thread (from a thread pool), so a
 * slow client does not make others wait. Real world: a railway PNR-status server answering many users.
 *
 *   main thread : while (true) { Socket s = server.accept(); pool.submit(new ClientHandler(s)); }
 *
 * The demo starts the server and 4 clients at the same time. Each request takes ~500 ms; served one by
 * one it would take ~2 s, with threads about 0.5 s. (Line order varies between runs.)
 *
 * @author sandeeprsuthar
 */
public class P06_MultiThreadedServer {

    static final AtomicInteger served = new AtomicInteger();

    static class ClientHandler implements Runnable {
        private final Socket socket;
        ClientHandler(Socket s) { socket = s; }

        @Override public void run() {
            try (Socket s = socket;
                 BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                 PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
                String pnr = in.readLine();
                Thread.sleep(500);                                           // simulate a database lookup
                String status = pnr.matches("\\d{10}") ? (Long.parseLong(pnr) % 3 == 0 ? "WAITLIST 12" : "CONFIRMED  Coach B2, Seat " + (Long.parseLong(pnr) % 72 + 1)) : "INVALID PNR";
                out.println(status);
                served.incrementAndGet();
                System.out.println("  [" + Thread.currentThread().getName().replaceAll("-\\d+$", "") + "] answered PNR " + pnr);
            } catch (IOException | InterruptedException e) {
                System.out.println("  handler error: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(0);
        int port = server.getLocalPort();
        ExecutorService pool = Executors.newFixedThreadPool(4);

        Thread acceptor = new Thread(() -> {
            try {
                while (!server.isClosed()) pool.submit(new ClientHandler(server.accept()));
            } catch (IOException e) {
                // server.close() ends accept() with an exception - normal shutdown
            }
        }, "acceptor");
        acceptor.start();
        System.out.println("PNR server running with a pool of 4 threads");

        String[] pnrs = {"4521876903", "8812345670", "12AB", "6600112233"};
        Thread[] clients = new Thread[pnrs.length];
        long start = System.currentTimeMillis();
        for (int i = 0; i < pnrs.length; i++) {
            String pnr = pnrs[i];
            clients[i] = new Thread(() -> {
                try (Socket s = new Socket("localhost", port);
                     PrintWriter out = new PrintWriter(s.getOutputStream(), true);
                     BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
                    out.println(pnr);
                    System.out.println("Client: PNR " + pnr + " -> " + in.readLine());
                } catch (IOException e) {
                    System.out.println("Client error: " + e.getMessage());
                }
            });
            clients[i].start();
        }
        for (Thread c : clients) c.join();
        long took = System.currentTimeMillis() - start;

        server.close();
        pool.shutdown();
        pool.awaitTermination(2, TimeUnit.SECONDS);
        System.out.println("Served " + served.get() + " clients in parallel; total time under 1 second: " + (took < 1000));
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit10.P06_MultiThreadedServer
--------------------------------------------------------------------------------
PNR server running with a pool of 4 threads
Client: PNR 12AB -> INVALID PNR
Client: PNR 4521876903 -> WAITLIST 12
  [pool-1-thread] answered PNR 4521876903
  [pool-1-thread] answered PNR 6600112233
Client: PNR 6600112233 -> WAITLIST 12
  [pool-1-thread] answered PNR 12AB
Client: PNR 8812345670 -> CONFIRMED  Coach B2, Seat 63
  [pool-1-thread] answered PNR 8812345670
Served 4 clients in parallel; total time under 1 second: true
*/
