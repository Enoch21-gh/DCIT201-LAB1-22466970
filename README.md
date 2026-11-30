# Lab Assignment: Encapsulation in Java

## 1. Problem Statement

An electricity distribution company needs a simple system to manage customer accounts and calculate electricity bills. Each customer has a meter reading, and the system should calculate electricity consumption from the previous and current readings.

The system must use encapsulation to protect customer and meter information. Meter readings must be updated through controlled methods to prevent invalid readings, and bills must be calculated using the consumption recorded for each customer.

## 2. System Requirements

### A. Customer Class

Create a `Customer` class with the following private fields:

- `customerId` (`String`): Unique identifier for the customer.
- `customerName` (`String`): Full name of the customer.
- `meterNumber` (`String`): Unique electricity meter number.
- `previousReading` (`double`): Meter reading from the previous billing period.
- `currentReading` (`double`): Latest meter reading.
- `ratePerUnit` (`double`): Amount charged for each unit of electricity consumed.

Implement the following:

- A constructor to initialize all fields.
- Getters for all fields.
- Setters for `customerName` and `ratePerUnit`.
- `ratePerUnit` must be greater than zero.
- Do not provide direct setters for `previousReading` or `currentReading`.
- `updateMeterReading(double newReading)` should update the meter reading only when the new reading is not less than the current reading.
- When a meter reading is updated, the old current reading should become the new previous reading.
- `calculateUnitsConsumed()` should return `currentReading - previousReading`.
- `calculateBill()` should return the units consumed multiplied by the rate per unit.
- Override `toString()` to display the customer details, meter readings, units consumed, and bill amount.

**GitHub Commit:** After completing the Customer Class, commit and push your changes to GitHub.

### B. BillingSystem Class

Create a `BillingSystem` class with:

- A private list of `Customer` objects.
- A constructor that initializes the list.
- `addCustomer(Customer customer)` to register a customer. Customer IDs and meter numbers must be unique.
- `findCustomer(String customerId)` to return a customer using the customer ID.
- `updateCustomerReading(String customerId, double newReading)` to update a customer's meter reading.
- `displayCustomerBill(String customerId)` to display the details and bill for one customer.
- `displayAllBills()` to display the bills for all registered customers.
- `calculateTotalRevenue()` to return the sum of the bills for all registered customers.

The billing system must use the public methods of `Customer` to access meter readings and calculate bills.

**GitHub Commit:** After completing the BillingSystem Class, commit and push your changes to GitHub.

### C. Main Class and Testing

Create a main class that:

1. Creates a `BillingSystem`.
2. Registers at least four customers with different meter readings and rates per unit.
3. Displays the initial customer information.
4. Updates the meter readings for at least three customers.
5. Attempts to update a meter reading to a value lower than the current reading.
6. Attempts to set a zero or negative rate per unit.
7. Attempts to register another customer using an existing customer ID or meter number.
8. Displays the bill for one selected customer.
9. Displays the bills for all registered customers.
10. Displays the total revenue expected from all bills.

**GitHub Commit:** After completing Electricity Billing, commit and push your changes to GitHub.

---

**GitHub Commit:** After completing Main Class and Testing, commit and push your changes to GitHub.

---

## 3. Submission Requirements

Push your complete source code to your assigned GitHub repository before the submission deadline. Ensure all required files are committed and pushed successfully.

Once the deadline passes, access to the submission repository will be restricted, and you will no longer be able to push or submit changes. Late submissions will not be accepted.

## 4. Academic Integrity

### AI Usage Prohibition

Do not use AI tools to generate, write, or complete this lab. Violating this rule will attract heavy penalties that will directly affect your assignment mark.

### Plagiarism

Do not copy code from other students, online sources, or previously submitted assignments. Plagiarism will attract heavy penalties that will directly affect your assignment mark.

### Code Defence

You must understand and be able to explain every part of your submitted code. You may be required to demonstrate your application and answer questions about your implementation. Inability to adequately explain your code may trigger penalties on your assignment mark.
