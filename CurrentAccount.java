public class CurrentAccount extends Account {
    String bankName = "Current Bank";

    public CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        double overdraftLimit = 5000;

        if (amount <= getBalance() + overdraftLimit) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn from Current Account: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("\nCurrent Account Details");
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Balance: " + getBalance());
        System.out.println("Bank Name: " + bankName);
        System.out.println("Parent Bank Name: " + super.bankName);
    }

    @Override
    public void calculateInterest() {
        System.out.println("Current Account does not provide interest");
    }
}
