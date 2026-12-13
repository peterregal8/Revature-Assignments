package com.banking;

import com.banking.operations.BankingOperations;
import com.banking.utility.InputUtility;

public class Main {

	public static void main(String[] args) {
		
		BankingOperations bo = new BankingOperations();
		
		int choice = 0;
		
		while (true) {
			System.out.println("=========================");
			System.out.println("BANKING MANAGEMENT SYSTEM");
			System.out.println("=========================");
			
			System.out.println("");
			System.out.println("1. Create Customer");
			System.out.println("2. Create Bank Account");
			System.out.println("3. View Customer Details");
			System.out.println("4. Deposit Money");
			System.out.println("5. Withdraw Money");
			System.out.println("6. Check Account Balance");
			System.out.println("7. Transfer Money");
			System.out.println("8. View Transaction History");
			System.out.println("9. Exit");
			
			System.out.println("");
			
			choice = InputUtility.getIntRangeInput("Enter your choice: ", 1, 9);
			
			switch (choice) {
				case 1:
					bo.createCustomer();
					break;
					
				case 2:
					bo.createBankAccount();
					break;
					
				case 3:
					bo.viewCustomerDetails();
					break;
					
				case 4:
					bo.depositMoney();
					break;
					
				case 5:
					bo.withdrawMoney();
					break;
					
				case 6:
					bo.checkAccountBalance();
					break;
					
				case 7:
					bo.transferMoney();
					break;
					
				case 8:
					bo.viewTransactionHistory();
					break;
					
				case 9:
					System.out.println("Thank you for using our banking system! Goodbye.");
					return;
				}
			}
			
		}

}
