package EmployeeDepartmentManagement;

public abstract class Employee {
    private int employeeId;
    private String employeeName;
    private double salary;
    private Department department;

    protected Employee(int employeeId, String employeeName, double salary,
                       Department department) {
        setEmployeeId(employeeId);
        setEmployeeName(employeeName);
        setSalary(salary);
        setDepartment(department);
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
        if (employeeName == null || employeeName.trim().isEmpty()
                || employeeName.length() > 100) {
            throw new IllegalArgumentException(
                    "Employee name must contain 1 to 100 characters.");
        }
        this.employeeName = employeeName.trim();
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

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department is required.");
        }
        this.department = department;
    }

    public abstract String getJobTitle();

    public abstract double calculateBonus();

    public void displayDetails() {
        System.out.printf("%d | %s | %s | %s | salary: %.2f | bonus: %.2f%n",
                employeeId, employeeName, getJobTitle(),
                department.getDepartmentName(), salary, calculateBonus());
    }
}
