import java.sql.*;

public class InjuryDAO {

    Connection con = DBConnection.getConnection();

    // ───── CREATE ─────────────────────────────────
    public void addInjury(String gymnastName, String injuryType,
                          String injuryDate, String severity,
                          String treatment, String recoveryDate) {
        try {
            String sql = "INSERT INTO injuries "
                       + "(gymnast_name, injury_type, injury_date, severity, treatment, recovery_date) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, gymnastName);
            ps.setString(2, injuryType);
            ps.setString(3, injuryDate);
            ps.setString(4, severity);
            ps.setString(5, treatment);
            ps.setString(6, recoveryDate);
            ps.executeUpdate();
            System.out.println("✅ Injury Record Added!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (View All) ────────────────────────
    public void viewAllInjuries() {
        try {
            String sql   = "SELECT * FROM injuries";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n-------- All Injury Records --------");
            while (rs.next()) {
                System.out.println(
                    "ID: "             + rs.getInt   ("id")            +
                    " | Gymnast: "     + rs.getString("gymnast_name")  +
                    " | Injury: "      + rs.getString("injury_type")   +
                    " | Date: "        + rs.getString("injury_date")   +
                    " | Severity: "    + rs.getString("severity")      +
                    " | Treatment: "   + rs.getString("treatment")     +
                    " | Recovery: "    + rs.getString("recovery_date")
                );
            }
            System.out.println("------------------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (Search by Gymnast) ───────────────
    public void searchInjury(String gymnastName) {
        try {
            String sql = "SELECT * FROM injuries WHERE gymnast_name = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, gymnastName);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- Injuries for: " + gymnastName + " ----");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    "ID: "           + rs.getInt   ("id")           +
                    " | Injury: "    + rs.getString("injury_type")  +
                    " | Date: "      + rs.getString("injury_date")  +
                    " | Severity: "  + rs.getString("severity")     +
                    " | Treatment: " + rs.getString("treatment")    +
                    " | Recovery: "  + rs.getString("recovery_date")
                );
            }
            if (!found) {
                System.out.println("⚠️ No injury records found for: " + gymnastName);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── UPDATE ─────────────────────────────────
    public void updateInjury(int id, String newTreatment, String newRecoveryDate) {
        try {
            String sql = "UPDATE injuries SET treatment=?, recovery_date=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newTreatment);
            ps.setString(2, newRecoveryDate);
            ps.setInt   (3, id);
            ps.executeUpdate();
            System.out.println("✅ Injury Record Updated!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── DELETE ─────────────────────────────────
    public void deleteInjury(int id) {
        try {
            String sql = "DELETE FROM injuries WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Injury Record Deleted!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}