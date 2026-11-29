package ProductPriceManagement;

public class Product {
    private int productId;
    private String productName;
    private double price;
    private int stockQuantity;

    public Product(int productId, String productName, double price,
                   int stockQuantity) {
        setProductId(productId);
        setProductName(productName);
        setPrice(price);
        setStockQuantity(stockQuantity);
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        if (productId <= 0) {
            throw new IllegalArgumentException("Product ID must be positive.");
        }
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()
                || productName.length() > 100) {
            throw new IllegalArgumentException(
                    "Product name must contain 1 to 100 characters.");
        }
        this.productName = productName.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException(
                    "Price must be a non-negative number.");
        }
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException(
                    "Stock quantity cannot be negative.");
        }
        this.stockQuantity = stockQuantity;
    }

    public void displayDetails() {
        System.out.printf("%d | %s | price: %.2f | stock: %d%n",
                productId, productName, price, stockQuantity);
    }
}
