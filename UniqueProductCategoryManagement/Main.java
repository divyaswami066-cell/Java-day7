package UniqueProductCategoryManagement;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CategoryManager categoryManager =
                new CategoryManager(new ProductDAO());
        try {
            categoryManager.loadCategories();
        } catch (SQLException e) {
            System.out.println("Could not load product categories: "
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
                            categoryManager.loadCategories();
                            System.out.println("Categories refreshed from products.");
                            break;
                        case 2:
                            displayCategories(categoryManager.getCategories());
                            break;
                        case 3:
                            searchCategory(scanner, categoryManager);
                            break;
                        case 4:
                            addCategory(scanner, categoryManager);
                            break;
                        case 5:
                            removeCategory(scanner, categoryManager);
                            break;
                        case 6:
                            categoryManager.insertProduct(readProduct(scanner));
                            System.out.println("Product inserted; category added "
                                    + "to the HashSet.");
                            break;
                        case 7:
                            System.out.println("Unique categories: "
                                    + categoryManager.getCategoryCount());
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
        System.out.println("\nUnique Product Category Management");
        System.out.println("1. Retrieve products/refresh categories from database");
        System.out.println("2. Display unique categories");
        System.out.println("3. Search category");
        System.out.println("4. Add category to HashSet");
        System.out.println("5. Remove category from HashSet");
        System.out.println("6. Insert product");
        System.out.println("7. Display unique category count");
        System.out.println("0. Exit");
    }

    private static void displayCategories(HashSet<String> categories) {
        if (categories.isEmpty()) {
            System.out.println("No categories found.");
            return;
        }
        for (String category : categories) {
            System.out.println(category);
        }
    }

    private static void searchCategory(Scanner scanner,
                                       CategoryManager categoryManager) {
        System.out.print("Category to search: ");
        String category = scanner.nextLine();
        System.out.println(categoryManager.containsCategory(category)
                ? "Category exists in the HashSet."
                : "Category does not exist in the HashSet.");
    }

    private static void addCategory(Scanner scanner,
                                    CategoryManager categoryManager) {
        System.out.print("Category to add: ");
        String category = scanner.nextLine();
        System.out.println(categoryManager.addCategory(category)
                ? "Category added to the HashSet."
                : "Category already exists in the HashSet.");
    }

    private static void removeCategory(Scanner scanner,
                                       CategoryManager categoryManager) {
        System.out.print("Category to remove: ");
        String category = scanner.nextLine();
        System.out.println(categoryManager.removeCategory(category)
                ? "Category removed from the HashSet."
                : "Category was not present in the HashSet.");
    }

    private static Product readProduct(Scanner scanner) {
        int id = readInt(scanner, "Product ID: ");
        System.out.print("Product name: ");
        String name = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        double price = readDouble(scanner, "Price: ");
        return new Product(id, name, category, price);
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
