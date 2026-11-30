import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3030/store_db";
        String username = "root";
        String password = "123457689121@Abhi-";

        return DriverManager.getConnection(url, username, password);
    }
}

public class ProductManagement {

    static Scanner sc = new Scanner(System.in);

    static void addProduct() {
        try (Connection con = DBConnection.getConnection()) {

            String query = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.println("Enter Product ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Product Name:");
            String name = sc.nextLine();

            System.out.println("Enter Category:");
            String category = sc.nextLine();

            System.out.println("Enter Price:");
            double price = sc.nextDouble();

            System.out.println("Enter Stock Quantity:");
            int quantity = sc.nextInt();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, quantity);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Added Successfully");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void displayProducts() {
        try (Connection con = DBConnection.getConnection()) {

            String query = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nProduct Records");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("product_id") + " " +
                    rs.getString("product_name") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("stock_quantity")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void updateProduct() {
        try (Connection con = DBConnection.getConnection()) {

            String query =
                "UPDATE products SET price = ? WHERE product_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.println("Enter Product ID:");
            int id = sc.nextInt();

            System.out.println("Enter New Price:");
            double price = sc.nextDouble();

            ps.setDouble(1, price);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Price Updated Successfully");
            } else {
                System.out.println("Product Not Found");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void deleteProduct() {
        try (Connection con = DBConnection.getConnection()) {

            String query =
                "DELETE FROM products WHERE product_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            System.out.println("Enter Product ID:");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Deleted Successfully");
            } else {
                System.out.println("Product Not Found");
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
            System.out.println("\n===== PRODUCT INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.println("Enter Your Choice:");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    updateProduct();
                    break;

                case 4:
                    deleteProduct();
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