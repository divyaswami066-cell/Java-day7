package UniqueProductCategoryManagement;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;

public class CategoryManager {
    private final ProductDAO productDAO;
    private final HashSet<String> categories = new HashSet<>();

    public CategoryManager(ProductDAO productDAO) {
        if (productDAO == null) {
            throw new IllegalArgumentException("Product DAO is required.");
        }
        this.productDAO = productDAO;
    }

    public void loadCategories() throws SQLException {
        ArrayList<Product> products = productDAO.retrieveAllProducts();
        HashSet<String> loadedCategories = new HashSet<>();
        for (Product product : products) {
            loadedCategories.add(product.getCategory());
        }
        categories.clear();
        categories.addAll(loadedCategories);
    }

    public HashSet<String> getCategories() {
        return new HashSet<>(categories);
    }

    public boolean containsCategory(String category) {
        return categories.contains(normalizeCategory(category));
    }

    public boolean addCategory(String category) {
        return categories.add(normalizeCategory(category));
    }

    public boolean removeCategory(String category) {
        return categories.remove(normalizeCategory(category));
    }

    public void insertProduct(Product product) throws SQLException {
        productDAO.insertProduct(product);
        categories.add(product.getCategory());
    }

    public int getCategoryCount() {
        return categories.size();
    }

    private String normalizeCategory(String category) {
        if (category == null || category.trim().isEmpty()
                || category.trim().length() > 50) {
            throw new IllegalArgumentException(
                    "Category must contain 1 to 50 characters.");
        }
        return category.trim();
    }
}
