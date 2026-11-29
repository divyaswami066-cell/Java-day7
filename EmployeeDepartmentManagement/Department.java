package EmployeeDepartmentManagement;

public class Department {
    private int departmentId;
    private String departmentName;

    public Department(int departmentId, String departmentName) {
        setDepartmentId(departmentId);
        setDepartmentName(departmentName);
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        if (departmentId <= 0) {
            throw new IllegalArgumentException(
                    "Department ID must be positive.");
        }
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()
                || departmentName.length() > 100) {
            throw new IllegalArgumentException(
                    "Department name must contain 1 to 100 characters.");
        }
        this.departmentName = departmentName.trim();
    }
}
