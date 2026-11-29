package StudentAcademicManagement;

import StudentAcademicManagement.dao.StudentDAO;
import StudentAcademicManagement.model.Student;
import StudentAcademicManagement.model.StudentMarks;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.TreeSet;

public class StudentAcademicManager {
    private final StudentDAO studentDAO;
    private final ArrayList<Student> students = new ArrayList<>();
    private final ArrayList<StudentMarks> markRecords = new ArrayList<>();
    private final HashSet<String> departments = new HashSet<>();
    private final HashMap<Integer, String> studentNames = new HashMap<>();
    private final TreeSet<Integer> uniqueMarks = new TreeSet<>();

    public StudentAcademicManager(StudentDAO studentDAO) {
        if (studentDAO == null) {
            throw new IllegalArgumentException("Student DAO is required.");
        }
        this.studentDAO = studentDAO;
    }

    public void loadData() throws SQLException {
        ArrayList<Student> loadedStudents = studentDAO.retrieveAllStudents();
        ArrayList<StudentMarks> loadedMarks = studentDAO.retrieveAllMarks();
        students.clear();
        students.addAll(loadedStudents);
        markRecords.clear();
        markRecords.addAll(loadedMarks);
        rebuildCollections();
    }

    public ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public HashSet<String> getDepartments() {
        return new HashSet<>(departments);
    }

    public HashMap<Integer, String> getStudentNames() {
        return new HashMap<>(studentNames);
    }

    public TreeSet<Integer> getUniqueMarks() {
        return new TreeSet<>(uniqueMarks);
    }

    public Optional<Student> searchStudent(int studentId) {
        if (!studentNames.containsKey(studentId)) {
            return Optional.empty();
        }
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    public void addStudent(Student student) throws SQLException {
        studentDAO.insertStudent(student);
        students.add(student);
        studentNames.put(student.getStudentId(), student.getStudentName());
        departments.add(student.getDepartment());
    }

    public void addMark(StudentMarks studentMarks) throws SQLException {
        if (!studentNames.containsKey(studentMarks.getStudentId())) {
            throw new IllegalArgumentException(
                    "Add or load the student before adding marks.");
        }
        studentDAO.insertMark(studentMarks);
        markRecords.add(studentMarks);
        uniqueMarks.add(studentMarks.getMarks());
    }

    public boolean updateMarks(int markId, int updatedMarks)
            throws SQLException {
        StudentMarks.validateMarks(updatedMarks);
        int recordIndex = findMarkIndex(markId);
        if (recordIndex == -1 || !studentDAO.updateMarks(markId, updatedMarks)) {
            return false;
        }
        markRecords.set(recordIndex,
                markRecords.get(recordIndex).withMarks(updatedMarks));
        rebuildUniqueMarks();
        return true;
    }

    public boolean deleteMark(int markId) throws SQLException {
        int recordIndex = findMarkIndex(markId);
        if (recordIndex == -1 || !studentDAO.deleteMark(markId)) {
            return false;
        }
        markRecords.remove(recordIndex);
        rebuildUniqueMarks();
        return true;
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        Optional<Student> student = searchStudent(studentId);
        if (!student.isPresent() || !studentDAO.deleteStudent(studentId)) {
            return false;
        }
        students.remove(student.get());
        studentNames.remove(studentId);
        markRecords.removeIf(mark -> mark.getStudentId() == studentId);
        rebuildCollections();
        return true;
    }

    public ArrayList<StudentMarks> getMarksForStudent(int studentId) {
        ArrayList<StudentMarks> result = new ArrayList<>();
        for (StudentMarks mark : markRecords) {
            if (mark.getStudentId() == studentId) {
                result.add(mark);
            }
        }
        return result;
    }

    public ArrayList<StudentMarks> getMarksAbove(int threshold) {
        ArrayList<StudentMarks> result = new ArrayList<>();
        for (StudentMarks mark : markRecords) {
            if (mark.getMarks() > threshold) {
                result.add(mark);
            }
        }
        return result;
    }

    public OptionalDouble getAverageMarks() {
        return markRecords.stream()
                .mapToInt(StudentMarks::getMarks)
                .average();
    }

    public OptionalDouble getAverageMarksForStudent(int studentId) {
        return getMarksForStudent(studentId).stream()
                .mapToInt(StudentMarks::getMarks)
                .average();
    }

    private int findMarkIndex(int markId) {
        for (int i = 0; i < markRecords.size(); i++) {
            if (markRecords.get(i).getMarkId() == markId) {
                return i;
            }
        }
        return -1;
    }

    private void rebuildCollections() {
        departments.clear();
        studentNames.clear();
        for (Student student : students) {
            departments.add(student.getDepartment());
            studentNames.put(student.getStudentId(), student.getStudentName());
        }
        rebuildUniqueMarks();
    }

    private void rebuildUniqueMarks() {
        uniqueMarks.clear();
        for (StudentMarks mark : markRecords) {
            uniqueMarks.add(mark.getMarks());
        }
    }
}
