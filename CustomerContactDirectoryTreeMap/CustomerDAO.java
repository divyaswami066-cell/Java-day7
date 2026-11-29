package CustomerContactDirectoryTreeMap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.TreeMap;

public class CustomerDAO {
    public TreeMap<Integer, Customer> retrieveAllCustomers()
            throws SQLException {
        String sql = "SELECT customer_id, customer_name, phone_number, city "
                   + "FROM customers";
        TreeMap<Integer, Customer> customers = new TreeMap<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Customer customer = new Customer(
                        results.getInt("customer_id"),
                        results.getString("customer_name"),
                        results.getString("phone_number"),
                        results.getString("city"));
                customers.put(customer.getCustomerId(), customer);
            }
        }
        return customers;
    }

    public void insertCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers "
                   + "(customer_id, customer_name, phone_number, city) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customer.getCustomerId());
            statement.setString(2, customer.getCustomerName());
            statement.setString(3, customer.getPhoneNumber());
            statement.setString(4, customer.getCity());
            statement.executeUpdate();
        }
    }

    public boolean updatePhoneNumber(int customerId, String phoneNumber)
            throws SQLException {
        String sql = "UPDATE customers SET phone_number = ? "
                   + "WHERE customer_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, phoneNumber);
            statement.setInt(2, customerId);
            if (statement.executeUpdate() > 0) {
                return true;
            }
            try (PreparedStatement lookup = connection.prepareStatement(
                    "SELECT 1 FROM customers WHERE customer_id = ?")) {
                lookup.setInt(1, customerId);
                try (ResultSet results = lookup.executeQuery()) {
                    return results.next();
                }
            }
        }
    }
}
