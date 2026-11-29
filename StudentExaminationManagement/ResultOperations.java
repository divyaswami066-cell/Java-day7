package StudentExaminationManagement;

import java.sql.SQLException;

public interface ResultOperations {
    void insertResult(StudentResult studentResult) throws SQLException;

    void retrieveMarksByStudentId(int studentId) throws SQLException;

    void updateMarks(int resultId, int marks) throws SQLException;

    void deleteResult(int resultId) throws SQLException;

    void displayStudentsAbove80() throws SQLException;

    void displayAverageMarks() throws SQLException;

    void displayHighestMarks() throws SQLException;
}
