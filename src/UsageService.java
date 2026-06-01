import java.sql.*;
import java.util.Scanner;

public class UsageService {

    public void addUsage() {
        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("User ID: ");
            int userId = sc.nextInt();

            System.out.print("Units: ");
            double units = sc.nextDouble();

            String query = "INSERT INTO usage(user_id,reading_date,units_consumed) VALUES(?,CURDATE(),?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ps.setDouble(2, units);

            ps.executeUpdate();
            System.out.println("Usage Added!");

            if (units > 500) {
                String leak = "INSERT INTO leakage(user_id,detected_date,status) VALUES(?,CURDATE(),'Detected')";
                PreparedStatement lp = con.prepareStatement(leak);
                lp.setInt(1, userId);
                lp.executeUpdate();

                System.out.println("Leak Detected!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}