public class Main {
    public static void main(String[] args) {
        // 1. Create BillingSystem
        BillingSystem system = new BillingSystem();

        // 2. Register at least 4 customers
        Customer c1 = new Customer("C001", "Ama Serwaa", "MTR-1001", 1200, 1350, 1.20);
        Customer c2 = new Customer("C002", "Kwame Mensah", "MTR-1002", 850, 1020, 1.50);
        Customer c3 = new Customer("C003", "Yaw Owusu", "MTR-1003", 2000, 2100, 0.90);
        Customer c4 = new Customer("C004", "Efua Asante", "MTR-1004", 500, 750, 2.00);

        system.addCustomer(c1);
        system.addCustomer(c2);
        system.addCustomer(c3);
        system.addCustomer(c4);

        // 3. Display initial information
        System.out.println("\n--- INITIAL BILLS ---");
        system.displayAllBills();

        // 4. Update readings for at least 3 customers
        System.out.println("\n--- UPDATING READINGS ---");
        system.updateCustomerReading("C001", 1480);
        system.updateCustomerReading("C002", 1150);
        system.updateCustomerReading("C003", 2250);

        // 5. Attempt update to lower than current reading - must fail
        System.out.println("\n--- ATTEMPT LOWER READING (should fail) ---");
        system.updateCustomerReading("C004", 600); // current is 750

        // 6. Attempt to set zero / negative rate - must fail, old rate kept
        System.out.println("\n--- ATTEMPT INVALID RATE (should fail) ---");
        c1.setRatePerUnit(0);
        c2.setRatePerUnit(-1.50);
        System.out.println("C001 rate is still: " + c1.getRatePerUnit());
        System.out.println("C002 rate is still: " + c2.getRatePerUnit());

        // 7. Attempt duplicate ID and duplicate meter number - must fail
        System.out.println("\n--- ATTEMPT DUPLICATE CUSTOMER (should fail) ---");
        Customer duplicateId = new Customer("C001", "Fake Person", "MTR-9999", 100, 200, 1.0);
        system.addCustomer(duplicateId);
        Customer duplicateMeter = new Customer("C005", "Another Person", "MTR-1002", 100, 200, 1.0);
        system.addCustomer(duplicateMeter);

        // 8. Display bill for one customer
        System.out.println("\n--- BILL FOR ONE CUSTOMER ---");
        system.displayCustomerBill("C002");

        // 9. Display bills for all customers
        System.out.println("\n--- ALL BILLS ---");
        system.displayAllBills();

        // 10. Display total revenue
        System.out.println("Total Revenue Expected: GHc " + String.format("%.2f", system.calculateTotalRevenue()));
    }
}