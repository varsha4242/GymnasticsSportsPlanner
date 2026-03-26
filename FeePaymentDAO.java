import java.sql.*;

public class FeePaymentDAO {

    Connection con = DBConnection.getConnection();

    // ───── CREATE ─────────────────────────────────
    public void addPayment(String gymnastName, double amountPaid,
                           String paymentDate, String paymentMethod,
                           String paymentStatus) {
        try {
            String sql = "INSERT INTO fee_payments "
                       + "(gymnast_name, amount_paid, payment_date, payment_method, payment_status) "
                       + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, gymnastName);
            ps.setDouble(2, amountPaid);
            ps.setString(3, paymentDate);
            ps.setString(4, paymentMethod);
            ps.setString(5, paymentStatus);
            ps.executeUpdate();
            System.out.println("✅ Payment Record Added!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (View All) ────────────────────────
    public void viewAllPayments() {
        try {
            String sql   = "SELECT * FROM fee_payments";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n-------- All Fee Payment Records --------");
            while (rs.next()) {
                System.out.println(
                    "ID: "             + rs.getInt   ("id")             +
                    " | Gymnast: "     + rs.getString("gymnast_name")   +
                    " | Amount: Rs."   + rs.getDouble("amount_paid")    +
                    " | Date: "        + rs.getString("payment_date")   +
                    " | Method: "      + rs.getString("payment_method") +
                    " | Status: "      + rs.getString("payment_status")
                );
            }
            System.out.println("-----------------------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── READ (Search by Gymnast) ───────────────
    public void searchPayment(String gymnastName) {
        try {
            String sql = "SELECT * FROM fee_payments WHERE gymnast_name = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, gymnastName);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- Payments for: " + gymnastName + " ----");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    "ID: "           + rs.getInt   ("id")             +
                    " | Amount: Rs." + rs.getDouble("amount_paid")    +
                    " | Date: "      + rs.getString("payment_date")   +
                    " | Method: "    + rs.getString("payment_method") +
                    " | Status: "    + rs.getString("payment_status")
                );
            }
            if (!found) {
                System.out.println("⚠️ No payments found for: " + gymnastName);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── UPDATE ─────────────────────────────────
    public void updatePayment(int id, double newAmount, String newStatus) {
        try {
            String sql = "UPDATE fee_payments SET amount_paid=?, payment_status=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, newAmount);
            ps.setString(2, newStatus);
            ps.setInt   (3, id);
            ps.executeUpdate();
            System.out.println("✅ Payment Record Updated!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ───── DELETE ─────────────────────────────────
    public void deletePayment(int id) {
        try {
            String sql = "DELETE FROM fee_payments WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Payment Record Deleted!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}