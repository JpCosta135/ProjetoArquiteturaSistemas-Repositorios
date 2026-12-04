package Server;
import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class UsuariosServer {
    private HttpServer server;

    public UsuariosServer() {
    }
    public void iniciar() throws IOException {
        server = HttpServer.create(
                new InetSocketAddress(8081), 0
        );
        server.createContext("/usuarios", exchange -> {
            String metodo = exchange.getRequestMethod();
            String caminho = exchange.getRequestURI().getPath();
             if (metodo.equals("GET")) {
                String[] partes = caminho.split("/");
                if (partes.length == 3 && !partes[2].isBlank()) {
                    String matricula = partes[2];
                    String resposta = "Consulta do usuario: " + matricula;
                    byte[] respostaBytes = resposta.getBytes(StandardCharsets.UTF_8);
                    exchange.getResponseHeaders().set(
                            "Content-Type", "text/plain; charset=UTF-8"
                    );
                    exchange.sendResponseHeaders(200, respostaBytes.length);
                    try (OutputStream os = exchange.getResponseBody()) {
                        os.write(respostaBytes);
                    }
                } else {
                    String resposta = "Matricula nao informada";
                    byte[] respostaBytes = resposta.getBytes(StandardCharsets.UTF_8);
                    exchange.getResponseHeaders().set(
                            "Content-Type", "text/plain; charset=UTF-8"
                    );
                    exchange.sendResponseHeaders(400, respostaBytes.length);
                    try (OutputStream os = exchange.getResponseBody()) {
                        os.write(respostaBytes);
                    }
                }
            } else {
                String resposta = "Metodo nao permitido";
                byte[] respostaBytes = resposta.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set(
                        "Content-Type", "text/plain; charset=UTF-8"
                );
                exchange.sendResponseHeaders(405, respostaBytes.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(respostaBytes);
                }
            }
            exchange.close();
        });
        server.start();
        System.out.println(
                "Microservico de Usuarios iniciado na porta 8081"
        );
    }

    public void parar() {
        if (server != null) {
            server.stop(0);
        }
    }
}
