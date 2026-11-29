import java.sql.*;

public class ProductDAO implements ProductOperations {

    // 1. Add Product - INSERT
    @Override
    public void addProduct(Product p) {

        String query = "INSERT INTO products VALUES(?,?,?,?,?)";

        try (Connection con = new DBConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStockQuantity());

            ps.executeUpdate();

            System.out.println("Product added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2. View All Products - SELECT
    @Override
    public void viewProducts() {

        String query = "SELECT * FROM products";

        try (Connection con = new DBConnection().getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {

                System.out.println(
                    rs.getInt("productId") + " | " +
                    rs.getString("productName") + " | " +
                    rs.getString("category") + " | " +
                    rs.getDouble("price") + " | " +
                    rs.getInt("stockQuantity")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 3. Search Product - SELECT
    @Override
    public void searchProduct(int id) {

        String query = "SELECT * FROM products WHERE productId=?";

        try (Connection con = new DBConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Product ID: " + rs.getInt("productId"));
                System.out.println("Product Name: " + rs.getString("productName"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock: " + rs.getInt("stockQuantity"));

            } else {
                System.out.println("Product not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 4. Update Product - UPDATE
    @Override
    public void updateProduct(int id, double price, int stock) {

        String query = "UPDATE products SET price=?, stockQuantity=? WHERE productId=?";

        try (Connection con = new DBConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, price);
            ps.setInt(2, stock);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Product not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 5. Delete Product - DELETE
    @Override
    public void deleteProduct(int id) {

        String query = "DELETE FROM products WHERE productId=?";

        try (Connection con = new DBConnection().getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product deleted successfully!");
            } else {
                System.out.println("Product not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 6. Display Low Stock Products
    @Override
    public void lowStockProducts() {

        String query = "SELECT * FROM products WHERE stockQuantity < 10";

        try (Connection con = new DBConnection().getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                    rs.getInt("productId") + " | " +
                    rs.getString("productName") + " | " +
                    rs.getString("category") + " | " +
                    rs.getDouble("price") + " | " +
                    rs.getInt("stockQuantity")
                );
            }

            if (!found) {
                System.out.println("No low-stock products available!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}