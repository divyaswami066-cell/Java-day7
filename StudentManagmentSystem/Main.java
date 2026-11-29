package StudentManagmentSystem;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        Student s1 = new Student(101, "Divya", 20,
                                 "Data Science", "divya@gmail.com");
        Student s2 = new Student(102, "Rahul", 21,
                                 "Computer Science", "rahul@gmail.com");

        try {
            dao.insertStudent(s1);
            dao.insertStudent(s2);
            dao.displayAllStudents();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
