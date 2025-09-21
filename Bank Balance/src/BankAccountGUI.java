import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Class for the graphical interface
public class BankAccountGUI extends JFrame {

	
    private BankAccount account;		// Bank Account
    private JLabel balanceLabel;		// Displays current balance
    private JTextField amountField;		// A text field for users to enter amount

    
    // Constructor to set up components
    public BankAccountGUI(BankAccount account) {
        this.account = account;

        // Creating the main panel with 3 rows, 2 columns, and 5 spacing
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));

        
        // Displays the current balance
        panel.add(new JLabel("Current Balance:"));
        balanceLabel = new JLabel("$" + account.getBalance());
        panel.add(balanceLabel);

        
        // Text field for users to enter an amount for deposit or withdraw
        panel.add(new JLabel("Enter Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        
        // Adding a deposit button
        JButton depositButton = new JButton("Deposit");
        panel.add(depositButton);

        
        // Adding a withdraw button
        JButton withdrawButton = new JButton("Withdraw");
        panel.add(withdrawButton);

        
        // ActionListener for Deposit
        depositButton.addActionListener(e -> {
            double amount = Double.parseDouble(amountField.getText());
            account.deposit(amount);
            updateBalance();
        });

        
        // ActionListener for Withdraw
        withdrawButton.addActionListener(e -> {
            double amount = Double.parseDouble(amountField.getText());
            account.withdraw(amount);
            updateBalance();
        });

        
        // Add panel to frame
        add(panel);
        setTitle("Bank Balance App"); 	// Title for the window
        setSize(300, 150);				// The window size
        setLocationRelativeTo(null);	// Center the window

        
        // Shows the final balance when the window is closed
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
            	// Shows the final balance in a new pop up window
                JOptionPane.showMessageDialog(null, "Final balance: $" + account.getBalance());
                dispose(); // closes the window
            }
        });

        setVisible(true);
    }

    
    // Updates the balance and clears the text / input field
    private void updateBalance() {
        balanceLabel.setText("$" + account.getBalance());
        amountField.setText(""); // Clears text
    }
}


