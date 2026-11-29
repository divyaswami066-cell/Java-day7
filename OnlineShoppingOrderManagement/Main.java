package OnlineShoppingOrderManagement;

import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OrderManager orderManager = new OrderManager(new ShoppingDAO());
        try {
            orderManager.loadOrders();
        } catch (SQLException e) {
            System.out.println("Could not load orders: " + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose an option: ");
                try {
                    switch (choice) {
                        case 1:
                            orderManager.loadOrders();
                            System.out.println("Orders refreshed.");
                            break;
                        case 2:
                            displayOrders(orderManager.getOrders());
                            break;
                        case 3:
                            displayPendingOrders(
                                    orderManager.getPendingOrders());
                            break;
                        case 4:
                            processFirstPendingOrder(orderManager);
                            break;
                        case 5:
                            orderManager.addOrder(readOrder(scanner));
                            System.out.println("Order added.");
                            break;
                        case 6:
                            updateOrderStatus(scanner, orderManager);
                            break;
                        case 7:
                            deleteOrder(scanner, orderManager);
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
        System.out.println("\nOnline Order Management");
        System.out.println("1. Retrieve/refresh orders from database");
        System.out.println("2. Display all orders in insertion order");
        System.out.println("3. Display pending orders");
        System.out.println("4. Process the first pending order");
        System.out.println("5. Add an order");
        System.out.println("6. Update order status");
        System.out.println("7. Delete an order");
        System.out.println("0. Exit");
    }

    private static void displayOrders(
            LinkedHashMap<Integer, Order> orders) {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        for (Map.Entry<Integer, Order> entry : orders.entrySet()) {
            entry.getValue().displayDetails();
        }
    }

    private static void displayPendingOrders(LinkedList<Order> orders) {
        if (orders.isEmpty()) {
            System.out.println("No pending orders.");
            return;
        }
        for (Order order : orders) {
            order.displayDetails();
        }
    }

    private static void processFirstPendingOrder(OrderManager orderManager)
            throws SQLException {
        Optional<Order> processed =
                orderManager.processFirstPendingOrder();
        if (processed.isPresent()) {
            System.out.println("Processed order:");
            processed.get().displayDetails();
        } else {
            System.out.println("No pending order was available to process.");
        }
    }

    private static Order readOrder(Scanner scanner) {
        int orderId = readInt(scanner, "Order ID: ");
        System.out.print("Customer name: ");
        String customerName = scanner.nextLine();
        System.out.print("Product name: ");
        String productName = scanner.nextLine();
        double totalAmount = readDouble(scanner, "Total amount: ");
        System.out.print("Order status (PENDING/PROCESSED): ");
        String status = scanner.nextLine();
        return new Order(orderId, customerName, productName,
                totalAmount, status);
    }

    private static void updateOrderStatus(Scanner scanner,
            OrderManager orderManager) throws SQLException {
        int orderId = readInt(scanner, "Order ID: ");
        System.out.print("New status: ");
        String status = scanner.nextLine();
        System.out.println(orderManager.updateOrderStatus(orderId, status)
                ? "Database and collection status updated."
                : "Order not found.");
    }

    private static void deleteOrder(Scanner scanner,
            OrderManager orderManager) throws SQLException {
        int orderId = readInt(scanner, "Order ID: ");
        System.out.println(orderManager.deleteOrder(orderId)
                ? "Order deleted from database and collections."
                : "Order not found.");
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
