package pij.day20.webCounter;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TenVisitors {
    static void main() throws InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/"))
                .GET()
                .build();

        Thread[] visitors = new Thread[10];

        for (int i = 0; i < visitors.length; i++) {
            visitors[i] = new Thread(() -> {
                try {
                    HttpResponse<String> response = client.send(
                            request, HttpResponse.BodyHandlers.ofString());
                    System.out.println("Visitor received HTTP " + response.statusCode());
                } catch (IOException e) {
                    System.err.println("Request failed: " + e.getMessage());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Request interrupted");
                }
            });
            visitors[i].start();
        }

        for (Thread visitor : visitors) {
            visitor.join();
        }
    }
}
