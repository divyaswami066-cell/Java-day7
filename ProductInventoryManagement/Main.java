package ProductInventoryManagement;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductOperations operations = new ProductDAO();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            operations.addProduct(readProduct(scanner));
                            break;
                        case 2:
                            operations.viewProducts();
                            break;
                        case 3:
                            operations.searchProduct(readInt(scanner, "Product ID: "));
                            break;
                        case 4:
                            operations.updateProduct(readProduct(scanner));
                            break;
                        case 5:
                            operations.deleteProduct(readInt(scanner, "Product ID: "));
                            break;
                        case 6:
                            operations.displayLowStockProducts(
                                    readInt(scanner, "Low-stock threshold: "));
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
        System.out.println("\nProduct Inventory");
        System.out.println("1. Add product");
        System.out.println("2. View products");
        System.out.println("3. Search product");
        System.out.println("4. Update product");
        System.out.println("5. Delete product");
        System.out.println("6. Display low-stock products");
        System.out.println("0. Exit");
    }

    private static Product readProduct(Scanner scanner) {
        int id = readInt(scanner, "Product ID: ");
        System.out.print("Product name: ");
        String name = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        double price = readDouble(scanner, "Price: ");
        int stock = readInt(scanner, "Stock quantity: ");
        return new Product(id, name, category, price, stock);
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
