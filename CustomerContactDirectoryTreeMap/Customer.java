package CustomerContactDirectoryTreeMap;

public class Customer {
    private int customerId;
    private String customerName;
    private String phoneNumber;
    private String city;

    public Customer(int customerId, String customerName, String phoneNumber,
                    String city) {
        setCustomerId(customerId);
        setCustomerName(customerName);
        setPhoneNumber(phoneNumber);
        setCity(city);
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        if (customerId <= 0) {
            throw new IllegalArgumentException("Customer ID must be positive.");
        }
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = requireText(customerName, "Customer name", 100);
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = validatePhoneNumber(phoneNumber);
    }

    public static String validatePhoneNumber(String phoneNumber) {
        return requireValidText(phoneNumber, "Phone number", 15);
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = requireText(city, "City", 50);
    }

    public void displayDetails() {
        System.out.printf("%d | %s | %s | %s%n",
                customerId, customerName, phoneNumber, city);
    }

    private String requireText(String value, String fieldName, int maxLength) {
        return requireValidText(value, fieldName, maxLength);
    }

    private static String requireValidText(String value, String fieldName,
                                           int maxLength) {
        if (value == null || value.trim().isEmpty() || value.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " must contain 1 to "
                    + maxLength + " characters.");
        }
        return value.trim();
    }
}
