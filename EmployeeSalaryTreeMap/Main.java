package EmployeeSalaryTreeMap;

import java.sql.SQLException;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    private static final double SALARY_THRESHOLD = 50000.0;

    public static void main(String[] args) {
        SalaryManager manager = new SalaryManager(new EmployeeDAO());
        try {
            manager.loadSalaries();
        } catch (SQLException e) {
            System.out.println("Could not load employee salaries: "
                    + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            manager.loadSalaries();
                            System.out.println("Salary records refreshed.");
                            break;
                        case 2:
                            displaySalaries(manager.getSalaries());
                            break;
                        case 3:
                            searchSalary(scanner, manager);
                            break;
                        case 4:
                            displaySalaryStatistics(manager);
                            break;
                        case 5:
                            displaySalaries(
                                    manager.getEmployeesAbove(SALARY_THRESHOLD));
                            break;
                        case 6:
                            updateSalary(scanner, manager);
                            break;
                        case 7:
                            displaySalaries(manager.getSalaries());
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
        System.out.println("\nEmployee Salary Ranking Using TreeMap");
        System.out.println("1. Retrieve/refresh salaries from database");
        System.out.println("2. Display salaries in employee ID order");
        System.out.println("3. Search salary by employee ID");
        System.out.println("4. Display highest, lowest, and average salary");
        System.out.println("5. Display employees earning above 50000");
        System.out.println("6. Update employee salary");
        System.out.println("7. Display all salary records");
        System.out.println("0. Exit");
    }

    private static void displaySalaries(TreeMap<Integer, Double> salaries) {
        if (salaries.isEmpty()) {
            System.out.println("No employee salary records found.");
            return;
        }
        for (Map.Entry<Integer, Double> entry : salaries.entrySet()) {
            System.out.printf("Employee ID: %d | Salary: %.2f%n",
                    entry.getKey(), entry.getValue());
        }
    }

    private static void searchSalary(Scanner scanner, SalaryManager manager) {
        int employeeId = readInt(scanner, "Employee ID: ");
        if (manager.containsEmployee(employeeId)) {
            System.out.printf("Employee %d salary: %.2f%n",
                    employeeId, manager.getSalary(employeeId));
        } else {
            System.out.println("Employee not found in the TreeMap.");
        }
    }

    private static void displaySalaryStatistics(SalaryManager manager) {
        Double highest = manager.getHighestSalary();
        Double lowest = manager.getLowestSalary();
        Double average = manager.getAverageSalary();
        if (highest == null) {
            System.out.println("No salary records available.");
            return;
        }
        System.out.printf("Highest salary: %.2f%n", highest);
        System.out.printf("Lowest salary: %.2f%n", lowest);
        System.out.printf("Average salary: %.2f%n", average);
    }

    private static void updateSalary(Scanner scanner, SalaryManager manager)
            throws SQLException {
        int employeeId = readInt(scanner, "Employee ID: ");
        double salary = readDouble(scanner, "New salary: ");
        System.out.println(manager.updateSalary(employeeId, salary)
                ? "Database salary and TreeMap entry updated."
                : "Employee not found in the loaded TreeMap or database.");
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
