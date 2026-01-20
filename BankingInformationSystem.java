// Importing required classes for input handling and data storage
import java.util.Scanner;
import java.util.ArrayList;

// Main class – this is the entry point of the program
public class BankingInformationSystem {

    // -------------------- ACCOUNT CLASS --------------------
    // This class represents a single bank account
    static class Account {

        // Variable to store account number
        private int accountNumber;

        // Variable to store account holder name
        private String accountHolder;

        // Variable to store account balance
        private double balance;

        // Constructor to initialize account details
        public Account(int accountNumber, String accountHolder, double balance) {
            this.accountNumber = accountNumber;   // Assign account number
            this.accountHolder = accountHolder;   // Assign account holder name
            this.balance = balance;               // Assign initial balance
        }

        // Method to return account number
        public int getAccountNumber() {
            return accountNumber;
        }

        // Method to deposit amount into account
        public void deposit(double amount) {

            // Check if deposit amount is valid
            if (amount > 0) {
                balance = balance + amount;   // Add amount to balance
                System.out.println("Deposit successful.");
                System.out.println("Updated Balance: " + balance);
            } else {
                // Display error message for invalid input
                System.out.println("Invalid deposit amount.");
            }
        }

        // Method to withdraw amount from account
        public void withdraw(double amount) {

            // Check for valid withdrawal amount and sufficient balance
            if (amount > 0 && amount <= balance) {
                balance = balance - amount;   // Deduct amount from balance
                System.out.println("Withdrawal successful.");
                System.out.println("Remaining Balance: " + balance);
            } else {
                // Display error message if balance is insufficient
                System.out.println("Insufficient balance or invalid amount.");
            }
        }

        // Method to display account details
        public void displayAccountDetails() {
            System.out.println("Account Number : " + accountNumber);
            System.out.println("Account Holder : " + accountHolder);
            System.out.println("Account Balance: " + balance);
        }
    }

    // -------------------- BANK CLASS --------------------
    // This class manages multiple bank accounts
    static class Bank {

        // ArrayList to store multiple account objects
        private ArrayList<Account> accounts = new ArrayList<>();

        // Method to create a new account
        public void createAccount(int accNo, String name, double balance) {

            // Create new Account object
            Account newAccount = new Account(accNo, name, balance);

            // Add account to ArrayList
            accounts.add(newAccount);

            // Confirmation message
            System.out.println("Account created successfully.");
        }

        // Method to find an account using account number
        public Account findAccount(int accNo) {

            // Loop through all accounts
            for (Account acc : accounts) {

                // Check if account number matches
                if (acc.getAccountNumber() == accNo) {
                    return acc;   // Return account if found
                }
            }

            // Return null if account not found
            return null;
        }
    }

    // -------------------- MAIN METHOD --------------------
    // Program execution starts from here
    public static void main(String[] args) {

        // Create Bank object
        Bank bank = new Bank();

        // Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // Infinite loop to keep program running until user exits
        while (true) {

            // Display menu options
            System.out.println("\n------ Banking Information System ------");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. View Account Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            // Read user choice
            int choice = sc.nextInt();

            // Switch case to handle user selection
            switch (choice) {

                // Case 1: Create new account
                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    sc.nextLine(); // Consume newline

                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    // Call method to create account
                    bank.createAccount(accNo, name, balance);
                    break;

                // Case 2: Deposit money
                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    // Find account
                    Account depositAccount = bank.findAccount(accNo);

                    if (depositAccount != null) {
                        System.out.print("Enter deposit amount: ");
                        double amount = sc.nextDouble();

                        // Call deposit method
                        depositAccount.deposit(amount);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                // Case 3: Withdraw money
                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    // Find account
                    Account withdrawAccount = bank.findAccount(accNo);

                    if (withdrawAccount != null) {
                        System.out.print("Enter withdrawal amount: ");
                        double amount = sc.nextDouble();

                        // Call withdraw method
                        withdrawAccount.withdraw(amount);
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                // Case 4: View account details
                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.nextInt();

                    // Find account
                    Account viewAccount = bank.findAccount(accNo);

                    if (viewAccount != null) {
                        viewAccount.displayAccountDetails();
                    } else {
                        System.out.println("Account not found.");
                    }
                    break;

                // Case 5: Exit application
                case 5:
                    System.out.println("Thank you for using Banking Information System.");
                    sc.close();       // Close scanner
                    System.exit(0);   // Terminate program

                // Default case for invalid input
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
