import javax.swing.*;

// Main class for the Bank Account Application
public class BankAccountApp {
	
	
    public static void main(String[] args) {
    	
    	// Asks the user to enter a starting balance for the bank account
        String input = JOptionPane.showInputDialog("Enter starting balance:");
        double startingBalance = Double.parseDouble(input);

        
        // Creates a new bank account with the users set balance
        BankAccount account = new BankAccount(startingBalance);
        
        
        // Starts the GUI
        new BankAccountGUI(account);
    }
}




