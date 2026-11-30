public class Customer {
    // Private fields = Encapsulation: no direct access from outside
    private String customerId;
    private String customerName;
    private String meterNumber;
    private double previousReading;
    private double currentReading;
    private double ratePerUnit;

    // Constructor - initialises all fields
    public Customer(String customerId, String customerName, String meterNumber,
                    double previousReading, double currentReading, double ratePerUnit) {
        if (ratePerUnit <= 0) {
            throw new IllegalArgumentException("Rate per unit must be greater than zero.");
        }
        this.customerId = customerId;
        this.customerName = customerName;
        this.meterNumber = meterNumber;
        this.previousReading = previousReading;
        this.currentReading = currentReading;
        this.ratePerUnit = ratePerUnit;
    }

    // Getters for ALL fields
    public String getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public String getMeterNumber() { return meterNumber; }
    public double getPreviousReading() { return previousReading; }
    public double getCurrentReading() { return currentReading; }
    public double getRatePerUnit() { return ratePerUnit; }

    // Setters ONLY for customerName and ratePerUnit
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setRatePerUnit(double ratePerUnit) {
        if (ratePerUnit <= 0) {
            System.out.println("Error: Rate per unit must be greater than zero. Rate NOT changed for " + customerId);
            return; // keep old valid rate
        }
        this.ratePerUnit = ratePerUnit;
    }

    // NO setters for previousReading / currentReading.
    // Readings can only change through this controlled method:
    public void updateMeterReading(double newReading) {
        if (newReading < currentReading) {
            System.out.println("Error: New reading " + newReading + " is less than current reading "
                    + currentReading + " for " + customerId + ". Update rejected.");
            return;
        }
        // Old current becomes new previous
        this.previousReading = this.currentReading;
        this.currentReading = newReading;
        System.out.println("Meter reading updated for " + customerId + " to " + newReading);
    }

    public double calculateUnitsConsumed() {
        return currentReading - previousReading;
    }

    public double calculateBill() {
        return calculateUnitsConsumed() * ratePerUnit;
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId
                + "\nName: " + customerName
                + "\nMeter Number: " + meterNumber
                + "\nPrevious Reading: " + previousReading
                + "\nCurrent Reading: " + currentReading
                + "\nUnits Consumed: " + calculateUnitsConsumed()
                + "\nRate per Unit: GHc " + ratePerUnit
                + "\nBill Amount: GHc " + String.format("%.2f", calculateBill());
    }
}