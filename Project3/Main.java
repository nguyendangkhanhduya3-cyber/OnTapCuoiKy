import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.sql.*;

public class Main {
    public static void main(String[] args) throws Exception {

        int port = Integer.parseInt(
            System.getenv().getOrDefault("PORT", "8080")
        );

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", port), 0
        );

        server.createContext("/", exchange -> {

            String html = "<h1>Nguyen Dang Khanh Duy</h1>";
            html += "<h2>Project 3 - Java + MySQL</h2>";

            String host = System.getenv().getOrDefault("MYSQLHOST", "mysql");
            String dbPort = System.getenv().getOrDefault("MYSQLPORT", "3306");
            String db = System.getenv().getOrDefault("MYSQLDATABASE", "ontap");
            String user = System.getenv().getOrDefault("MYSQLUSER", "duy");
            String pass = System.getenv().getOrDefault("MYSQLPASSWORD", "123456");

            String url = "jdbc:mysql://" + host + ":" + dbPort + "/" + db
                       + "?sslMode=REQUIRED&connectTimeout=5000";

            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                html += "<h3>Ket noi MySQL thanh cong</h3>";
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