import java.sql.*;

public class LeakageService {

    public void viewLeaks() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM leakage";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- Leakage Reports ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("leak_id") + " | " +
                    rs.getInt("user_id") + " | " +
                    rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}