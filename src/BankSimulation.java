import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat; // Import for better currency formatting

// Class to represent a single transaction
class Transaction {
	private String type; // "Deposit" or "Withdraw"
	private double amount;
	private double balanceAfter;

	// DecimalFormat for currency display
	private static final DecimalFormat df = new DecimalFormat("₹#,##0.00");

	public Transaction(String type, double amount, double balanceAfter) {
		this.type = type;
		this.amount = amount;
		this.balanceAfter = balanceAfter;
	}

	@Override
	public String toString() {
		return type + " of " + df.format(amount) + " | Balance after: " + df.format(balanceAfter);
	}
}

// Class to represent a Bank Account
class Account {
	private String accountNumber;
	private String accountHolder;
	private double balance;
	private List<Transaction> history;

	// DecimalFormat for currency display
	private static final DecimalFormat df = new DecimalFormat("₹#,##0.00");

	public Account(String accountNumber, String accountHolder, double initialBalance) {
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = initialBalance;
		this.history = new ArrayList<>();
		System.out.println("Account created for " + accountHolder + " with initial balance " + df.format(initialBalance));
	}
	
	

	// Deposit method
	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			history.add(new Transaction("Deposit", amount, balance));
			System.out.println("Deposited " + df.format(amount) + " successfully.");
		}
		else {
			System.out.println("Deposit amount must be positive.");
		}
	}
	
	

	// Withdraw method
	public void withdraw(double amount) {
		if (amount > 0 && balance >= amount) {
			balance -= amount;
			history.add(new Transaction("Withdraw", amount, balance));
			System.out.println("Withdrew " + df.format(amount) + " successfully.");
		} 
		else if (amount <= 0) {
			System.out.println("Withdrawal amount must be positive.");
		} 
		else {
			System.out.println("Insufficient funds for withdrawal.");
		}
	}
	
	

	// Get current balance
	public double getBalance() {
		return balance;
	}

	// Print all transactions
	public void printTransactionHistory() {
		System.out.println("\n=== Transaction History for " + accountHolder + " ===");
		if (history.isEmpty()) {
			System.out.println("No transactions yet.");
		} 
		else {
			for (Transaction t : history) 
			{
				System.out.println(t);
			}
		}
		System.out.println("Current Balance: " + df.format(balance));
	}
}



// Main class to simulate the bank operations
public class BankSimulation {
	public static void main(String[] args) {
		// Create a new bank account with initial balance in INR
		Account acc = new Account("123456", "Priya Sharma", 5000); // Changed initial balance

		// Perform operations in INR
		acc.deposit(2000);
		acc.withdraw(1500);
		acc.withdraw(7000); // Should print insufficient funds
		acc.deposit(10000);

		// Display all transactions
		acc.printTransactionHistory();
	}
}