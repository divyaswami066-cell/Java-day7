package EmployeeSalaryManagement;

import java.sql.*;

public class EmployeeDAO {
    public void insertEmployee(Employee e) throws SQLException {
        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());
            ps.executeUpdate();
            System.out.println("Employee inserted successfully!");
        }
    }

    public void searchEmployee(int id) throws SQLException {
        String sql = "SELECT * FROM employees WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("employeeId"));
                    System.out.println("Name: " + rs.getString("employeeName"));
                    System.out.println("Designation: " + rs.getString("designation"));
                    System.out.println("Salary: " + rs.getDouble("salary"));
                    System.out.println("Department: " + rs.getString("department"));
                } else {
                    System.out.println("Employee not found!");
                }
            }
        }
    }

    public void updateSalary(int id, double newSalary)
            throws SQLException {
        String sql = "UPDATE employees SET salary = ? WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newSalary);
            ps.setInt(2, id);
            System.out.println(ps.executeUpdate() > 0
                    ? "Salary updated!" : "Employee not found!");
        }
    }

    public void updateSalary(int id, int percentage)
            throws SQLException {
        String sql = "UPDATE employees SET salary = salary * ? "
                   + "WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, 1 + percentage / 100.0);
            ps.setInt(2, id);
            System.out.println(ps.executeUpdate() > 0
                    ? "Salary increased by percentage!"
                    : "Employee not found!");
        }
    }
}