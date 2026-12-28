public class Customer {

    private int customerId;
    private String customerName;
    private String phoneNumber;

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        if (customerId <= 0) {
            throw new IllegalArgumentException("Customer ID must be greater than zero.");
        }
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        if (customerName == null
                || customerName.trim().isEmpty()
                || !customerName.matches("(?i)[a-z][a-z .'-]*")) {
            throw new IllegalArgumentException("Customer name must be a valid string.");
        }
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone number should be 10 digits.");
        }
        this.phoneNumber = phoneNumber;
    }
}