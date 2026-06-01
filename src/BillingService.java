import java.sql.*;
import java.util.Scanner;

public class BillingService {

    public void generateBill() {
        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("User ID: ");
            int userId = sc.nextInt();

            System.out.print("Units: ");
            double units = sc.nextDouble();

            double amount = units * 5;

            String query = "INSERT INTO billing(user_id,month,units,amount,status) VALUES(?,MONTHNAME(CURDATE()),?,?, 'Unpaid')";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ps.setDouble(2, units);
            ps.setDouble(3, amount);

            ps.executeUpdate();

            System.out.println("Bill: ₹" + amount);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}