package EmployeeDepartmentManagement;

public class Developer extends Employee {
    private static final double BONUS_RATE = 0.10;

    public Developer(int employeeId, String employeeName, double salary,
                     Department department) {
        super(employeeId, employeeName, salary, department);
    }

    @Override
    public String getJobTitle() {
        return "Developer";
    }

    @Override
    public double calculateBonus() {
        return getSalary() * BONUS_RATE;
    }
}
