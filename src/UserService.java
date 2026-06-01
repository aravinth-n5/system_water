import java.sql.*;
import java.util.Scanner;

public class UserService {

    public void addUser() {
        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Address: ");
            String address = sc.nextLine();

            System.out.print("Phone: ");
            String phone = sc.nextLine();

            System.out.print("Type: ");
            String type = sc.nextLine();

            String query = "INSERT INTO users(name,address,phone,connection_type) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, address);
            ps.setString(3, phone);
            ps.setString(4, type);

            ps.executeUpdate();
            System.out.println("User Added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}