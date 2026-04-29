import org.mindrot.jbcrypt.BCrypt;

import java.sql.*;

public class User {

    public boolean register(String username, String password) {
        String sql = "INSERT INTO user(username, password) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String hashedPassword = BCrypt.hashpw(password,BCrypt.gensalt());

            stmt.setString(1, username);
            stmt.setString(2, hashedPassword);
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error registering user: " + e.getMessage());
            return false;
        }
    }

    public int login(String username, String password) {
        String sql = "SELECT id, password FROM user WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String hashedPasswordFromDataBase = rs.getString("password");

                if (BCrypt.checkpw(password, hashedPasswordFromDataBase)) {
                    return rs.getInt("id");
                } else {
                    System.out.println("Fel lösenord.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }

        return -1;
    }



}