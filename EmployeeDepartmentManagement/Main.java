package EmployeeDepartmentManagement;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO employeeDAO = new EmployeeDAO();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            employeeDAO.insertDepartment(readDepartment(scanner));
                            break;
                        case 2:
                            employeeDAO.insertEmployee(
                                    readEmployee(scanner, employeeDAO));
                            break;
                        case 3:
                            employeeDAO.displayEmployeesByDepartment();
                            break;
                        case 4:
                            employeeDAO.searchEmployee(
                                    readInt(scanner, "Employee ID: "));
                            break;
                        case 5:
                            employeeDAO.displayEmployeeNamesWithDepartments();
                            break;
                        case 6:
                            employeeDAO.displayEmployeeBonuses();
                            break;
                        case 0:
                            running = false;
                            break;
                        default:
                            System.out.println("Choose a listed option.");
                    }
                } catch (SQLException | IllegalArgumentException e) {
                    System.out.println("Operation failed: " + e.getMessage());
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nEmployee Department Management");
        System.out.println("1. Insert department");
        System.out.println("2. Insert employee");
        System.out.println("3. Display employees department-wise");
        System.out.println("4. Search employee by ID");
        System.out.println("5. Display employee names with departments");
        System.out.println("6. Calculate employee bonuses");
        System.out.println("0. Exit");
    }

    private static Department readDepartment(Scanner scanner) {
        int id = readInt(scanner, "Department ID: ");
        System.out.print("Department name: ");
        return new Department(id, scanner.nextLine());
    }

    private static Employee readEmployee(Scanner scanner,
                                         EmployeeDAO employeeDAO)
            throws SQLException {
        int id = readInt(scanner, "Employee ID: ");
        System.out.print("Employee name: ");
        String name = scanner.nextLine();
        double salary = readDouble(scanner, "Salary: ");
        int departmentId = readInt(scanner, "Department ID: ");
        Department department = employeeDAO.findDepartmentById(departmentId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Department ID " + departmentId + " was not found."));
        System.out.print("Job title (developer/tester/manager): ");
        String jobTitle = scanner.nextLine().trim();

        if ("developer".equalsIgnoreCase(jobTitle)) {
            return new Developer(id, name, salary, department);
        }
        if ("tester".equalsIgnoreCase(jobTitle)) {
            return new Tester(id, name, salary, department);
        }
        if ("manager".equalsIgnoreCase(jobTitle)) {
            return new Manager(id, name, salary, department);
        }
        throw new IllegalArgumentException(
                "Job title must be developer, tester, or manager.");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
}
