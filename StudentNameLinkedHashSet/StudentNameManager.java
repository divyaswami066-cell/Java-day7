package StudentNameLinkedHashSet;

import java.sql.SQLException;
import java.util.LinkedHashSet;

public class StudentNameManager {
    private final StudentNameDAO studentNameDAO;
    private final LinkedHashSet<String> studentNames = new LinkedHashSet<>();

    public StudentNameManager(StudentNameDAO studentNameDAO) {
        if (studentNameDAO == null) {
            throw new IllegalArgumentException("Student name DAO is required.");
        }
        this.studentNameDAO = studentNameDAO;
    }

    public void loadStudentNames() throws SQLException {
        LinkedHashSet<String> loadedNames =
                studentNameDAO.retrieveStudentNames();
        studentNames.clear();
        studentNames.addAll(loadedNames);
    }

    public LinkedHashSet<String> getStudentNames() {
        return new LinkedHashSet<>(studentNames);
    }

    public boolean containsStudentName(String name) {
        return studentNames.contains(normalizeName(name));
    }

    public boolean addStudentName(String name) {
        return studentNames.add(normalizeName(name));
    }

    public boolean removeStudentName(String name) {
        return studentNames.remove(normalizeName(name));
    }

    public boolean insertStudent(int studentId, String studentName,
                                 String department) throws SQLException {
        validateStudent(studentId, studentName, department);
        studentNameDAO.insertStudent(studentId, studentName.trim(),
                department.trim());
        return studentNames.add(studentName.trim());
    }

    public int getUniqueNameCount() {
        return studentNames.size();
    }

    private void validateStudent(int studentId, String studentName,
                                 String department) {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        normalizeName(studentName);
        if (department == null || department.trim().isEmpty()
                || department.trim().length() > 50) {
            throw new IllegalArgumentException(
                    "Department must contain 1 to 50 characters.");
        }
    }

    private String normalizeName(String name) {
        if (name == null || name.trim().isEmpty() || name.trim().length() > 100) {
            throw new IllegalArgumentException(
                    "Student name must contain 1 to 100 characters.");
        }
        return name.trim();
    }
}
