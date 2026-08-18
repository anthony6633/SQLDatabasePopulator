import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class equipmentDAO {
    
    public void insertEquipment(equipment eq) {
        String sql = "INSERT INTO equipment (name, healthScore, voltageRating) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, eq.getName());
            pstmt.setInt(2, eq.getHealthScore());
            pstmt.setInt(3, eq.getVoltageRating());

            pstmt.executeUpdate();
            // System.out.println("Equipment inserted successfully.");

            ResultSet generatedKeys = pstmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                int generatedId = generatedKeys.getInt(1);
                // System.out.println("Generated ID: " + generatedId);
                eq.setID(generatedId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    List<equipment> getAllEquipment() {
        List<equipment> equipmentList = new ArrayList<>();
        String sql = "SELECT * FROM equipment";

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                int id = rs.getInt("ID");
                String name = rs.getString("name");
                int healthScore = rs.getInt("healthScore");
                int voltageRating = rs.getInt("voltageRating");

                equipment eq = new equipment(name, healthScore, voltageRating);
                eq.setID(id);
                equipmentList.add(eq);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return equipmentList;
    }
}