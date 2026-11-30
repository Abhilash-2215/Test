import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3030/company_db";
        String username = "root";
        String password = "123457689121@Abhi-";

        return DriverManager.getConnection(url, username, password);
    }
}

public class EmployeeManagement {

    static Scanner sc = new Scanner(System.in);

    static void addEmployee() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.println("Enter Employee ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Employee Name:");
            String name = sc.nextLine();

            System.out.println("Enter Designation:");
            String designation = sc.nextLine();

            System.out.println("Enter Department:");
            String department = sc.nextLine();

            System.out.println("Enter Salary:");
            double salary = sc.nextDouble();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, designation);
            ps.setString(4, department);
            ps.setDouble(5, salary);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Added Successfully");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void displayEmployees() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM employees";

            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("\nEmployee Records");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("employee_id") + " " +
                    rs.getString("employee_name") + " " +
                    rs.getString("designation") + " " +
                    rs.getString("department") + " " +
                    rs.getDouble("salary")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void updateEmployee() {
        try (Connection con = DBConnection.getConnection()) {
            String query =
                "UPDATE employees SET salary = ? WHERE employee_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.println("Enter Employee ID:");
            int id = sc.nextInt();

            System.out.println("Enter New Salary:");
            double salary = sc.nextDouble();

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Salary Updated Successfully");
            } else {
                System.out.println("Employee Not Found");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void deleteEmployee() {
        try (Connection con = DBConnection.getConnection()) {
            String query =
                "DELETE FROM employees WHERE employee_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.println("Enter Employee ID:");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Deleted Successfully");
            } else {
                System.out.println("Employee Not Found");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();
            System.out.println("Successfully Connected");
            con.close();
        } catch (SQLException e) {
            System.out.println("Database Connection Failed");
            System.out.println(e.getMessage());
            return;
        }

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.println("Enter Your Choice:");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;

                case 2:
                    displayEmployees();
                    break;

                case 3:
                    updateEmployee();
                    break;

                case 4:
                    deleteEmployee();
                    break;

                case 5:
                    System.out.println("Exiting Application");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}