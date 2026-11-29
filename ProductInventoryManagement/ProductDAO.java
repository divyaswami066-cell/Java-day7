package ProductInventoryManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO implements ProductOperations {
    @Override
    public void addProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products "
                   + "(productId, productName, category, price, stockQuantity) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            setProductValues(statement, product);
            statement.executeUpdate();
            System.out.println("Product added successfully.");
        }
    }

    @Override
    public void viewProducts() throws SQLException {
        String sql = "SELECT productId, productName, category, price, "
                   + "stockQuantity FROM products ORDER BY productId";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            boolean found = false;
            while (results.next()) {
                found = true;
                printProduct(results);
            }
            if (!found) {
                System.out.println("No products found.");
            }
        }
    }

    @Override
    public void searchProduct(int productId) throws SQLException {
        String sql = "SELECT productId, productName, category, price, "
                   + "stockQuantity FROM products WHERE productId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, productId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    printProduct(results);
                } else {
                    System.out.println("Product not found.");
                }
            }
        }
    }

    @Override
    public void updateProduct(Product product) throws SQLException {
        String sql = "UPDATE products SET productName = ?, category = ?, "
                   + "price = ?, stockQuantity = ? WHERE productId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, product.getProductName());
            statement.setString(2, product.getCategory());
            statement.setDouble(3, product.getPrice());
            statement.setInt(4, product.getStockQuantity());
            statement.setInt(5, product.getProductId());
            System.out.println(statement.executeUpdate() > 0
                    ? "Product updated successfully." : "Product not found.");
        }
    }

    @Override
    public void deleteProduct(int productId) throws SQLException {
        String sql = "DELETE FROM products WHERE productId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, productId);
            System.out.println(statement.executeUpdate() > 0
                    ? "Product deleted successfully." : "Product not found.");
        }
    }

    @Override
    public void displayLowStockProducts(int threshold) throws SQLException {
        if (threshold < 0) {
            throw new IllegalArgumentException("Stock threshold cannot be negative.");
        }
        String sql = "SELECT productId, productName, category, price, "
                   + "stockQuantity FROM products WHERE stockQuantity <= ? "
                   + "ORDER BY stockQuantity, productId";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, threshold);
            try (ResultSet results = statement.executeQuery()) {
                boolean found = false;
                while (results.next()) {
                    found = true;
                    printProduct(results);
                }
                if (!found) {
                    System.out.println("No products are at or below the low-stock "
                            + "threshold of " + threshold + ".");
                }
            }
        }
    }

    private void setProductValues(PreparedStatement statement, Product product)
            throws SQLException {
        statement.setInt(1, product.getProductId());
        statement.setString(2, product.getProductName());
        statement.setString(3, product.getCategory());
        statement.setDouble(4, product.getPrice());
        statement.setInt(5, product.getStockQuantity());
    }

    private void printProduct(ResultSet results) throws SQLException {
        System.out.printf("%d | %s | %s | %.2f | %d%n",
                results.getInt("productId"),
                results.getString("productName"),
                results.getString("category"),
                results.getDouble("price"),
                results.getInt("stockQuantity"));
    }
}
