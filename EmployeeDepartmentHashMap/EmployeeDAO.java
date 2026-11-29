package EmployeeDepartmentHashMap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

public class EmployeeDAO {
    public HashMap<Integer, Employee> retrieveAllEmployees()
            throws SQLException {
        String sql = "SELECT employee_id, employee_name, department, salary "
                   + "FROM employees";
        HashMap<Integer, Employee> employees = new HashMap<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Employee employee = new Employee(
                        results.getInt("employee_id"),
                        results.getString("employee_name"),
                        results.getString("department"),
                        results.getDouble("salary"));
                employees.put(employee.getEmployeeId(), employee);
            }
        }
        return employees;
    }

    public void insertEmployee(Employee employee) throws SQLException {
        String sql = "INSERT INTO employees "
                   + "(employee_id, employee_name, department, salary) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employee.getEmployeeId());
            statement.setString(2, employee.getEmployeeName());
            statement.setString(3, employee.getDepartment());
            statement.setDouble(4, employee.getSalary());
            statement.executeUpdate();
        }
    }

    public boolean updateSalary(int employeeId, double salary)
            throws SQLException {
        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, salary);
            statement.setInt(2, employeeId);
            return statement.executeUpdate() > 0;
        }
    }
}
