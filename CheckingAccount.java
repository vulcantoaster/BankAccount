public class CheckingAccount extends BankAccount {
    private double interestRate;

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void processWithdrawal(double amount) {
        // Perform the withdrawal
        super.withdrawal(amount);

        // Check for overdraft
        if (this.balance < 0) {
            this.balance -= 30.00; // Apply $30 fee
            System.out.println("Warning: Overdraft occurred. A $30.00 fee has been assessed.");
        }
    }

    public void displayAccount() {
        super.accountSummary();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}