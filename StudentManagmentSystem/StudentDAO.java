package StudentManagmentSystem;

import java.sql.*;

public class StudentDAO {
    public void insertStudent(Student s) throws SQLException {
        String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getDepartment());
            ps.setString(5, s.getEmail());

            ps.executeUpdate();
            System.out.println("Student inserted successfully!");
        }
    }

    public void displayAllStudents() throws SQLException {
        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- Student Details ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("studentId"));
                System.out.println("Name: " + rs.getString("studentName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("-----------------------");
            }
        }
    }
}
