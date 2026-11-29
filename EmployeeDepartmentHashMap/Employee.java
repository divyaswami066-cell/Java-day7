package EmployeeDepartmentHashMap;

public class Employee {
    private int employeeId;
    private String employeeName;
    private String department;
    private double salary;

    public Employee(int employeeId, String employeeName, String department,
                    double salary) {
        setEmployeeId(employeeId);
        setEmployeeName(employeeName);
        setDepartment(department);
        setSalary(salary);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        if (employeeId <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive.");
        }
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = requireText(employeeName, "Employee name", 100);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = requireText(department, "Department", 50);
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException(
                    "Salary must be a non-negative number.");
        }
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.printf("%d | %s | %s | salary: %.2f%n",
                employeeId, employeeName, department, salary);
    }

    private String requireText(String value, String fieldName, int maxLength) {
        if (value == null || value.trim().isEmpty() || value.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " must contain 1 to "
                    + maxLength + " characters.");
        }
        return value.trim();
    }
}
