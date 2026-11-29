package StudentManagementArrayList;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

public class StudentManager {
    private final StudentDAO studentDAO;
    private final ArrayList<Student> students = new ArrayList<>();

    public StudentManager(StudentDAO studentDAO) {
        if (studentDAO == null) {
            throw new IllegalArgumentException("Student DAO is required.");
        }
        this.studentDAO = studentDAO;
    }

    public void loadStudents() throws SQLException {
        ArrayList<Student> loadedStudents = studentDAO.retrieveAllStudents();
        students.clear();
        students.addAll(loadedStudents);
    }

    public ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public Optional<Student> searchStudent(int studentId) {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    public ArrayList<Student> getStudentsByDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department is required.");
        }
        ArrayList<Student> matchingStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.getDepartment().equalsIgnoreCase(department.trim())) {
                matchingStudents.add(student);
            }
        }
        return matchingStudents;
    }

    public void addStudent(Student student) throws SQLException {
        studentDAO.insertStudent(student);
        students.add(student);
    }

    public boolean updateMarks(int studentId, double marks) throws SQLException {
        Student.validateMarks(marks);
        Optional<Student> matchingStudent = searchStudent(studentId);
        if (!matchingStudent.isPresent()) {
            return false;
        }
        if (!studentDAO.updateMarks(studentId, marks)) {
            return false;
        }
        matchingStudent.get().setMarks(marks);
        return true;
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        Optional<Student> matchingStudent = searchStudent(studentId);
        if (!matchingStudent.isPresent() || !studentDAO.deleteStudent(studentId)) {
            return false;
        }
        students.remove(matchingStudent.get());
        return true;
    }

    public int getStudentCount() {
        return students.size();
    }
}
