package unit10;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * P09 - Real world: a tiny web server written with only ServerSocket - it shows what HTTP really is:
 * plain text lines over a TCP socket.
 *
 *   Request :  GET /hello?name=Priya HTTP/1.1      Response:  HTTP/1.1 200 OK
 *              Host: localhost:8080                           Content-Type: text/html; charset=UTF-8
 *              (blank line)                                   Content-Length: 123
 *                                                             (blank line)
 *                                                             <html>...</html>
 *
 * Default: starts on a free port, sends three requests with HttpURLConnection and stops.
 * To open it in your browser:  java unit10.P09_MiniWebServer 8080   then visit http://localhost:8080/
 *
 * @author sandeeprsuthar
 */
public class P09_MiniWebServer {

    public static void main(String[] args) throws Exception {
        boolean forever = args.length > 0;
        ServerSocket ss = new ServerSocket(forever ? Integer.parseInt(args[0]) : 0);
        Thread server = new Thread(() -> {
            try {
                while (true) {
                    Socket s = ss.accept();
                    new Thread(() -> handle(s)).start();
                }
            } catch (IOException e) { /* closed */ }
        });
        server.setDaemon(!forever);
        server.start();
        if (forever) { System.out.println("Open http://localhost:" + ss.getLocalPort() + "/  (Ctrl+C to stop)"); return; }

        String base = "http://localhost:" + ss.getLocalPort();
        for (String path : new String[]{"/", "/hello?name=Priya", "/admin"}) {
            HttpURLConnection c = (HttpURLConnection) new URL(base + path).openConnection();
            int code = c.getResponseCode();
            String body = read(code < 400 ? c.getInputStream() : c.getErrorStream());
            System.out.println("[browser] GET " + path + " -> " + code + " " + c.getResponseMessage() + ", " + c.getContentType());
            System.out.println("          " + body.replaceAll("<[^>]+>", " ").replaceAll("\\s+", " ").trim());
        }
        ss.close();
    }

    static void handle(Socket s) {
        try (Socket sock = s;
             BufferedReader in = new BufferedReader(new InputStreamReader(sock.getInputStream(), StandardCharsets.UTF_8));
             OutputStream out = sock.getOutputStream()) {
            String requestLine = in.readLine();                              // e.g. GET /hello?name=Priya HTTP/1.1
            if (requestLine == null) return;
            String line;
            while ((line = in.readLine()) != null && !line.isEmpty()) { /* skip headers */ }
            System.out.println("[server]  " + requestLine);
            String path = requestLine.split(" ")[1];

            int status = 200;
            String html;
            if (path.equals("/")) {
                html = "<html><body><h1>Welcome to DDU IT</h1><p>Try <a href='/hello?name=You'>/hello?name=You</a></p></body></html>";
            } else if (path.startsWith("/hello")) {
                String name = path.contains("name=") ? path.substring(path.indexOf("name=") + 5) : "guest";
                name = name.replaceAll("[^A-Za-z0-9 ]", "");                 // never echo raw input into HTML
                html = "<html><body><h1>Hello, " + name + "!</h1><p>Generated at " + new SimpleDateFormat("HH:mm").format(new Date()) + "</p></body></html>";
            } else {
                status = 404;
                html = "<html><body><h1>404 Not Found</h1><p>" + path + " does not exist</p></body></html>";
            }
            byte[] body = html.getBytes(StandardCharsets.UTF_8);
            String headers = "HTTP/1.1 " + status + (status == 200 ? " OK" : " Not Found") + "\r\n"
                    + "Content-Type: text/html; charset=UTF-8\r\n"
                    + "Content-Length: " + body.length + "\r\n"
                    + "Connection: close\r\n\r\n";
            out.write(headers.getBytes(StandardCharsets.US_ASCII));
            out.write(body);
        } catch (IOException e) {
            System.out.println("[server]  error: " + e.getMessage());
        }
    }

    static String read(java.io.InputStream in) throws IOException {
        java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream();
        byte[] b = new byte[1024];
        int n;
        while ((n = in.read(b)) != -1) buf.write(b, 0, n);
        in.close();
        return new String(buf.toByteArray(), StandardCharsets.UTF_8);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit10.P09_MiniWebServer
--------------------------------------------------------------------------------
[server]  GET / HTTP/1.1
[browser] GET / -> 200 OK, text/html; charset=UTF-8
          Welcome to DDU IT Try /hello?name=You
[server]  GET /hello?name=Priya HTTP/1.1
[browser] GET /hello?name=Priya -> 200 OK, text/html; charset=UTF-8
          Hello, Priya! Generated at 11:12
[server]  GET /admin HTTP/1.1
[browser] GET /admin -> 404 Not Found, text/html; charset=UTF-8
          404 Not Found /admin does not exist
*/
