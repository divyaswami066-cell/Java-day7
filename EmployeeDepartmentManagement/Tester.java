package EmployeeDepartmentManagement;

public class Tester extends Employee {
    private static final double BONUS_RATE = 0.08;

    public Tester(int employeeId, String employeeName, double salary,
                  Department department) {
        super(employeeId, employeeName, salary, department);
    }

    @Override
    public String getJobTitle() {
        return "Tester";
    }

    @Override
    public double calculateBonus() {
        return getSalary() * BONUS_RATE;
    }
}
