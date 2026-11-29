package StudentManagementArrayList;

public class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int age;
    private double marks;

    public Student(int studentId, String studentName, String department,
                   int age, double marks) {
        setStudentId(studentId);
        setStudentName(studentName);
        setDepartment(department);
        setAge(age);
        setMarks(marks);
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = requireText(department, "Department", 50);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive.");
        }
        this.age = age;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        validateMarks(marks);
        this.marks = marks;
    }

    public static void validateMarks(double marks) {
        if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100.");
        }
    }

    public void displayDetails() {
        System.out.printf("%d | %s | %s | age: %d | marks: %.2f%n",
                studentId, studentName, department, age, marks);
    }

    private String requireText(String value, String fieldName, int maxLength) {
        if (value == null || value.trim().isEmpty() || value.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " must contain 1 to "
                    + maxLength + " characters.");
        }
        return value.trim();
    }
}
