import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
// import com.sun.net.gson.Gson;
import java.io.*;
import java.net.InetSocketAddress;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;


public class Server {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/equipment", exchange -> {
            addCors(exchange);
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            // Here you would typically fetch equipment data from the database
            // For demonstration, we'll return a static response
            equipmentDAO eqDAO = new equipmentDAO();

            List<equipment> equipmentList = eqDAO.getAllEquipment();

            Gson gson = new Gson();

        
            
            String response = "[{\"ID\":1,\"name\":\"Transformer A\",\"healthScore\":85,\"voltageRating\":120}]";
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        
        });

        server.start();
        System.out.println("Server started on port 8080");
    }

    private static void addCors(HttpExchange exchange) {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
    }
}
