package EmployeeDepartmentHashMap;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeManager employeeManager =
                new EmployeeManager(new EmployeeDAO());
        try {
            employeeManager.loadEmployees();
        } catch (SQLException e) {
            System.out.println("Could not load employees: " + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            employeeManager.loadEmployees();
                            System.out.println("Employee map refreshed.");
                            break;
                        case 2:
                            displayEmployees(employeeManager.getEmployees());
                            break;
                        case 3:
                            searchEmployee(scanner, employeeManager);
                            break;
                        case 4:
                            displayByDepartment(scanner, employeeManager);
                            break;
                        case 5:
                            employeeManager.addEmployee(readEmployee(scanner));
                            System.out.println("Employee inserted and added to the map.");
                            break;
                        case 6:
                            updateSalary(scanner, employeeManager);
                            break;
                        case 7:
                            removeEmployee(scanner, employeeManager);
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
        System.out.println("\nEmployee Department Management Using HashMap");
        System.out.println("1. Retrieve/refresh employees from database");
        System.out.println("2. Display all employees");
        System.out.println("3. Search employee by ID");
        System.out.println("4. Display employees by department");
        System.out.println("5. Insert employee");
        System.out.println("6. Update salary");
        System.out.println("7. Remove employee from HashMap");
        System.out.println("0. Exit");
    }

    private static void displayEmployees(
            HashMap<Integer, Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
            System.out.print("Key " + entry.getKey() + " | ");
            entry.getValue().displayDetails();
        }
    }

    private static void searchEmployee(Scanner scanner,
                                       EmployeeManager employeeManager) {
        int employeeId = readInt(scanner, "Employee ID: ");
        if (employeeManager.containsEmployeeId(employeeId)) {
            employeeManager.getEmployee(employeeId).displayDetails();
        } else {
            System.out.println("Employee ID not found in the HashMap.");
        }
    }

    private static void displayByDepartment(Scanner scanner,
                                            EmployeeManager employeeManager) {
        System.out.print("Department: ");
        String department = scanner.nextLine();
        displayEmployees(employeeManager.getEmployeesByDepartment(department));
    }

    private static Employee readEmployee(Scanner scanner) {
        int id = readInt(scanner, "Employee ID: ");
        System.out.print("Employee name: ");
        String name = scanner.nextLine();
        System.out.print("Department: ");
        String department = scanner.nextLine();
        double salary = readDouble(scanner, "Salary: ");
        return new Employee(id, name, department, salary);
    }

    private static void updateSalary(Scanner scanner,
                                     EmployeeManager employeeManager)
            throws SQLException {
        int employeeId = readInt(scanner, "Employee ID: ");
        double salary = readDouble(scanner, "New salary: ");
        System.out.println(employeeManager.updateSalary(employeeId, salary)
                ? "Database salary and HashMap entry updated."
                : "Employee not found in the map or database.");
    }

    private static void removeEmployee(Scanner scanner,
                                       EmployeeManager employeeManager) {
        int employeeId = readInt(scanner, "Employee ID: ");
        System.out.println(employeeManager.removeEmployee(employeeId)
                ? "Employee removed from the HashMap."
                : "Employee ID not found in the HashMap.");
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
