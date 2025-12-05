import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;     

public class Servidor {
    public static final String PORTA_PADRAO = "3000";

    public static void main(String[] args) throws Exception {
        if (args != null && args.length > 1) {
            System.err.println("Uso esperado: java Servidor [PORTA]\n");
            return;
        }

        String portaStr = PORTA_PADRAO;
        if (args != null && args.length == 1)
            portaStr = args[0];

        int port;
        try {
            port = Integer.parseInt(portaStr);
        } catch (Exception e) {
            System.err.println("Escolha uma porta apropriada e liberada para uso!\n");
            return;
        }

        HttpServer server;
        try {
            server = HttpServer.create(new InetSocketAddress(port), 0);
        } catch (Exception e) {
            System.err.println("Escolha uma porta apropriada e liberada para uso!\n");
            return;
        }

        server.createContext("/date/validate", new ValidateDateHandler());
        server.setExecutor(null);
        server.start();

        System.out.println("Servidor de validação iniciado na porta " + port + " (GET/POST /date/validate)");
    }

    static class ValidateDateHandler implements HttpHandler {
        private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            //adiciona headers permitidos para o CORS
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) { //se for OPTIONS, envia resposta 204(No Content)
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            String dateStr = null;
            if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) { 
                String query = exchange.getRequestURI().getQuery();
                if (query != null) {
                    for (String part : query.split("&")) {
                        String[] kv = part.split("=", 2);
                        if (kv.length == 2 && kv[0].equals("date")) {
                            dateStr = java.net.URLDecoder.decode(kv[1], StandardCharsets.UTF_8);
                            break;
                        }
                    }
                }
            } else if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                byte[] body = exchange.getRequestBody().readAllBytes();
                String json = new String(body, StandardCharsets.UTF_8);
                int i = json.indexOf("\"date\"");
                if (i >= 0) {
                    int colon = json.indexOf(":", i);
                    int firstQuote = json.indexOf('"', colon + 1);
                    int secondQuote = json.indexOf('"', firstQuote + 1);
                    if (colon > 0 && firstQuote > 0 && secondQuote > firstQuote) {
                        dateStr = json.substring(firstQuote + 1, secondQuote);
                    }
                }
            }

            boolean valid = isValidDate(dateStr);
            String resp = "{\"valid\":" + valid + "}";
            byte[] out = resp.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
            exchange.sendResponseHeaders(200, out.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(out);
            }
        }

        private boolean isValidDate(String s) {
            if (s == null || s.isBlank())
                return false;
            try {
                LocalDate selected = LocalDate.parse(s, FMT);
                LocalDate today = LocalDate.now();
                return !selected.isAfter(today);
            } catch (DateTimeParseException e) {
                return false;
            }
        }
    }

}
