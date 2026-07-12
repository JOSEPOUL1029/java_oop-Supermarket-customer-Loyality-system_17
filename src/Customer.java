// Encapsulation: private fields with public getters/methods

public class Customer {

    private String customerId;
    private String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    // Base method to calculate the purchase amount
    public double calculateTotal(double rawAmount) {
        return rawAmount;
    }
}
