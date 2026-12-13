# Unit 10: Network Programming

**Author:** sandeeprsuthar

**Syllabus topics:** TCP and UDP, Socket, ServerSocket, InetAddress, URL, URLConnection, client-server and multi-threaded applications.

Every program ends with an `OUTPUT` comment block showing what it printed when it was run. Programs that read input show the typed values after each prompt.

> Every program starts its own server on localhost and then acts as the client, so it works without internet. P04 and P07 can also run as separate server and client: `java unit10.P07_ChatServerClient server 6000` in one terminal and `java unit10.P07_ChatServerClient client 6000 Sandeep` in others.

## Programs (basic to advanced)

| Program | What it shows | Type |
|---|---|---|
| [P01_InetAddressDemo](src/unit10/P01_InetAddressDemo.java) | InetAddress: an IP address (and optionally its host name) |  |
| [P02_URLAndURI](src/unit10/P02_URLAndURI.java) | The URL class: the parts of a web address, building URLs, and URL encoding |  |
| [P03_URLConnectionHttp](src/unit10/P03_URLConnectionHttp.java) | URLConnection / HttpURLConnection: talk to a web server from Java |  |
| [P04_TcpEchoServerClient](src/unit10/P04_TcpEchoServerClient.java) | TCP client-server with Socket and ServerSocket (Lab 11, socket programming) |  |
| [P05_UdpDatagram](src/unit10/P05_UdpDatagram.java) | UDP with DatagramSocket and DatagramPacket |  |
| [P06_MultiThreadedServer](src/unit10/P06_MultiThreadedServer.java) | A multi-threaded server: each client is handled in its own thread (from a thread pool), so a slow client does not... |  |
| [P07_ChatServerClient](src/unit10/P07_ChatServerClient.java) | A multi-client chat server (client-server + multi-threaded application) | Real world |
| [P08_FileTransfer](src/unit10/P08_FileTransfer.java) | Send a file over a TCP socket (like a simple file-sharing app) | Real world |
| [P09_MiniWebServer](src/unit10/P09_MiniWebServer.java) | A tiny web server written with only ServerSocket - it shows what HTTP really is: plain text lines over a TCP socket | Real world |

## Run from the command line

From this folder (`unit-10-network-programming`):

```bash
javac -d out src/unit10/*.java
java -cp out unit10.P01_InetAddressDemo
```

Single-file programs can also run directly (Java 11+): `java src/unit10/P01_InetAddressDemo.java`

In IntelliJ or NetBeans, open the program and click Run (see the main README for setup).
