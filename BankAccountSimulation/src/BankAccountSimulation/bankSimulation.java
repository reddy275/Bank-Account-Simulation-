package BankAccountSimulation;

import java.util.Scanner;

public class bankSimulation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter account holder name: ");
		String name = sc.nextLine();

		System.out.print("Enter initial balance: ");
		double initialBalance = sc.nextDouble();

		account account = new account(name, initialBalance);

		int choice;
		do {
			System.out.println("\n=== Bank Menu ===");
			System.out.println("1. Deposit");
			System.out.println("2. Withdraw");
			System.out.println("3. Check Balance");
			System.out.println("4. Transaction History");
			System.out.println("5. Exit");
			System.out.print("Enter choice: ");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Enter deposit amount: ");
				double depositAmount = sc.nextDouble();
				account.deposit(depositAmount);
				break;
			case 2:
				System.out.print("Enter withdrawal amount: ");
				double withdrawAmount = sc.nextDouble();
				account.withdraw(withdrawAmount);
				break;
			case 3:
				account.checkBalance();
				break;
			case 4:
				account.printTransactionHistory();
				break;
			case 5:
				System.out.println("Exiting. Thank you for banking with us!");
				break;
			default:
				System.out.println("Invalid choice, try again.");
			}
		} while (choice != 5);

		sc.close();
	}
}
