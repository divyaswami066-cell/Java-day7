package CustomerContactDirectoryTreeMap;

import java.sql.SQLException;
import java.util.TreeMap;

public class CustomerDirectory {
    private final CustomerDAO customerDAO;
    private final TreeMap<Integer, Customer> customers = new TreeMap<>();

    public CustomerDirectory(CustomerDAO customerDAO) {
        if (customerDAO == null) {
            throw new IllegalArgumentException("Customer DAO is required.");
        }
        this.customerDAO = customerDAO;
    }

    public void loadCustomers() throws SQLException {
        TreeMap<Integer, Customer> loadedCustomers =
                customerDAO.retrieveAllCustomers();
        customers.clear();
        customers.putAll(loadedCustomers);
    }

    public TreeMap<Integer, Customer> getCustomers() {
        return new TreeMap<>(customers);
    }

    public Customer getCustomer(int customerId) {
        return customers.get(customerId);
    }

    public void addCustomer(Customer customer) throws SQLException {
        customerDAO.insertCustomer(customer);
        customers.put(customer.getCustomerId(), customer);
    }

    public boolean updatePhoneNumber(int customerId, String phoneNumber)
            throws SQLException {
        String validatedPhone = Customer.validatePhoneNumber(phoneNumber);
        Customer customer = customers.get(customerId);
        if (customer == null
                || !customerDAO.updatePhoneNumber(customerId, validatedPhone)) {
            return false;
        }
        customer.setPhoneNumber(validatedPhone);
        return true;
    }

    public int getCustomerCount() {
        return customers.size();
    }
}
