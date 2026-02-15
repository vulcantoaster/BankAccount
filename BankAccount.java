public class BankAccount {
    private String firstName;
    private String lastName;
    private int accountID;
    protected double balance; // Protected so subclasses can access it easily

    // Constructor: initialize balance to zero
    public BankAccount() {
        this.balance = 0.0;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdrawal(double amount) {
        balance -= amount;
    }

    // Setters and Getters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getFirstName() { return firstName; }

    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getLastName() { return lastName; }

    public void setAccountID(int accountID) { this.accountID = accountID; }
    public int getAccountID() { return accountID; }

    public double getBalance() { return balance; }

    public void accountSummary() {
        System.out.println("Account ID: " + accountID);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.printf("Balance: $%.2f%n", balance);
    }
}