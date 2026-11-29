package UniqueProductCategoryManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductDAO {
    public ArrayList<Product> retrieveAllProducts() throws SQLException {
        String sql = "SELECT product_id, product_name, category, price "
                   + "FROM products ORDER BY product_id";
        ArrayList<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                products.add(new Product(
                        results.getInt("product_id"),
                        results.getString("product_name"),
                        results.getString("category"),
                        results.getDouble("price")));
            }
        }
        return products;
    }

    public void insertProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products "
                   + "(product_id, product_name, category, price) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, product.getProductId());
            statement.setString(2, product.getProductName());
            statement.setString(3, product.getCategory());
            statement.setDouble(4, product.getPrice());
            statement.executeUpdate();
        }
    }
}
