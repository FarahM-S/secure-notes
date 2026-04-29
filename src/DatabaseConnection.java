
import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/secure-notes?useSSL=false&serverTimezone=UTC";
    private static String USER;
    private static String PASSWORD;

    private static Connection connection;

    private static void setUserAndPassword() {
        if (USER == null) {
            Dotenv dotenv = Dotenv.load();
            USER = dotenv.get("DB_USER");
            PASSWORD = dotenv.get("DB_PASSWORD");
        }

    }

    public static Connection getConnection() throws SQLException {
        setUserAndPassword();
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected successfully.");
        }
        return connection;
    }


}

