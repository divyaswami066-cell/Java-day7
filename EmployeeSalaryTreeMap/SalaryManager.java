package EmployeeSalaryTreeMap;

import java.sql.SQLException;
import java.util.TreeMap;

public class SalaryManager {
    private final EmployeeDAO employeeDAO;
    private final TreeMap<Integer, Double> salaries = new TreeMap<>();

    public SalaryManager(EmployeeDAO employeeDAO) {
        if (employeeDAO == null) {
            throw new IllegalArgumentException("Employee DAO is required.");
        }
        this.employeeDAO = employeeDAO;
    }

    public void loadSalaries() throws SQLException {
        TreeMap<Integer, Double> loadedSalaries =
                employeeDAO.retrieveEmployeeSalaries();
        salaries.clear();
        salaries.putAll(loadedSalaries);
    }

    public TreeMap<Integer, Double> getSalaries() {
        return new TreeMap<>(salaries);
    }

    public boolean containsEmployee(int employeeId) {
        return salaries.containsKey(employeeId);
    }

    public Double getSalary(int employeeId) {
        return salaries.get(employeeId);
    }

    public Double getHighestSalary() {
        return salaries.isEmpty() ? null : maximumSalary();
    }

    public Double getLowestSalary() {
        return salaries.isEmpty() ? null : minimumSalary();
    }

    public Double getAverageSalary() {
        if (salaries.isEmpty()) {
            return null;
        }
        double total = 0;
        for (double salary : salaries.values()) {
            total += salary;
        }
        return total / salaries.size();
    }

    public TreeMap<Integer, Double> getEmployeesAbove(double threshold) {
        TreeMap<Integer, Double> matchingSalaries = new TreeMap<>();
        for (java.util.Map.Entry<Integer, Double> entry : salaries.entrySet()) {
            if (entry.getValue() > threshold) {
                matchingSalaries.put(entry.getKey(), entry.getValue());
            }
        }
        return matchingSalaries;
    }

    public boolean updateSalary(int employeeId, double salary)
            throws SQLException {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException(
                    "Salary must be a non-negative number.");
        }
        if (!salaries.containsKey(employeeId)
                || !employeeDAO.updateSalary(employeeId, salary)) {
            return false;
        }
        salaries.put(employeeId, salary);
        return true;
    }

    private double maximumSalary() {
        double maximum = Double.NEGATIVE_INFINITY;
        for (double salary : salaries.values()) {
            maximum = Math.max(maximum, salary);
        }
        return maximum;
    }

    private double minimumSalary() {
        double minimum = Double.POSITIVE_INFINITY;
        for (double salary : salaries.values()) {
            minimum = Math.min(minimum, salary);
        }
        return minimum;
    }
}
