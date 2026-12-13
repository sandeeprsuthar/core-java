package unit10;

import com.sun.net.httpserver.HttpServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;

/**
 * P03 - URLConnection / HttpURLConnection: talk to a web server from Java.
 * So that it works offline, the program first starts a tiny local web server (JDK's built-in
 * com.sun.net.httpserver) with three pages, then acts as the client:
 *   GET  /api/student?id=22IT001  -> JSON
 *   POST /api/feedback            -> sends form data
 *   GET  /missing                 -> 404 handling
 * Pass a real URL as an argument to fetch it instead (needs internet), e.g. https://example.com
 *
 * @author sandeeprsuthar
 */
public class P03_URLConnectionHttp {

    public static void main(String[] args) throws IOException {
        if (args.length > 0) { fetch(args[0]); return; }

        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);   // port 0 = any free port
        server.createContext("/api/student", ex -> {
            String q = ex.getRequestURI().getQuery();
            reply(ex, 200, "application/json", "{\"query\":\"" + q + "\",\"name\":\"Sandeep Suthar\",\"branch\":\"IT\",\"cgpa\":8.75}");
        });
        server.createContext("/api/feedback", ex -> {
            String body = read(ex.getRequestBody());
            reply(ex, 201, "text/plain", "Thanks! Server received " + body.length() + " characters: " + body);
        });
        server.createContext("/", ex -> reply(ex, 404, "text/plain", "Page not found"));
        server.start();
        String base = "http://127.0.0.1:" + server.getAddress().getPort();
        System.out.println("Local test server started (port chosen automatically)\n");

        System.out.println("1) GET with URLConnection:");
        URLConnection c = new URL(base + "/api/student?id=22IT001").openConnection();
        System.out.println("   Content-Type: " + c.getContentType());
        System.out.println("   Body: " + read(c.getInputStream()));

        System.out.println("\n2) POST with HttpURLConnection:");
        HttpURLConnection post = (HttpURLConnection) new URL(base + "/api/feedback").openConnection();
        post.setRequestMethod("POST");
        post.setDoOutput(true);                                     // we will send a request body
        post.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        try (OutputStream out = post.getOutputStream()) {
            out.write("rating=5&comment=Great+lab+sessions".getBytes(StandardCharsets.UTF_8));
        }
        System.out.println("   Response: " + post.getResponseCode() + " " + post.getResponseMessage());
        System.out.println("   Body: " + read(post.getInputStream()));

        System.out.println("\n3) Handling an error status:");
        HttpURLConnection missing = (HttpURLConnection) new URL(base + "/missing").openConnection();
        int code = missing.getResponseCode();
        System.out.println("   Response code " + code + "; body from getErrorStream(): " + read(missing.getErrorStream()));
        System.out.println("   (getInputStream() would throw FileNotFoundException for 404)");

        server.stop(0);
        System.out.println("\nServer stopped.");
    }

    static void fetch(String address) throws IOException {
        HttpURLConnection c = (HttpURLConnection) new URL(address).openConnection();
        c.setConnectTimeout(5000);
        c.setReadTimeout(5000);
        System.out.println(c.getResponseCode() + " " + c.getResponseMessage() + ", type " + c.getContentType() + ", length " + c.getContentLengthLong());
        String body = read(c.getInputStream());
        System.out.println(body.substring(0, Math.min(300, body.length())));
    }

    static void reply(com.sun.net.httpserver.HttpExchange ex, int status, String type, String text) throws IOException {
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", type);
        ex.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(bytes); }
    }

    static String read(InputStream in) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String line;
            while ((line = r.readLine()) != null) sb.append(line);
        }
        return sb.toString();
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit10.P03_URLConnectionHttp
--------------------------------------------------------------------------------
Local test server started (port chosen automatically)

1) GET with URLConnection:
   Content-Type: application/json
   Body: {"query":"id=22IT001","name":"Sandeep Suthar","branch":"IT","cgpa":8.75}

2) POST with HttpURLConnection:
   Response: 201 Created
   Body: Thanks! Server received 35 characters: rating=5&comment=Great+lab+sessions

3) Handling an error status:
   Response code 404; body from getErrorStream(): Page not found
   (getInputStream() would throw FileNotFoundException for 404)

Server stopped.
*/
