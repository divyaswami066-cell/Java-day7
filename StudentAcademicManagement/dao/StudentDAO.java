package StudentAcademicManagement.dao;

import StudentAcademicManagement.model.Student;
import StudentAcademicManagement.model.StudentMarks;
import StudentAcademicManagement.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class StudentDAO {
    public ArrayList<Student> retrieveAllStudents() throws SQLException {
        String sql = "SELECT student_id, student_name, department, age "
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
                        results.getInt("age")));
            }
        }
        return students;
    }

    public ArrayList<StudentMarks> retrieveAllMarks() throws SQLException {
        String sql = "SELECT mark_id, student_id, subject, marks FROM marks "
                   + "ORDER BY mark_id";
        ArrayList<StudentMarks> marks = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                marks.add(new StudentMarks(
                        results.getInt("mark_id"),
                        results.getInt("student_id"),
                        results.getString("subject"),
                        results.getInt("marks")));
            }
        }
        return marks;
    }

    public void insertStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students "
                   + "(student_id, student_name, department, age) "
                   + "VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, student.getStudentId());
            statement.setString(2, student.getStudentName());
            statement.setString(3, student.getDepartment());
            statement.setInt(4, student.getAge());
            statement.executeUpdate();
        }
    }

    public void insertMark(StudentMarks studentMarks) throws SQLException {
        String sql = "INSERT INTO marks "
                   + "(mark_id, student_id, subject, marks) VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentMarks.getMarkId());
            statement.setInt(2, studentMarks.getStudentId());
            statement.setString(3, studentMarks.getSubject());
            statement.setInt(4, studentMarks.getMarks());
            statement.executeUpdate();
        }
    }

    public boolean updateMarks(int markId, int marks) throws SQLException {
        StudentMarks.validateMarks(marks);
        String sql = "UPDATE marks SET marks = ? WHERE mark_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, marks);
            statement.setInt(2, markId);
            if (statement.executeUpdate() == 0 && !markExists(connection, markId)) {
                return false;
            }
            return true;
        }
    }

    public boolean deleteMark(int markId) throws SQLException {
        String sql = "DELETE FROM marks WHERE mark_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, markId);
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

    private boolean markExists(Connection connection, int markId)
            throws SQLException {
        String sql = "SELECT 1 FROM marks WHERE mark_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, markId);
            try (ResultSet results = statement.executeQuery()) {
                return results.next();
            }
        }
    }
}
