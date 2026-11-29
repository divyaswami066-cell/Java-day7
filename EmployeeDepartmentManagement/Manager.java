package EmployeeDepartmentManagement;

public class Manager extends Employee {
    private static final double BONUS_RATE = 0.15;

    public Manager(int employeeId, String employeeName, double salary,
                   Department department) {
        super(employeeId, employeeName, salary, department);
    }

    @Override
    public String getJobTitle() {
        return "Manager";
    }

    @Override
    public double calculateBonus() {
        return getSalary() * BONUS_RATE;
    }
}
