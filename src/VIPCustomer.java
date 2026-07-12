// Inheritance: VIPCustomer inherits from Customer

public class VIPCustomer extends Customer {

    private double discountRate; // e.g., 0.15 for 15% discount

    public VIPCustomer(String customerId, String name, double discountRate) {
        super(customerId, name);
        this.discountRate = discountRate;
    }

    // Method Overriding: VIP customers get their unique discount applied
    @Override
    public double calculateTotal(double rawAmount) {
        double discountAmount = rawAmount * discountRate;
        return rawAmount - discountAmount;
    }
}
