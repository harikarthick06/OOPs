public abstract class Account implements BankService {
    private int accountNumber;
    private double balance;

    String bankName = "General Bank";

    public Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    // Method Overloading
    public void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited integer amount: " + amount);
    }

    // Method Overloading
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited double amount: " + amount);
    }

    // BankService methods that concrete accounts must implement
    public abstract void withdraw(double amount);

    public abstract void displayAccountDetails();

    public abstract void calculateInterest();
}
