import java.sql.*;
import java.util.Scanner;

public class ComplaintService {

    public void addComplaint() {
        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("User ID: ");
            int userId = sc.nextInt();
            sc.nextLine();

            System.out.print("Issue: ");
            String issue = sc.nextLine();

            String query = "INSERT INTO complaints(user_id,issue,status) VALUES(?,?, 'Pending')";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ps.setString(2, issue);

            ps.executeUpdate();

            System.out.println("Complaint Added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}