package StudentAcademicManagement.model;

public class Student {
    private final int studentId;
    private final String studentName;
    private final String department;
    private final int age;

    public Student(int studentId, String studentName, String department,
            int age) {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be positive.");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive.");
        }
        this.studentId = studentId;
        this.studentName = requireText(studentName, "Student name", 100);
        this.department = requireText(department, "Department", 50);
        this.age = age;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public void displayDetails() {
        System.out.printf("%d | %s | %s | age: %d%n",
                studentId, studentName, department, age);
    }

    private String requireText(String value, String fieldName, int maxLength) {
        if (value == null || value.trim().isEmpty()
                || value.trim().length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " must contain 1 to "
                    + maxLength + " characters.");
        }
        return value.trim();
    }
}
