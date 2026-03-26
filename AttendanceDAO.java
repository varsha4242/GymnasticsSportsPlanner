import java.sql.*;

public class AttendanceDAO {

    Connection con = DBConnection.getConnection();

    // ───── CREATE ─────────────────────────────────
    public void markAttendance(String gymnastName, String date,
                               String status, String remarks) {
        try {
            String sql = "INSERT INTO attendance "
                       + "(gymnast_name, attend_date, status, remarks) "
                       + "VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, gymnastName);
            ps.setString(2, date);
            ps.setString(3, status);
            ps.setString(4, remarks);
            ps.executeUpdate();
            System.out.println("✅ Attendance Marked Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (View All) ────────────────────────
    public void viewAllAttendance() {
        try {
            String sql   = "SELECT * FROM attendance";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n-------- All Attendance Records --------");
            while (rs.next()) {
                System.out.println(
                    "ID: "           + rs.getInt   ("id")           +
                    " | Gymnast: "   + rs.getString("gymnast_name") +
                    " | Date: "      + rs.getString("attend_date")  +
                    " | Status: "    + rs.getString("status")       +
                    " | Remarks: "   + rs.getString("remarks")
                );
            }
            System.out.println("----------------------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (Search by Gymnast) ───────────────
    public void searchAttendance(String gymnastName) {
        try {
            String sql = "SELECT * FROM attendance WHERE gymnast_name = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, gymnastName);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- Attendance for: " + gymnastName + " ----");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    "ID: "         + rs.getInt   ("id")          +
                    " | Date: "    + rs.getString("attend_date") +
                    " | Status: "  + rs.getString("status")      +
                    " | Remarks: " + rs.getString("remarks")
                );
            }
            if (!found) {
                System.out.println("⚠️ No attendance found for: " + gymnastName);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── UPDATE ─────────────────────────────────
    public void updateAttendance(int id, String newStatus, String newRemarks) {
        try {
            String sql = "UPDATE attendance SET status=?, remarks=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newStatus);
            ps.setString(2, newRemarks);
            ps.setInt   (3, id);
            ps.executeUpdate();
            System.out.println("✅ Attendance Updated!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── DELETE ─────────────────────────────────
    public void deleteAttendance(int id) {
        try {
            String sql = "DELETE FROM attendance WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Attendance Record Deleted!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
