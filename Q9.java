import java.sql.*;
import java.util.*;

public class Q9 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3030/college_db";
        String username = "root";
        String password = "123457689121@Abhi-";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Successfully Connected");

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter ID:");
            int id = sc.nextInt();

            System.out.println("Enter Student Name:");
            String name = sc.next();

            System.out.println("Enter Age:");
            int age = sc.nextInt();

            System.out.println("Enter Department:");
            String dept = sc.next();

            System.out.println("Enter Marks:");
            double marks = sc.nextDouble();

            String query = "insert into students values(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, dept);
            ps.setDouble(5, marks);

            ps.executeUpdate();
            ps.close();

            PreparedStatement ps1 = con.prepareStatement("select * from students");

            ResultSet rs = ps1.executeQuery();

            System.out.println("\nStudent Records");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("student_id") + " " +
                        rs.getString("student_name") + " " +
                        rs.getInt("age") + " " +
                        rs.getString("department") + " " +
                        rs.getDouble("marks"));
            }

            rs.close();
            ps1.close();

            System.out.println("\nEnter Student ID to Update Marks:");
            int id1 = sc.nextInt();

            System.out.println("Enter New Marks:");
            double marks1 = sc.nextDouble();

            PreparedStatement ps2 = con.prepareStatement(
                    "update students set marks=? where student_id=?");

            ps2.setDouble(1, marks1);
            ps2.setInt(2, id1);

            ps2.executeUpdate();
            ps2.close();

            System.out.println("\nEnter Student ID to Delete:");
            int delid = sc.nextInt();

            PreparedStatement ps3 = con.prepareStatement(
                    "delete from students where student_id=?");

            ps3.setInt(1, delid);

            ps3.executeUpdate();
            ps3.close();

            con.close();
            sc.close();

            System.out.println("Operations Completed Successfully");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
