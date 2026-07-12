
public class Main {

    public static void main(String[] args) {
        // Raw transaction bill total before tier discounts are applied
        double purchaseBill = 280000.00;

        // Runtime Polymorphism: Storing child subclass instances in base type variables
        Customer customer1 = new RegularCustomer("REG-404", "DANIEL HERMON");
        Customer customer2 = new VIPCustomer("VIP-777", "JOSEPH PAUL", 0.15); // 15% VIP discount
       // This is optional for the better looking for the program 
        System.out.println("====== Supermarket Checkout ======");
        System.out.println("Initial Item Subtotal: TZS" + purchaseBill + "\n");

        // Dynamic Method Binding determines which calculateTotal method executes at runtime
        System.out.println("Customer: " + customer1.getName() + customer1.getCustomerId());
        System.out.println("Final Amount Payable: TZS" + customer1.calculateTotal(purchaseBill));
        System.out.println("----------------------------------");

        System.out.println("Customer: " + customer2.getName()+ customer2.getCustomerId());
        System.out.println("Final Amount Payable (Discount Applied): TZS" + customer2.calculateTotal(purchaseBill));
        System.out.println("----------------------------------");
    }
}
