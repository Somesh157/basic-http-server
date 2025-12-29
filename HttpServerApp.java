import java.net.ServerSocket;
import java.nio.charset.StandardCharsets;

public class HttpServerApp {
    public static void main(String[] args)throws Exception {
        var severSocket = new ServerSocket(8080);

        while (true) {
            var connection = severSocket.accept();

            try(var os = connection.getOutputStream()){
                var body = """
                {
                    "id":1
                }
                """;
                var reponse = """
                        HTTP/1.1 200 OK
                        Content-Type : application/json
                        Content-length : %d
                        
                        %s
                        """.formatted(body.getBytes(StandardCharsets.UTF_8).length,body);

                os.write(reponse.getBytes(StandardCharsets.UTF_8));
            }
        }
    }
}