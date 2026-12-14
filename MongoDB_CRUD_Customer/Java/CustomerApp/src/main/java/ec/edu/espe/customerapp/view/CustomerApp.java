package ec.edu.espe.customerapp.view;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import ec.edu.espe.customerapp.controller.CustomerController;
import ec.edu.espe.customerapp.model.Customer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * SERVIDOR web con CRUD de clientes.
 * Rutas:
 *   GET    /computerstore/customers
 *   GET    /computerstore/customers/stats
 *   GET    /computerstore/customers/{id}
 *   POST   /computerstore/customers
 *   PUT    /computerstore/customers/{id}
 *   DELETE /computerstore/customers/{id}
 *
 * @author Marcos Mamarandi, @ESPE
 */
public class CustomerApp {

    private static final String BASE = "/computerstore/customers";
    private static final Gson gson = new Gson();
    private static final CustomerController controller = new CustomerController();

    public static void main(String[] args) throws IOException {
        int port = 3013;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext(BASE, CustomerApp::handle);
        server.setExecutor(null);
        server.start();
        System.out.println("Marcos Computers Store Server is " + port);
    }

    private static void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod().toUpperCase();
        // Lo que viene después de /computerstore/customers: "", "/stats" o "/5"
        String rest = exchange.getRequestURI().getPath().substring(BASE.length()).replaceAll("/+$", "");

        try {
            if (rest.isEmpty()) {
                switch (method) {
                    case "GET" -> send(exchange, 200, controller.findAll());
                    case "POST" -> {
                        Customer c = gson.fromJson(readBody(exchange), Customer.class);
                        if (c == null || c.getName() == null) {
                            send(exchange, 400, Map.of("message", "Datos inválidos"));
                        } else if (controller.create(c)) {
                            send(exchange, 201, c);
                        } else {
                            send(exchange, 400, Map.of("message", "Ya existe un cliente con ese id"));
                        }
                    }
                    default -> send(exchange, 405, Map.of("message", "Método no permitido"));
                }
            } else if (rest.equals("/stats") && method.equals("GET")) {
                send(exchange, 200, controller.getStats());
            } else {
                int id = Integer.parseInt(rest.substring(1));
                switch (method) {
                    case "GET" -> {
                        Customer c = controller.findById(id);
                        if (c == null) send(exchange, 404, Map.of("message", "Cliente no encontrado"));
                        else send(exchange, 200, c);
                    }
                    case "PUT" -> {
                        Customer data = gson.fromJson(readBody(exchange), Customer.class);
                        if (controller.update(id, data)) send(exchange, 200, controller.findById(id));
                        else send(exchange, 404, Map.of("message", "Cliente no encontrado"));
                    }
                    case "DELETE" -> {
                        if (controller.delete(id)) send(exchange, 200, Map.of("message", "Cliente eliminado"));
                        else send(exchange, 404, Map.of("message", "Cliente no encontrado"));
                    }
                    default -> send(exchange, 405, Map.of("message", "Método no permitido"));
                }
            }
        } catch (NumberFormatException e) {
            send(exchange, 400, Map.of("message", "El id debe ser un número"));
        } catch (JsonSyntaxException e) {
            send(exchange, 400, Map.of("message", "JSON inválido"));
        } catch (Exception e) {
            send(exchange, 500, Map.of("message", String.valueOf(e.getMessage())));
        }
    }

    private static String readBody(HttpExchange exchange) throws IOException {
        return new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
    }

    private static void send(HttpExchange exchange, int status, Object body) throws IOException {
        byte[] bytes = gson.toJson(body).getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
