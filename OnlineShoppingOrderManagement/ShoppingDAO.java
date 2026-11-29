package OnlineShoppingOrderManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class ShoppingDAO {
    public void insertCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers (customerId, customerName, email) "
                   + "VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customer.getCustomerId());
            statement.setString(2, customer.getCustomerName());
            statement.setString(3, customer.getEmail());
            statement.executeUpdate();
            System.out.println("Customer inserted successfully.");
        }
    }

    public void insertProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products (productId, productName, price) "
                   + "VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, product.getProductId());
            statement.setString(2, product.getProductName());
            statement.setDouble(3, product.getPrice());
            statement.executeUpdate();
            System.out.println("Product inserted successfully.");
        }
    }

    public Optional<Customer> findCustomerById(int customerId)
            throws SQLException {
        String sql = "SELECT customerId, customerName, email FROM customers "
                   + "WHERE customerId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customerId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    return Optional.of(new Customer(
                            results.getInt("customerId"),
                            results.getString("customerName"),
                            results.getString("email")));
                }
                return Optional.empty();
            }
        }
    }

    public Optional<Product> findProductById(int productId)
            throws SQLException {
        String sql = "SELECT productId, productName, price FROM products "
                   + "WHERE productId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, productId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    return Optional.of(new Product(
                            results.getInt("productId"),
                            results.getString("productName"),
                            results.getDouble("price")));
                }
                return Optional.empty();
            }
        }
    }

    public void createOrder(Order order) throws SQLException {
        String sql = "INSERT INTO `orders` "
                   + "(orderId, customerId, productId, quantity, totalAmount) "
                   + "SELECT ?, c.customerId, p.productId, ?, ? * p.price "
                   + "FROM customers c CROSS JOIN products p "
                   + "WHERE c.customerId = ? AND p.productId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, order.getOrderId());
            statement.setInt(2, order.getQuantity());
            statement.setInt(3, order.getQuantity());
            statement.setInt(4, order.getCustomer().getCustomerId());
            statement.setInt(5, order.getProduct().getProductId());
            System.out.println(statement.executeUpdate() > 0
                    ? "Order created successfully."
                    : "Order not created: customer or product was not found.");
        }
    }

    public void displayOrderDetails() throws SQLException {
        String sql = "SELECT c.customerName, p.productName, o.quantity, "
                   + "o.totalAmount FROM `orders` o "
                   + "JOIN customers c ON o.customerId = c.customerId "
                   + "JOIN products p ON o.productId = p.productId "
                   + "ORDER BY o.orderId";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            boolean found = false;
            while (results.next()) {
                found = true;
                System.out.printf("%s | %s | quantity: %d | total: %.2f%n",
                        results.getString("customerName"),
                        results.getString("productName"),
                        results.getInt("quantity"),
                        results.getDouble("totalAmount"));
            }
            if (!found) {
                System.out.println("No orders found.");
            }
        }
    }
}
