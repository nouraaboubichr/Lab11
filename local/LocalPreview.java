import com.example.demo.GreetingMessages;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

// Aperçu Java standard : ce programme n'est pas Spring Boot ni Docker.
public class LocalPreview {
    private static void respond(HttpExchange ex, String result) throws java.io.IOException {
        byte[] body = result.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
        ex.sendResponseHeaders(200, body.length);
        try (var out = ex.getResponseBody()) { out.write(body); }
    }

    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "18081"));
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/hello", ex -> respond(ex, GreetingMessages.hello()));
        server.createContext("/greet", ex -> respond(ex,
            GreetingMessages.greet(System.getenv().getOrDefault("GREETING", "Bonjour"))));
        server.start();
        System.out.println("Aperçu Java local (sans Spring Boot ni Docker) : http://127.0.0.1:" + port);
    }
}
