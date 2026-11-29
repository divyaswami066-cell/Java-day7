package ProductPriceManagement;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    private static final double PRICE_THRESHOLD = 5000.0;

    public static void main(String[] args) {
        ProductPriceManager manager =
                new ProductPriceManager(new ProductDAO());
        try {
            manager.loadProducts();
        } catch (SQLException e) {
            System.out.println("Could not load products: " + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            manager.loadProducts();
                            System.out.println("Products refreshed from database.");
                            break;
                        case 2:
                            displayProducts(manager.getProducts());
                            break;
                        case 3:
                            searchPrice(scanner, manager);
                            break;
                        case 4:
                            displayProducts(
                                    manager.getProductsAbovePrice(PRICE_THRESHOLD));
                            break;
                        case 5:
                            updatePrice(scanner, manager);
                            break;
                        case 6:
                            displayProducts(manager.getProducts());
                            break;
                        case 7:
                            displayPriceMap(manager.getProductPrices());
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
        System.out.println("\nProduct Price Management");
        System.out.println("1. Retrieve/refresh products from database");
        System.out.println("2. Display all products");
        System.out.println("3. Search product price by ID");
        System.out.println("4. Display products costing more than 5000");
        System.out.println("5. Update product price");
        System.out.println("6. Display final product list");
        System.out.println("7. Display product ID-to-price HashMap");
        System.out.println("0. Exit");
    }

    private static void displayProducts(ArrayList<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        for (Product product : products) {
            product.displayDetails();
        }
    }

    private static void displayPriceMap(HashMap<Integer, Double> prices) {
        if (prices.isEmpty()) {
            System.out.println("No product prices found.");
            return;
        }
        for (Integer productId : prices.keySet()) {
            System.out.printf("Product ID: %d | Price: %.2f%n",
                    productId, prices.get(productId));
        }
    }

    private static void searchPrice(Scanner scanner,
                                    ProductPriceManager manager) {
        int productId = readInt(scanner, "Product ID: ");
        if (manager.containsProduct(productId)) {
            System.out.printf("Product %d price: %.2f%n",
                    productId, manager.getPrice(productId));
        } else {
            System.out.println("Product not found in the price map.");
        }
    }

    private static void updatePrice(Scanner scanner,
                                    ProductPriceManager manager)
            throws SQLException {
        int productId = readInt(scanner, "Product ID: ");
        double newPrice = readDouble(scanner, "New price: ");
        System.out.println(manager.updatePrice(productId, newPrice)
                ? "Database price, ArrayList object, and HashMap entry updated."
                : "Product not found in the loaded collection or database.");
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
