package OnlineShoppingOrderManagement;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Optional;

public class OrderManager {
    private final ShoppingDAO shoppingDAO;
    private final LinkedHashMap<Integer, Order> orders =
            new LinkedHashMap<>();
    private final LinkedList<Order> pendingOrders = new LinkedList<>();

    public OrderManager(ShoppingDAO shoppingDAO) {
        if (shoppingDAO == null) {
            throw new IllegalArgumentException("Shopping DAO is required.");
        }
        this.shoppingDAO = shoppingDAO;
    }

    public void loadOrders() throws SQLException {
        ArrayList<Order> loadedOrders = shoppingDAO.retrieveAllOrders();
        orders.clear();
        pendingOrders.clear();
        for (Order order : loadedOrders) {
            orders.put(order.getOrderId(), order);
            if (order.isPending()) {
                pendingOrders.addLast(order);
            }
        }
    }

    public LinkedHashMap<Integer, Order> getOrders() {
        return new LinkedHashMap<>(orders);
    }

    public LinkedList<Order> getPendingOrders() {
        return new LinkedList<>(pendingOrders);
    }

    public void addOrder(Order order) throws SQLException {
        shoppingDAO.insertOrder(order);
        orders.put(order.getOrderId(), order);
        if (order.isPending()) {
            pendingOrders.addLast(order);
        }
    }

    public Optional<Order> processFirstPendingOrder() throws SQLException {
        if (pendingOrders.isEmpty()) {
            return Optional.empty();
        }

        Order firstPending = pendingOrders.peekFirst();
        if (!shoppingDAO.updateOrderStatus(firstPending.getOrderId(),
                Order.PROCESSED_STATUS)) {
            return Optional.empty();
        }

        Order processedOrder = firstPending.withStatus(
                Order.PROCESSED_STATUS);
        orders.put(processedOrder.getOrderId(), processedOrder);
        pendingOrders.removeFirst();
        return Optional.of(processedOrder);
    }

    public boolean updateOrderStatus(int orderId, String status)
            throws SQLException {
        Order currentOrder = orders.get(orderId);
        if (currentOrder == null) {
            return false;
        }
        Order updatedOrder = currentOrder.withStatus(status);
        if (!shoppingDAO.updateOrderStatus(orderId,
                updatedOrder.getOrderStatus())) {
            return false;
        }

        orders.put(orderId, updatedOrder);
        int pendingIndex = findPendingIndex(orderId);
        if (updatedOrder.isPending()) {
            if (pendingIndex >= 0) {
                pendingOrders.set(pendingIndex, updatedOrder);
            } else {
                pendingOrders.addLast(updatedOrder);
            }
        } else if (pendingIndex >= 0) {
            pendingOrders.remove(pendingIndex);
        }
        return true;
    }

    public boolean deleteOrder(int orderId) throws SQLException {
        if (!orders.containsKey(orderId)
                || !shoppingDAO.deleteOrder(orderId)) {
            return false;
        }
        orders.remove(orderId);
        pendingOrders.removeIf(order -> order.getOrderId() == orderId);
        return true;
    }

    private int findPendingIndex(int orderId) {
        for (int i = 0; i < pendingOrders.size(); i++) {
            if (pendingOrders.get(i).getOrderId() == orderId) {
                return i;
            }
        }
        return -1;
    }
}
