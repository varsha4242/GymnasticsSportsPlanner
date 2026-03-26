import java.sql.*;

public class GymnastDAO {

    Connection con = DBConnection.getConnection();

    // ───── CREATE ─────────────────────────────────
    public void addGymnast(String name, int age, String level,
                           String coachName, String training) {
        try {
            String sql = "INSERT INTO gymnasts (name, age, level, coach_name, training) "
                       + "VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt   (2, age);
            ps.setString(3, level);
            ps.setString(4, coachName);
            ps.setString(5, training);
            ps.executeUpdate();
            System.out.println("✅ Gymnast Added Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (View All) ────────────────────────
    public void viewAllGymnasts() {
        try {
            String sql    = "SELECT * FROM gymnasts";
            Statement st  = con.createStatement();
            ResultSet rs  = st.executeQuery(sql);

            System.out.println("\n-------- All Gymnasts --------");
            while (rs.next()) {
                System.out.println(
                    "ID: "       + rs.getInt   ("id")         +
                    " | Name: "  + rs.getString("name")       +
                    " | Age: "   + rs.getInt   ("age")        +
                    " | Level: " + rs.getString("level")      +
                    " | Coach: " + rs.getString("coach_name") +
                    " | Training: " + rs.getString("training")
                );
            }
            System.out.println("------------------------------");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── UPDATE ─────────────────────────────────
    public void updateGymnast(int id, String newLevel, String newTraining) {
        try {
            String sql = "UPDATE gymnasts SET level=?, training=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newLevel);
            ps.setString(2, newTraining);
            ps.setInt   (3, id);
            ps.executeUpdate();
            System.out.println("✅ Gymnast Updated Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── DELETE ─────────────────────────────────
    public void deleteGymnast(int id) {
        try {
            String sql = "DELETE FROM gymnasts WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Gymnast Deleted Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}