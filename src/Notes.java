import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Notes {

    public void addNote(int userId, String note) {
        String sql = "INSERT INTO notes(userid, note) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            stmt.setString(2, note);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error adding note: " + e.getMessage());
        }
    }

    public List<String> getNotes(int userId) {
        List<String> notes = new ArrayList<>();
        String sql = "SELECT note FROM notes WHERE userid = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                notes.add(rs.getString("note"));
            }

        } catch (SQLException e) {
            System.out.println("Error fetching notes: " + e.getMessage());
        }

        return notes;
    }
}