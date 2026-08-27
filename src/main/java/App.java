import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class App {
    private static final String VALID_TOKEN = System.getenv("APP_TOKEN");
    private static final String ADMIN_TOKEN = System.getenv("ADMIN_TOKEN");

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/protected", new ProtectedHandler());
        server.createContext("/admin", new AdminHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("Server started on port 8080");
    }

    static class ProtectedHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String authHeader = exchange.getRequestHeaders().getFirst("Authorization");
            String response;
            int statusCode;

            if (InputValidator.isMalformed(authHeader)) {
                response = "Malformed Authorization header";
                statusCode = 400;
            } else if (TokenValidator.isValid(authHeader, VALID_TOKEN)) {
                response = "Access granted";
                statusCode = 200;
            } else {
                response = "Access denied";
                statusCode = 401;
            }
            respond(exchange, statusCode, response);
        }
    }

    static class AdminHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String authHeader = exchange.getRequestHeaders().getFirst("Authorization");
            String response;
            int statusCode;

            if (InputValidator.isMalformed(authHeader)) {
                response = "Malformed Authorization header";
                statusCode = 400;
            } else if (!TokenValidator.isValid(authHeader, VALID_TOKEN) && !TokenValidator.isValid(authHeader, ADMIN_TOKEN)) {
                response = "Access denied";
                statusCode = 401;
            } else if (!TokenValidator.isValid(authHeader, ADMIN_TOKEN)) {
                response = "Insufficient permissions";
                statusCode = 403;
            } else {
                response = "Admin access granted";
                statusCode = 200;
            }
            respond(exchange, statusCode, response);
        }
    }

    private static void respond(HttpExchange exchange, int statusCode, String response) throws IOException {
        exchange.sendResponseHeaders(statusCode, response.length());
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}