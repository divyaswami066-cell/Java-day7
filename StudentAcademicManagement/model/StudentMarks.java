package StudentAcademicManagement.model;

public class StudentMarks {
    private final int markId;
    private final int studentId;
    private final String subject;
    private final int marks;

    public StudentMarks(int markId, int studentId, String subject, int marks) {
        if (markId <= 0) {
            throw new IllegalArgumentException("Mark ID must be positive.");
        }
        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        this.markId = markId;
        this.studentId = studentId;
        this.subject = requireText(subject);
        validateMarks(marks);
        this.marks = marks;
    }

    public int getMarkId() {
        return markId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getSubject() {
        return subject;
    }

    public int getMarks() {
        return marks;
    }

    public StudentMarks withMarks(int updatedMarks) {
        return new StudentMarks(markId, studentId, subject, updatedMarks);
    }

    public static void validateMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100.");
        }
    }

    private String requireText(String value) {
        if (value == null || value.trim().isEmpty()
                || value.trim().length() > 50) {
            throw new IllegalArgumentException(
                    "Subject must contain 1 to 50 characters.");
        }
        return value.trim();
    }
}
