public class SavingsAccount extends Account {
    String bankName = "Savings Bank";

    private double interestRate = 5.0;

    public SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn from Savings Account: " + amount);
        } else {
            System.out.println("Insufficient balance in Savings Account");
        }
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("\nSavings Account Details");
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Balance: " + getBalance());
        System.out.println("Bank Name: " + bankName);
        System.out.println("Parent Bank Name: " + super.bankName);
    }

    @Override
    public void calculateInterest() {
        double interest = getBalance() * interestRate / 100;
        System.out.println("Savings Account Interest: " + interest);
    }
}
