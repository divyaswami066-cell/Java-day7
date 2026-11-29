package CustomerContactDirectoryTreeMap;

import java.sql.SQLException;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        CustomerDirectory directory = new CustomerDirectory(new CustomerDAO());
        try {
            directory.loadCustomers();
        } catch (SQLException e) {
            System.out.println("Could not load customers: " + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            directory.loadCustomers();
                            System.out.println("Customer directory refreshed.");
                            break;
                        case 2:
                            displayCustomers(directory.getCustomers());
                            break;
                        case 3:
                            searchCustomer(scanner, directory);
                            break;
                        case 4:
                            displayFirstAndLastCustomer(directory);
                            break;
                        case 5:
                            directory.addCustomer(readCustomer(scanner));
                            System.out.println("Customer inserted into database "
                                    + "and TreeMap.");
                            break;
                        case 6:
                            updatePhoneNumber(scanner, directory);
                            break;
                        case 7:
                            System.out.println("Total customers: "
                                    + directory.getCustomerCount());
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
        System.out.println("\nCustomer Contact Directory Using TreeMap");
        System.out.println("1. Retrieve/refresh customers from database");
        System.out.println("2. Display all customers in ID order");
        System.out.println("3. Search customer by ID");
        System.out.println("4. Display first and last customers");
        System.out.println("5. Insert customer");
        System.out.println("6. Update customer phone number");
        System.out.println("7. Display total customer count");
        System.out.println("0. Exit");
    }

    private static void displayCustomers(TreeMap<Integer, Customer> customers) {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Map.Entry<Integer, Customer> entry : customers.entrySet()) {
            System.out.print("Key " + entry.getKey() + " | ");
            entry.getValue().displayDetails();
        }
    }

    private static void searchCustomer(Scanner scanner,
                                       CustomerDirectory directory) {
        int customerId = readInt(scanner, "Customer ID: ");
        Customer customer = directory.getCustomer(customerId);
        if (customer == null) {
            System.out.println("Customer not found in the TreeMap.");
        } else {
            customer.displayDetails();
        }
    }

    private static void displayFirstAndLastCustomer(
            CustomerDirectory directory) {
        TreeMap<Integer, Customer> customers = directory.getCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        System.out.println("First customer:");
        customers.get(customers.firstKey()).displayDetails();
        System.out.println("Last customer:");
        customers.get(customers.lastKey()).displayDetails();
    }

    private static Customer readCustomer(Scanner scanner) {
        int id = readInt(scanner, "Customer ID: ");
        System.out.print("Customer name: ");
        String name = scanner.nextLine();
        System.out.print("Phone number: ");
        String phoneNumber = scanner.nextLine();
        System.out.print("City: ");
        String city = scanner.nextLine();
        return new Customer(id, name, phoneNumber, city);
    }

    private static void updatePhoneNumber(Scanner scanner,
                                          CustomerDirectory directory)
            throws SQLException {
        int customerId = readInt(scanner, "Customer ID: ");
        System.out.print("New phone number: ");
        String phoneNumber = scanner.nextLine();
        System.out.println(directory.updatePhoneNumber(customerId, phoneNumber)
                ? "Database and TreeMap phone number updated."
                : "Customer not found in the TreeMap or database.");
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
}
