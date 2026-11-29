package OnlineShoppingOrderManagement;

public class Order {
    public static final String PENDING_STATUS = "PENDING";
    public static final String PROCESSED_STATUS = "PROCESSED";

    private final int orderId;
    private final String customerName;
    private final String productName;
    private final double totalAmount;
    private final String orderStatus;

    public Order(int orderId, String customerName, String productName,
            double totalAmount, String orderStatus) {
        if (orderId <= 0) {
            throw new IllegalArgumentException("Order ID must be positive.");
        }
        this.orderId = orderId;
        this.customerName = requireText(customerName, "Customer name", 100);
        this.productName = requireText(productName, "Product name", 100);
        if (!Double.isFinite(totalAmount) || totalAmount < 0) {
            throw new IllegalArgumentException(
                    "Total amount must be a non-negative number.");
        }
        this.totalAmount = totalAmount;
        this.orderStatus = requireText(orderStatus, "Order status", 30);
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProductName() {
        return productName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public boolean isPending() {
        return PENDING_STATUS.equalsIgnoreCase(orderStatus);
    }

    public Order withStatus(String status) {
        return new Order(orderId, customerName, productName,
                totalAmount, status);
    }

    public void displayDetails() {
        System.out.printf("%d | %s | %s | total: %.2f | status: %s%n",
                orderId, customerName, productName, totalAmount, orderStatus);
    }

    private String requireText(String value, String fieldName, int maxLength) {
        if (value == null || value.trim().isEmpty()
                || value.trim().length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " must contain 1 to "
                    + maxLength + " characters.");
        }
        return value.trim();
    }
}
