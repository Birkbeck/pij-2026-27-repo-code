package pij.day20.webCounter;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class SimpleHttpServer {
    private static final WebCounter webCounter = new WebCounter();

    static void main() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/", exchange -> {
            // Don't count requests for other paths, such as /favicon.ico.
            if (!exchange.getRequestURI().getPath().equals("/")) {
                exchange.sendResponseHeaders(404, -1);
                exchange.close();
                return;
            }

            int views = webCounter.incrementViews();
            IO.println("Page requested. Total views: " + views);

            String html = """
                    <html>
                        <body>
                            <h1>Welcome</h1>
                            <p>Page views: %d</p>
                        </body>
                    </html>
                    """.formatted(views);

            byte[] response = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set(
                    "Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.length);

            try (OutputStream output = exchange.getResponseBody()) {
                output.write(response);
            }
        });

        server.start();
        IO.println("Server running on http://localhost:8080");
    }
}