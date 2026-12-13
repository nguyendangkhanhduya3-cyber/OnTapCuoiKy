import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.sql.*;

public class Main {
    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(8080), 0
        );

        server.createContext("/", exchange -> {
            String html = "<h1>Nguyen Dang Khanh Duy</h1>";
            html += "<h2>Project 3 - Java + MySQL</h2>";

            try {
                String url = "jdbc:mysql://mysql:3306/ontap"
                    + "?useSSL=false&allowPublicKeyRetrieval=true";

                Connection conn = DriverManager.getConnection(
                    url, "duy", "123456"
                );

                html += "<h3>Ket noi MySQL thanh cong</h3>";
                conn.close();

            } catch (Exception e) {
                html += "<h3>Ket noi MySQL that bai</h3>";
                e.printStackTrace();
            }

            byte[] data = html.getBytes();

            exchange.getResponseHeaders().set(
                "Content-Type", "text/html; charset=UTF-8"
            );

            exchange.sendResponseHeaders(200, data.length);
            exchange.getResponseBody().write(data);
            exchange.close();
        });

        server.start();
    }
}