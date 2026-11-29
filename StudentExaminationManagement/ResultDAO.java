package StudentExaminationManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResultDAO implements ResultOperations {
    @Override
    public void insertResult(StudentResult studentResult) throws SQLException {
        String sql = "INSERT INTO exam_results "
                   + "(resultId, studentId, studentName, subject, marks, result) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentResult.getResultId());
            statement.setInt(2, studentResult.getStudentId());
            statement.setString(3, studentResult.getStudentName());
            statement.setString(4, studentResult.getSubject());
            statement.setInt(5, studentResult.getMarks());
            statement.setString(6, studentResult.getResult());
            statement.executeUpdate();
            System.out.println("Examination result inserted successfully.");
        }
    }

    @Override
    public void retrieveMarksByStudentId(int studentId) throws SQLException {
        String sql = "SELECT resultId, studentId, studentName, subject, marks, "
                   + "result FROM exam_results WHERE studentId = ? "
                   + "ORDER BY subject, resultId";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet results = statement.executeQuery()) {
                displayResults(results, "No examination results found for student "
                        + studentId + ".");
            }
        }
    }

    @Override
    public void updateMarks(int resultId, int marks) throws SQLException {
        String result = StudentResult.resultForMarks(marks);
        String sql = "UPDATE exam_results SET marks = ?, result = ? "
                   + "WHERE resultId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, marks);
            statement.setString(2, result);
            statement.setInt(3, resultId);
            System.out.println(statement.executeUpdate() > 0
                    ? "Marks updated successfully." : "Result not found.");
        }
    }

    @Override
    public void deleteResult(int resultId) throws SQLException {
        String sql = "DELETE FROM exam_results WHERE resultId = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, resultId);
            System.out.println(statement.executeUpdate() > 0
                    ? "Result deleted successfully." : "Result not found.");
        }
    }

    @Override
    public void displayStudentsAbove80() throws SQLException {
        String sql = "SELECT resultId, studentId, studentName, subject, marks, "
                   + "result FROM exam_results WHERE marks > 80 "
                   + "ORDER BY marks DESC, studentName";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            displayResults(results, "No students scored above 80.");
        }
    }

    @Override
    public void displayAverageMarks() throws SQLException {
        String sql = "SELECT AVG(marks) AS averageMarks, COUNT(*) AS resultCount "
                   + "FROM exam_results";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            if (results.next() && results.getLong("resultCount") > 0) {
                System.out.printf("Average marks: %.2f%n",
                        results.getDouble("averageMarks"));
            } else {
                System.out.println("No marks available to calculate an average.");
            }
        }
    }

    @Override
    public void displayHighestMarks() throws SQLException {
        String sql = "SELECT MAX(marks) AS highestMarks, COUNT(*) AS resultCount "
                   + "FROM exam_results";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            if (results.next() && results.getLong("resultCount") > 0) {
                System.out.println("Highest marks: "
                        + results.getInt("highestMarks"));
            } else {
                System.out.println("No marks available.");
            }
        }
    }

    private void displayResults(ResultSet results, String emptyMessage)
            throws SQLException {
        boolean found = false;
        while (results.next()) {
            found = true;
            printResult(results);
        }
        if (!found) {
            System.out.println(emptyMessage);
        }
    }

    private void printResult(ResultSet results) throws SQLException {
        System.out.printf("%d | student %d | %s | %s | marks: %d | %s%n",
                results.getInt("resultId"),
                results.getInt("studentId"),
                results.getString("studentName"),
                results.getString("subject"),
                results.getInt("marks"),
                results.getString("result"));
    }
}
