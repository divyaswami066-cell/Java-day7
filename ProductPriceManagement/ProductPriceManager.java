package ProductPriceManagement;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

public class ProductPriceManager {
    private final ProductDAO productDAO;
    private final ArrayList<Product> products = new ArrayList<>();
    private final HashMap<Integer, Double> productPrices = new HashMap<>();

    public ProductPriceManager(ProductDAO productDAO) {
        if (productDAO == null) {
            throw new IllegalArgumentException("Product DAO is required.");
        }
        this.productDAO = productDAO;
    }

    public void loadProducts() throws SQLException {
        ArrayList<Product> loadedProducts = productDAO.retrieveAllProducts();
        HashMap<Integer, Double> loadedPrices = new HashMap<>();
        for (Product product : loadedProducts) {
            loadedPrices.put(product.getProductId(), product.getPrice());
        }
        products.clear();
        products.addAll(loadedProducts);
        productPrices.clear();
        productPrices.putAll(loadedPrices);
    }

    public ArrayList<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public HashMap<Integer, Double> getProductPrices() {
        return new HashMap<>(productPrices);
    }

    public boolean containsProduct(int productId) {
        return productPrices.containsKey(productId);
    }

    public Double getPrice(int productId) {
        return productPrices.get(productId);
    }

    public ArrayList<Product> getProductsAbovePrice(double minimumPrice) {
        ArrayList<Product> matchingProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.getPrice() > minimumPrice) {
                matchingProducts.add(product);
            }
        }
        return matchingProducts;
    }

    public boolean updatePrice(int productId, double price) throws SQLException {
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException(
                    "Price must be a non-negative number.");
        }
        Product productToUpdate = null;
        for (Product product : products) {
            if (product.getProductId() == productId) {
                productToUpdate = product;
                break;
            }
        }
        if (productToUpdate == null
                || !productDAO.updatePrice(productId, price)) {
            return false;
        }
        productToUpdate.setPrice(price);
        productPrices.put(productId, price);
        return true;
    }
}
