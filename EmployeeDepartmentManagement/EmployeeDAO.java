package EmployeeDepartmentManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class EmployeeDAO {
    public void insertDepartment(Department department) throws SQLException {
        String sql = "INSERT INTO departments (departmentId, departmentName) "
                   + "VALUES (?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, department.getDepartmentId());
            statement.setString(2, department.getDepartmentName());
            statement.executeUpdate();
            System.out.println("Department inserted successfully.");
        }
    }

    public Optional<Department> findDepartmentById(int departmentId)
            throws SQLException {
        String sql = "SELECT departmentId, departmentName FROM departments "
                   + "WHERE departmentId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, departmentId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    return Optional.of(new Department(
                            results.getInt("departmentId"),
                            results.getString("departmentName")));
                }
                return Optional.empty();
            }
        }
    }

    public void insertEmployee(Employee employee) throws SQLException {
        String sql = "INSERT INTO employees "
                   + "(employeeId, employeeName, jobTitle, salary, departmentId) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employee.getEmployeeId());
            statement.setString(2, employee.getEmployeeName());
            statement.setString(3, employee.getJobTitle());
            statement.setDouble(4, employee.getSalary());
            statement.setInt(5, employee.getDepartment().getDepartmentId());
            statement.executeUpdate();
            System.out.println("Employee inserted successfully.");
        }
    }

    public void displayEmployeesByDepartment() throws SQLException {
        String sql = employeeDepartmentQuery()
                   + " ORDER BY d.departmentName, e.employeeName";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            boolean found = false;
            String currentDepartment = null;
            while (results.next()) {
                found = true;
                String departmentName = results.getString("departmentName");
                if (!departmentName.equals(currentDepartment)) {
                    currentDepartment = departmentName;
                    System.out.println("\nDepartment: " + currentDepartment);
                }
                createEmployee(results).displayDetails();
            }
            if (!found) {
                System.out.println("No employees found.");
            }
        }
    }

    public void searchEmployee(int employeeId) throws SQLException {
        String sql = employeeDepartmentQuery() + " WHERE e.employeeId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employeeId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    createEmployee(results).displayDetails();
                } else {
                    System.out.println("Employee not found.");
                }
            }
        }
    }

    public void displayEmployeeNamesWithDepartments() throws SQLException {
        String sql = "SELECT e.employeeName, d.departmentName "
                   + "FROM employees e JOIN departments d "
                   + "ON e.departmentId = d.departmentId "
                   + "ORDER BY d.departmentName, e.employeeName";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            boolean found = false;
            while (results.next()) {
                found = true;
                System.out.printf("%s | %s%n",
                        results.getString("employeeName"),
                        results.getString("departmentName"));
            }
            if (!found) {
                System.out.println("No employees found.");
            }
        }
    }

    public void displayEmployeeBonuses() throws SQLException {
        String sql = employeeDepartmentQuery()
                   + " ORDER BY e.employeeId";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            boolean found = false;
            while (results.next()) {
                found = true;
                Employee employee = createEmployee(results);
                System.out.printf("%s (%s): bonus %.2f%n",
                        employee.getEmployeeName(), employee.getJobTitle(),
                        employee.calculateBonus());
            }
            if (!found) {
                System.out.println("No employees found.");
            }
        }
    }

    private String employeeDepartmentQuery() {
        return "SELECT e.employeeId, e.employeeName, e.jobTitle, e.salary, "
             + "d.departmentId, d.departmentName FROM employees e "
             + "JOIN departments d ON e.departmentId = d.departmentId";
    }

    private Employee createEmployee(ResultSet results) throws SQLException {
        Department department = new Department(
                results.getInt("departmentId"),
                results.getString("departmentName"));
        int employeeId = results.getInt("employeeId");
        String employeeName = results.getString("employeeName");
        double salary = results.getDouble("salary");
        String jobTitle = results.getString("jobTitle");

        switch (jobTitle) {
            case "Developer":
                return new Developer(employeeId, employeeName, salary, department);
            case "Tester":
                return new Tester(employeeId, employeeName, salary, department);
            case "Manager":
                return new Manager(employeeId, employeeName, salary, department);
            default:
                throw new SQLException("Unsupported employee job title: "
                        + jobTitle);
        }
    }
}
