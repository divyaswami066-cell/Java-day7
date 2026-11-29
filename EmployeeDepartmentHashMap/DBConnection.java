package EmployeeDepartmentHashMap;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;

public class DBConnection {
    private static final Map<String, String> ENVIRONMENT = System.getenv();
    private static final String URL = ENVIRONMENT.getOrDefault(
            "EMPLOYEE_HASHMAP_DB_URL",
            "jdbc:mysql://localhost:3306/employee_hashmap_db");
    private static final String USER = ENVIRONMENT.getOrDefault(
            "EMPLOYEE_HASHMAP_DB_USER", "root");
    private static final String PASSWORD = ENVIRONMENT.getOrDefault(
            "EMPLOYEE_HASHMAP_DB_PASSWORD", "MSQL123");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
