package EmployeeSalaryManagement;

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();

        Employee e1 = new Employee(101, "Divya", "Analyst",
                                   50000, "Data Science");
        Employee e2 = new Employee(102, "Rahul", "Developer",
                                   40000, "IT");

        try {
            dao.insertEmployee(e1);
            dao.insertEmployee(e2);

            System.out.println("\nSearching employee 101:");
            dao.searchEmployee(101);

            // Overloaded method 1: set a fixed salary
            dao.updateSalary(101, 55000.0);

            // Overloaded method 2: increase salary by 20%
            dao.updateSalary(102, 20);

            System.out.println("\nUpdated employee details:");

            String sql = "SELECT * FROM employees";

            try (Connection con = DBConnection.getConnection();
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("employeeId") + " | "
                        + rs.getString("employeeName") + " | "
                        + rs.getString("designation") + " | "
                        + rs.getDouble("salary") + " | "
                        + rs.getString("department"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}