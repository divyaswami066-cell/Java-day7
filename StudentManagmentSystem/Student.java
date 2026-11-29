package StudentManagmentSystem;

public class Student {
    private int studentId;
    private String studentName;
    private int age;
    private String department;
    private String email;

    public Student(int studentId, String studentName, int age,
                   String department, String email) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.department = department;
        this.email = email;
    }

    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public int getAge() { return age; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setAge(int age) { this.age = age; }
    public void setDepartment(String department) {
        this.department = department;
    }
    public void setEmail(String email) { this.email = email; }
}
