package OnlineShoppingOrderManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ShoppingDAO {
    public ArrayList<Order> retrieveAllOrders() throws SQLException {
        String sql = "SELECT order_id, customer_name, product_name, "
                   + "total_amount, order_status FROM `orders` "
                   + "ORDER BY order_id";
        ArrayList<Order> orders = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                orders.add(new Order(
                        results.getInt("order_id"),
                        results.getString("customer_name"),
                        results.getString("product_name"),
                        results.getDouble("total_amount"),
                        results.getString("order_status")));
            }
        }
        return orders;
    }

    public void insertOrder(Order order) throws SQLException {
        String sql = "INSERT INTO `orders` "
                   + "(order_id, customer_name, product_name, total_amount, "
                   + "order_status) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, order.getOrderId());
            statement.setString(2, order.getCustomerName());
            statement.setString(3, order.getProductName());
            statement.setDouble(4, order.getTotalAmount());
            statement.setString(5, order.getOrderStatus());
            statement.executeUpdate();
        }
    }

    public boolean updateOrderStatus(int orderId, String status)
            throws SQLException {
        String sql = "UPDATE `orders` SET order_status = ? WHERE order_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, status);
            statement.setInt(2, orderId);
            if (statement.executeUpdate() == 0
                    && !orderExists(connection, orderId)) {
                return false;
            }
            return true;
        }
    }

    public boolean deleteOrder(int orderId) throws SQLException {
        String sql = "DELETE FROM `orders` WHERE order_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, orderId);
            return statement.executeUpdate() > 0;
        }
    }

    private boolean orderExists(Connection connection, int orderId)
            throws SQLException {
        String sql = "SELECT 1 FROM `orders` WHERE order_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, orderId);
            try (ResultSet results = statement.executeQuery()) {
                return results.next();
            }
        }
    }
}
