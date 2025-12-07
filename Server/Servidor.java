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
    // Porta padrão do servidor caso não seja passada via argumento
    public static final String PORTA_PADRAO = "3000";

    public static void main(String[] args) throws Exception {
        // Valida quantidade de argumentos: no máximo 1 (porta)
        if (args != null && args.length > 1) {
            System.err.println("Uso esperado: java Servidor [PORTA]\n");
            return;
        }

        // Define a porta a partir do argumento ou usa a padrão
        String portaStr = PORTA_PADRAO;
        if (args != null && args.length == 1)
            portaStr = args[0];

        int port;
        try {
            // Converte a porta para inteiro (para ser utilizada)
            port = Integer.parseInt(portaStr);
        } catch (Exception e) {
            System.err.println("Escolha uma porta apropriada e liberada para uso!\n");
            return;
        }

        HttpServer server;
        try {
            // Cria o servidor HTTP na porta informada
            server = HttpServer.create(new InetSocketAddress(port), 0);
        } catch (Exception e) {
            System.err.println("Escolha uma porta apropriada e liberada para uso!\n");
            return;
        }

        // Cria o endpoint /date/validate com o handler de validação de datas
        server.createContext("/date/validate", new ValidateDateHandler());
        // Usa executor padrão (thread pool interno)
        server.setExecutor(null);
        // Inicia o servidor
        server.start();

        System.out.println("Servidor de validação iniciado na porta " + port + " (GET/POST /date/validate)");
    }

    static class ValidateDateHandler implements HttpHandler {
        private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Configura CORS para permitir chamadas de diferentes origens
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            // Trata pré-flight (OPTIONS) retornando 204 (No Content)
            //pré-flight é uma requisição enviada pelo navegador antes da requisição real, para verificar se o servidor aceita a requisição real
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            String dateStr = null;

            // Caso GET, lê o parâmetro "date", da string 'query' após formatar
            if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) { 
                String query = exchange.getRequestURI().getQuery();
                if (query != null) {
                    for (String part : query.split("&")) {
                        String[] kv = part.split("=", 2);
                        if (kv.length == 2 && kv[0].equals("date")) {
                            // Decodifica valor do parâmetro para o padrão UTF-8
                            dateStr = java.net.URLDecoder.decode(kv[1], StandardCharsets.UTF_8);
                            break;
                        }
                    }
                }
            // Caso seja POST, faz uma extração simples do valor "date" do JSON
            } else if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                // Lê todo o corpo da requisição
                byte[] body = exchange.getRequestBody().readAllBytes();
                String json = new String(body, StandardCharsets.UTF_8);
                // Busca a chave "date" de forma manual (sem parser de JSON)
                int i = json.indexOf("\"date\"");
                if (i >= 0) {
                    int colon = json.indexOf(":", i);
                    int firstQuote = json.indexOf('"', colon + 1);
                    int secondQuote = json.indexOf('"', firstQuote + 1);
                    // Extrai o conteúdo entre aspas após "date": "valor"
                    if (colon > 0 && firstQuote > 0 && secondQuote > firstQuote) {
                        dateStr = json.substring(firstQuote + 1, secondQuote);
                    }
                }
            }

            // Valida a data
            boolean valid = isValidDate(dateStr);
            // Monta resposta JSON simples com o resultado
            String resp = "{\"valid\":" + valid + "}";
            byte[] out = resp.getBytes(StandardCharsets.UTF_8);

            // Define Content-Type apropriado e envia resposta 200
            exchange.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
            exchange.sendResponseHeaders(200, out.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(out);
            }
        }

        // Valida se a string representa uma data no formato yyyy-MM-dd
        // e se não está no futuro em relação à data atual
        private boolean isValidDate(String s) {
            if (s == null || s.isBlank())
                return false;
            try {
                LocalDate selected = LocalDate.parse(s, FMT);
                LocalDate today = LocalDate.now();
                // Retorna true se a data for hoje ou passada; false se for futura
                return !selected.isAfter(today);
            } catch (DateTimeParseException e) {
                // Retorna false caso o parsing falhe (formato inválido)
                return false;
            }
        }
    }

}
