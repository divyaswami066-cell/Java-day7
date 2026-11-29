package StudentNameLinkedHashSet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashSet;

public class StudentNameDAO {
    public LinkedHashSet<String> retrieveStudentNames() throws SQLException {
        String sql = "SELECT student_name FROM students ORDER BY student_id";
        LinkedHashSet<String> names = new LinkedHashSet<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                names.add(results.getString("student_name").trim());
            }
        }
        return names;
    }

    public void insertStudent(int studentId, String studentName,
                              String department) throws SQLException {
        String sql = "INSERT INTO students "
                   + "(student_id, student_name, department) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            statement.setString(2, studentName);
            statement.setString(3, department);
            statement.executeUpdate();
        }
    }
}
