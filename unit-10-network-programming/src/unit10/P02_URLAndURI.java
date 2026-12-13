package unit10;

import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;

/**
 * P02 - The URL class: the parts of a web address, building URLs, and URL encoding.
 *
 *   https://user@www.ddu.ac.in:443/results/sem5.html?enroll=22IT001&year=2026#marks
 *   protocol  userInfo   host     port     path         query                   ref (fragment)
 *
 * No network connection is made here (see P03 for URLConnection).
 *
 * @author sandeeprsuthar
 */
public class P02_URLAndURI {

    public static void main(String[] args) throws MalformedURLException, URISyntaxException, UnsupportedEncodingException {
        URL url = new URL("https://user@www.ddu.ac.in:443/results/sem5.html?enroll=22IT001&year=2026#marks");
        System.out.println("URL        : " + url);
        System.out.println("protocol   : " + url.getProtocol());
        System.out.println("userInfo   : " + url.getUserInfo());
        System.out.println("host       : " + url.getHost());
        System.out.println("port       : " + url.getPort() + "  (default for https: " + url.getDefaultPort() + ")");
        System.out.println("path       : " + url.getPath());
        System.out.println("query      : " + url.getQuery());
        System.out.println("ref        : " + url.getRef());
        System.out.println("file       : " + url.getFile());

        System.out.println("\nQuery parameters:");
        for (String pair : url.getQuery().split("&")) {
            String[] kv = pair.split("=");
            System.out.println("  " + kv[0] + " = " + kv[1]);
        }

        URL base = new URL("https://www.ddu.ac.in/it/syllabus/");
        System.out.println("\nRelative URLs resolved against " + base);
        System.out.println("  \"sem3.pdf\"     -> " + new URL(base, "sem3.pdf"));
        System.out.println("  \"../notice.pdf\" -> " + new URL(base, "../notice.pdf"));
        System.out.println("  \"/index.html\"  -> " + new URL(base, "/index.html"));

        String search = "core java & OOP: 100% guide";
        String encoded = URLEncoder.encode(search, "UTF-8");
        System.out.println("\nURL encoding (spaces and symbols are not allowed in URLs):");
        System.out.println("  " + search + "  ->  " + encoded);
        System.out.println("  decoded back: " + URLDecoder.decode(encoded, "UTF-8"));

        URI uri = new URI("http", "www.example.com", "/my files/report.pdf", null);
        System.out.println("\nURI builds a safe address from parts: " + uri.toASCIIString());

        for (String bad : new String[]{"www.ddu.ac.in", "htp://x.com"}) {
            try {
                new URL(bad);
            } catch (MalformedURLException e) {
                System.out.println("Invalid URL '" + bad + "' -> MalformedURLException: " + e.getMessage());
            }
        }
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit10.P02_URLAndURI
--------------------------------------------------------------------------------
URL        : https://user@www.ddu.ac.in:443/results/sem5.html?enroll=22IT001&year=2026#marks
protocol   : https
userInfo   : user
host       : www.ddu.ac.in
port       : 443  (default for https: 443)
path       : /results/sem5.html
query      : enroll=22IT001&year=2026
ref        : marks
file       : /results/sem5.html?enroll=22IT001&year=2026

Query parameters:
  enroll = 22IT001
  year = 2026

Relative URLs resolved against https://www.ddu.ac.in/it/syllabus/
  "sem3.pdf"     -> https://www.ddu.ac.in/it/syllabus/sem3.pdf
  "../notice.pdf" -> https://www.ddu.ac.in/it/notice.pdf
  "/index.html"  -> https://www.ddu.ac.in/index.html

URL encoding (spaces and symbols are not allowed in URLs):
  core java & OOP: 100% guide  ->  core+java+%26+OOP%3A+100%25+guide
  decoded back: core java & OOP: 100% guide

URI builds a safe address from parts: http://www.example.com/my%20files/report.pdf
Invalid URL 'www.ddu.ac.in' -> MalformedURLException: no protocol: www.ddu.ac.in
Invalid URL 'htp://x.com' -> MalformedURLException: unknown protocol: htp
*/
