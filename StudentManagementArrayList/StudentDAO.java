package StudentManagementArrayList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class StudentDAO {
    public ArrayList<Student> retrieveAllStudents() throws SQLException {
        String sql = "SELECT student_id, student_name, department, age, marks "
                   + "FROM students ORDER BY student_id";
        ArrayList<Student> students = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                students.add(new Student(
                        results.getInt("student_id"),
                        results.getString("student_name"),
                        results.getString("department"),
                        results.getInt("age"),
                        results.getDouble("marks")));
            }
        }
        return students;
    }

    public void insertStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students "
                   + "(student_id, student_name, department, age, marks) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, student.getStudentId());
            statement.setString(2, student.getStudentName());
            statement.setString(3, student.getDepartment());
            statement.setInt(4, student.getAge());
            statement.setDouble(5, student.getMarks());
            statement.executeUpdate();
        }
    }

    public boolean updateMarks(int studentId, double marks) throws SQLException {
        String sql = "UPDATE students SET marks = ? WHERE student_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, marks);
            statement.setInt(2, studentId);
            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            return statement.executeUpdate() > 0;
        }
    }
}
