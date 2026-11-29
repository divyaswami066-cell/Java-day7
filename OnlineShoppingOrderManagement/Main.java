package OnlineShoppingOrderManagement;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ShoppingDAO shoppingDAO = new ShoppingDAO();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            shoppingDAO.insertCustomer(readCustomer(scanner));
                            break;
                        case 2:
                            shoppingDAO.insertProduct(readProduct(scanner));
                            break;
                        case 3:
                            shoppingDAO.createOrder(readOrder(scanner, shoppingDAO));
                            break;
                        case 4:
                            shoppingDAO.displayOrderDetails();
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
        System.out.println("\nOnline Shopping Order Management");
        System.out.println("1. Insert customer");
        System.out.println("2. Insert product");
        System.out.println("3. Create order");
        System.out.println("4. Display order details");
        System.out.println("0. Exit");
    }

    private static Customer readCustomer(Scanner scanner) {
        int id = readInt(scanner, "Customer ID: ");
        System.out.print("Customer name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        return new Customer(id, name, email);
    }

    private static Product readProduct(Scanner scanner) {
        int id = readInt(scanner, "Product ID: ");
        System.out.print("Product name: ");
        String name = scanner.nextLine();
        double price = readDouble(scanner, "Price: ");
        return new Product(id, name, price);
    }

    private static Order readOrder(Scanner scanner, ShoppingDAO shoppingDAO)
            throws SQLException {
        int orderId = readInt(scanner, "Order ID: ");
        int customerId = readInt(scanner, "Customer ID: ");
        int productId = readInt(scanner, "Product ID: ");
        int quantity = readInt(scanner, "Quantity: ");

        Customer customer = shoppingDAO.findCustomerById(customerId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Customer ID " + customerId + " was not found."));
        Product product = shoppingDAO.findProductById(productId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product ID " + productId + " was not found."));
        return new Order(orderId, customer, product, quantity);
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
