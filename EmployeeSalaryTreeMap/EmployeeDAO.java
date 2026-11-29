package EmployeeSalaryTreeMap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.TreeMap;

public class EmployeeDAO {
    public TreeMap<Integer, Double> retrieveEmployeeSalaries()
            throws SQLException {
        String sql = "SELECT employee_id, salary FROM employees";
        TreeMap<Integer, Double> salaries = new TreeMap<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                salaries.put(results.getInt("employee_id"),
                        results.getDouble("salary"));
            }
        }
        return salaries;
    }

    public boolean updateSalary(int employeeId, double salary)
            throws SQLException {
        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, salary);
            statement.setInt(2, employeeId);
            if (statement.executeUpdate() > 0) {
                return true;
            }
            try (PreparedStatement lookup = connection.prepareStatement(
                    "SELECT 1 FROM employees WHERE employee_id = ?")) {
                lookup.setInt(1, employeeId);
                try (ResultSet results = lookup.executeQuery()) {
                    return results.next();
                }
            }
        }
    }
}
