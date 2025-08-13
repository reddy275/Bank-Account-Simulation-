package BankAccountSimulation;

import java.util.ArrayList;

public class account {
	private String accountHolder;
	private double balance;
	private ArrayList<String> transactionHistory;

	public account(String accountHolder, double initialBalance) {
		this.accountHolder = accountHolder;
		this.balance = initialBalance;
		this.transactionHistory = new ArrayList<>();
		transactionHistory.add("Account created with balance: " + initialBalance);
	}

	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			transactionHistory.add("Deposited: " + amount + " | New Balance: " + balance);
			System.out.println("Deposit successful! New balance: " + balance);
		} else {
			System.out.println("Invalid deposit amount.");
		}
	}

	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance -= amount;
			transactionHistory.add("Withdrew: " + amount + " | New Balance: " + balance);
			System.out.println("Withdrawal successful! New balance: " + balance);
		} else {
			System.out.println("Insufficient funds or invalid amount.");
		}
	}

	public void checkBalance() {
		System.out.println("Current balance: " + balance);
	}

	public void printTransactionHistory() {
		System.out.println("\nTransaction History:");
		for (String record : transactionHistory) {
			System.out.println(record);
		}
	}

}
