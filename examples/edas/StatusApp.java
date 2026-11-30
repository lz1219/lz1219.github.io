import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public final class StatusApp {
    private static final String VERSION = "v1";

    public static void main(String[] args) throws IOException {
        int port = Integer.getInteger("http.port", 8080);
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/ready", exchange -> respond(exchange, "ready"));
        server.createContext("/version", exchange -> respond(exchange, VERSION));
        server.start();
        System.out.printf("StatusApp %s listening on port %d%n", VERSION, port);
    }

    private static void respond(HttpExchange exchange, String value) throws IOException {
        byte[] body = (value + "\n").getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
        exchange.sendResponseHeaders(200, body.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(body);
        }
    }
}
