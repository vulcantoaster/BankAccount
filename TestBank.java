import java.util.Scanner;

public class TestBank {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);
        
        // Create the CheckingAccount object
        CheckingAccount myAccount = new CheckingAccount();
        
        System.out.println("--- Account Creation ---");
        
        // Setting attributes using Scanner and Setters
        System.out.print("Enter First Name: ");
        myAccount.setFirstName(input.nextLine());
        
        System.out.print("Enter Last Name: ");
        myAccount.setLastName(input.nextLine());
        
        System.out.print("Enter Account ID: ");
        myAccount.setAccountID(input.nextInt());
        
        System.out.print("Enter Interest Rate: ");
        myAccount.setInterestRate(input.nextDouble());

        // Perform a deposit to start
        System.out.print("Enter initial deposit amount: ");
        myAccount.deposit(input.nextDouble());

        // Show the summary
        System.out.println("\n--- Account Summary ---");
        myAccount.displayAccount();

        // Test the withdrawal/overdraft logic
        System.out.print("\nEnter amount to withdraw: ");
        double withdrawAmt = input.nextDouble();
        myAccount.processWithdrawal(withdrawAmt);

        System.out.println("\n--- Final Status ---");
        myAccount.displayAccount();
        
        // Close the scanner
        input.close();
    }
}