// Bank Account class for logic and methods for the Bank Application
public class BankAccount {
    private double balance;

    
    // Constructor; Initialize account with a starting balance
    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    
    
    // Returns balance
    public double getBalance() {
        return balance;
    }

    
    
    // Adds money to the account / deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    
    
    // Subtract money from the account / withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}

