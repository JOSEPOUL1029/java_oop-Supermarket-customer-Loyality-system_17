// Inheritance: RegularCustomer inherits from Customer

public class RegularCustomer extends Customer {

    public RegularCustomer(String customerId, String name) {
        super(customerId, name);
    }

    // Method Overriding: Regular customers pay the standard flat bill
    @Override
    public double calculateTotal(double rawAmount) {
        return rawAmount;
    }
}
