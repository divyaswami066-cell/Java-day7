package StudentExaminationManagement;

public class StudentResult {
    private int resultId;
    private int studentId;
    private String studentName;
    private String subject;
    private int marks;
    private String result;

    public StudentResult(int resultId, int studentId, String studentName,
                         String subject, int marks) {
        setResultId(resultId);
        setStudentId(studentId);
        setStudentName(studentName);
        setSubject(subject);
        setMarks(marks);
    }

    public int getResultId() {
        return resultId;
    }

    public void setResultId(int resultId) {
        if (resultId <= 0) {
            throw new IllegalArgumentException("Result ID must be positive.");
        }
        this.resultId = resultId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = requireText(studentName, "Student name", 100);
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = requireText(subject, "Subject", 50);
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.result = resultForMarks(marks);
        this.marks = marks;
    }

    public String getResult() {
        return result;
    }

    public static String resultForMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        return marks >= 40 ? "Pass" : "Fail";
    }

    private String requireText(String value, String fieldName, int maxLength) {
        if (value == null || value.trim().isEmpty() || value.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " must contain 1 to "
                    + maxLength + " characters.");
        }
        return value.trim();
    }
}
