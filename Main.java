public class Main {
    public static void main(String[] args) {

        Customer customer = new Customer(101, "Hari", "9876543210");

        System.out.println("Customer Details");
        System.out.println("Customer ID: " + customer.getCustomerId());
        System.out.println("Name: " + customer.getName());
        System.out.println("Phone: " + customer.getPhoneNumber());

        Account savings = new SavingsAccount(1001, 10000);
        Account current = new CurrentAccount(2001, 15000);

        // Polymorphism
        savings.deposit(2000);
        savings.withdraw(3000);
        savings.calculateInterest();
        savings.displayAccountDetails();

        current.deposit(5000.50);
        current.withdraw(18000);
        current.calculateInterest();
        current.displayAccountDetails();
    }
}
