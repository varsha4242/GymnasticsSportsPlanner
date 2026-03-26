import java.sql.*;

public class CompetitionDAO {

    Connection con = DBConnection.getConnection();

    // ───── CREATE ─────────────────────────────────
    public void addCompetition(String gymnastName, String competitionName,
                               String eventType, double score,
                               int rankPosition, String compDate) {
        try {
            String sql = "INSERT INTO competitions "
                       + "(gymnast_name, competition_name, event_type, score, rank_position, comp_date) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, gymnastName);
            ps.setString(2, competitionName);
            ps.setString(3, eventType);
            ps.setDouble(4, score);
            ps.setInt   (5, rankPosition);
            ps.setString(6, compDate);
            ps.executeUpdate();
            System.out.println("✅ Competition Record Added!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (View All) ────────────────────────
    public void viewAllCompetitions() {
        try {
            String sql   = "SELECT * FROM competitions";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n-------- All Competition Records --------");
            while (rs.next()) {
                System.out.println(
                    "ID: "            + rs.getInt   ("id")               +
                    " | Gymnast: "    + rs.getString("gymnast_name")     +
                    " | Competition: "+ rs.getString("competition_name") +
                    " | Event: "      + rs.getString("event_type")       +
                    " | Score: "      + rs.getDouble("score")            +
                    " | Rank: "       + rs.getInt   ("rank_position")    +
                    " | Date: "       + rs.getString("comp_date")
                );
            }
            System.out.println("-----------------------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (Search by Gymnast) ───────────────
    public void searchByGymnast(String gymnastName) {
        try {
            String sql = "SELECT * FROM competitions WHERE gymnast_name = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, gymnastName);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- Competitions for: " + gymnastName + " ----");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    "ID: "            + rs.getInt   ("id")               +
                    " | Competition: "+ rs.getString("competition_name") +
                    " | Event: "      + rs.getString("event_type")       +
                    " | Score: "      + rs.getDouble("score")            +
                    " | Rank: "       + rs.getInt   ("rank_position")    +
                    " | Date: "       + rs.getString("comp_date")
                );
            }
            if (!found) {
                System.out.println("⚠️ No records found for: " + gymnastName);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── UPDATE ─────────────────────────────────
    public void updateCompetition(int id, double newScore, int newRank) {
        try {
            String sql = "UPDATE competitions SET score=?, rank_position=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, newScore);
            ps.setInt   (2, newRank);
            ps.setInt   (3, id);
            ps.executeUpdate();
            System.out.println("✅ Competition Record Updated!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── DELETE ─────────────────────────────────
    public void deleteCompetition(int id) {
        try {
            String sql = "DELETE FROM competitions WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Competition Record Deleted!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
