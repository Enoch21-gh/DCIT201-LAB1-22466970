import java.util.ArrayList;
import java.util.List;

public class BillingSystem {
    private List<Customer> customers;

    public BillingSystem() {
        customers = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        // Check for duplicate ID or meter number
        for (Customer c : customers) {
            if (c.getCustomerId().equals(customer.getCustomerId())) {
                System.out.println("Error: Customer ID " + customer.getCustomerId() + " already exists. Customer NOT added.");
                return;
            }
            if (c.getMeterNumber().equals(customer.getMeterNumber())) {
                System.out.println("Error: Meter number " + customer.getMeterNumber() + " already exists. Customer NOT added.");
                return;
            }
        }
        customers.add(customer);
        System.out.println("Customer added: " + customer.getCustomerName());
    }

    public Customer findCustomer(String customerId) {
        for (Customer c : customers) {
            if (c.getCustomerId().equals(customerId)) {
                return c;
            }
        }
        return null;
    }

    public void updateCustomerReading(String customerId, double newReading) {
        Customer c = findCustomer(customerId);
        if (c == null) {
            System.out.println("Error: Customer " + customerId + " not found.");
            return;
        }
        c.updateMeterReading(newReading);
    }

    public void displayCustomerBill(String customerId) {
        Customer c = findCustomer(customerId);
        if (c == null) {
            System.out.println("Error: Customer " + customerId + " not found.");
            return;
        }
        System.out.println("----- Customer Bill -----");
        System.out.println(c);
        System.out.println("-------------------------");
    }

    public void displayAllBills() {
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }
        System.out.println("===== ALL CUSTOMER BILLS =====");
        for (Customer c : customers) {
            System.out.println(c);
            System.out.println("-------------------------");
        }
    }

    public double calculateTotalRevenue() {
        double total = 0;
        for (Customer c : customers) {
            total += c.calculateBill();
        }
        return total;
    }
}