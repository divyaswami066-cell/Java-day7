package EmployeeDepartmentHashMap;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class EmployeeManager {
    private final EmployeeDAO employeeDAO;
    private final HashMap<Integer, Employee> employees = new HashMap<>();

    public EmployeeManager(EmployeeDAO employeeDAO) {
        if (employeeDAO == null) {
            throw new IllegalArgumentException("Employee DAO is required.");
        }
        this.employeeDAO = employeeDAO;
    }

    public void loadEmployees() throws SQLException {
        HashMap<Integer, Employee> loadedEmployees =
                employeeDAO.retrieveAllEmployees();
        employees.clear();
        employees.putAll(loadedEmployees);
    }

    public HashMap<Integer, Employee> getEmployees() {
        return new HashMap<>(employees);
    }

    public Employee getEmployee(int employeeId) {
        return employees.get(employeeId);
    }

    public boolean containsEmployeeId(int employeeId) {
        return employees.containsKey(employeeId);
    }

    public HashMap<Integer, Employee> getEmployeesByDepartment(
            String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department is required.");
        }
        HashMap<Integer, Employee> matchingEmployees = new HashMap<>();
        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            if (entry.getValue().getDepartment()
                    .equalsIgnoreCase(department.trim())) {
                matchingEmployees.put(entry.getKey(), entry.getValue());
            }
        }
        return matchingEmployees;
    }

    public void addEmployee(Employee employee) throws SQLException {
        employeeDAO.insertEmployee(employee);
        employees.put(employee.getEmployeeId(), employee);
    }

    public boolean updateSalary(int employeeId, double salary)
            throws SQLException {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException(
                    "Salary must be a non-negative number.");
        }
        if (!employees.containsKey(employeeId)
                || !employeeDAO.updateSalary(employeeId, salary)) {
            return false;
        }
        employees.get(employeeId).setSalary(salary);
        return true;
    }

    public boolean removeEmployee(int employeeId) {
        return employees.remove(employeeId) != null;
    }
}
