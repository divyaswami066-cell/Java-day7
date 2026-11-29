package ProductInventoryManagement;

import java.sql.SQLException;

public interface ProductOperations {
    void addProduct(Product product) throws SQLException;

    void viewProducts() throws SQLException;

    void searchProduct(int productId) throws SQLException;

    void updateProduct(Product product) throws SQLException;

    void deleteProduct(int productId) throws SQLException;

    void displayLowStockProducts(int threshold) throws SQLException;
}
