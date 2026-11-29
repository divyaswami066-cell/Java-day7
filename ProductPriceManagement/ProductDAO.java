package ProductPriceManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductDAO {
    public ArrayList<Product> retrieveAllProducts() throws SQLException {
        String sql = "SELECT product_id, product_name, price, stock_quantity "
                   + "FROM products ORDER BY product_id";
        ArrayList<Product> products = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                products.add(new Product(
                        results.getInt("product_id"),
                        results.getString("product_name"),
                        results.getDouble("price"),
                        results.getInt("stock_quantity")));
            }
        }
        return products;
    }

    public boolean updatePrice(int productId, double price) throws SQLException {
        String sql = "UPDATE products SET price = ? WHERE product_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, price);
            statement.setInt(2, productId);
            if (statement.executeUpdate() > 0) {
                return true;
            }
            try (PreparedStatement lookup = connection.prepareStatement(
                    "SELECT 1 FROM products WHERE product_id = ?")) {
                lookup.setInt(1, productId);
                try (ResultSet results = lookup.executeQuery()) {
                    return results.next();
                }
            }
        }
    }
}
