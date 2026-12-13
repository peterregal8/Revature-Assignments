package com.banking.operations;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.banking.BankOperations;
import com.banking.database.DBConnection;
import com.banking.exception.DatabaseOperationException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.Account;
import com.banking.model.CurrentAccount;
import com.banking.model.Customer;
import com.banking.model.SavingsAccount;
import com.banking.model.Transaction;
import com.banking.utility.InputUtility;

public class BankingOperations implements BankOperations {
	
	DBConnection db;
	
	public BankingOperations() {
		this(new DBConnection());
	}

	public BankingOperations(DBConnection db) {
		this.db = db;
	}
	

	@Override
	public void createCustomer() {
		
		String customerName = InputUtility.getNameInput("Enter customer name: ");
		String customerEmail = InputUtility.getEmailInput("Enter customer email: ");
		String customerPhone = InputUtility.getPhoneInput("Enter customer phone number: ");
		
		Customer customerObj = new Customer(customerName, customerEmail, customerPhone);
		try {
			if (db.insertCustomer(customerObj)) {
				System.out.println("Customer created successfully! Customer ID: " + customerObj.getCustomerId());
			} else {
				System.out.println("Customer could not be created. Please try again.");
			}
		} catch (DatabaseOperationException e) {
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void createBankAccount() {
		
		int customerId = InputUtility.getPositiveIntInput("Enter customer ID: ");
		ArrayList<String> accountChoices = new ArrayList<>(Arrays.asList("Savings", "Current"));
		String accountType = InputUtility.getStringChoiceInput("Select account type (Savings | Current): ", accountChoices);
		
		try {
			db.getCustomerByID(customerId);
		} catch (InvalidAccountException e) {
			System.out.println(e.getMessage());
			return;
		}
		
		Account accountObj;
		if (accountType.equals("Savings")) {
			accountObj = new SavingsAccount(customerId, Date.valueOf(LocalDate.now()));
		} else {
			accountObj = new CurrentAccount(customerId, Date.valueOf(LocalDate.now()));
		}
		try {
			if (db.insertAccount(accountObj)) {
				System.out.println("Account created successfully! Account number: " + accountObj.getAccountNumber());
			} else {
				System.out.println("Account could not be created. Please try again.");
			}
		} catch (DatabaseOperationException e) {
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void viewCustomerDetails() {
		
		int customerId = InputUtility.getPositiveIntInput("Enter customer ID: ");
		
		try {
			Customer customerObj = db.getCustomerByID(customerId);
			
			customerObj.printCustomerDetails();
			
			List<Account> allAccounts = db.getAllAccounts();
			List<Account> customerAccounts = allAccounts.stream()
								.filter(a -> a.getCustomerId() == customerObj.getCustomerId())
								.toList();
			
			if (customerAccounts.isEmpty()) {
				System.out.println("\nNo accounts for this customer yet");
				return;
			}
			System.out.println("\nAssociated accounts:");
			customerAccounts.forEach(Account::displayDetails);
		} catch (InvalidAccountException e) {
			System.out.println(e.getMessage());
			return;
		}
		
	}

	@Override
	public void depositMoney() {
		
		long accountNumber = InputUtility.getPositiveLongInput("Enter account number: ");
		BigDecimal amount = InputUtility.getBigDecimalInput("Enter deposit amount: ");
		
		try {
			Account accountObj = db.getAccountByNumber(accountNumber);
			db.deposit(accountObj, amount);
			System.out.println("Deposit successful! New balance: $" + accountObj.getBalance());
		} catch (InvalidAccountException | InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
	}
	
	@Override
	public void withdrawMoney() {
		
		long accountNumber = InputUtility.getPositiveLongInput("Enter account number: ");
		BigDecimal amount = InputUtility.getBigDecimalInput("Enter withdraw amount: ");
		
		try {
			Account accountObj = db.getAccountByNumber(accountNumber);
			db.withdraw(accountObj, amount);
			System.out.println("Withdrawal successful! New balance: $" + accountObj.getBalance());
		} catch (InvalidAccountException | InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void checkAccountBalance() {
		
		long accountNumber = InputUtility.getPositiveLongInput("Enter account number: ");
		
		Account accountObj = null;
		try {
			accountObj = db.getAccountByNumber(accountNumber);
		} catch (InvalidAccountException e) {
			System.out.println(e.getMessage());
			return;
		}
		
		System.out.println("Account balance for account #"+ accountNumber + ": $" + accountObj.getBalance());
		
	}

	@Override
	public void transferMoney() {
		
		long senderNumber = InputUtility.getPositiveLongInput("Enter sender account number: ");
		long receiverNumber = InputUtility.getPositiveLongInput("Enter receiver account number: ");
		BigDecimal transferAmount = InputUtility.getBigDecimalInput("Enter transfer amount: ");
		
		try {
			Account senderAccountObj = db.getAccountByNumber(senderNumber);
			Account receiverAccountObj = db.getAccountByNumber(receiverNumber);
			if (senderNumber == receiverNumber) {
				System.out.println("Sender and receiver accounts cannot be the same");
				return;
			}
			db.transfer(senderAccountObj, receiverAccountObj, transferAmount);
			System.out.println("Transfer successful! Sent $" + transferAmount
				+ " from account " + senderNumber + " to account " + receiverNumber);
		} catch (InvalidAccountException | InsufficientBalanceException e) {
			System.out.println(e.getMessage());
		} catch (IllegalStateException e) {
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void viewTransactionHistory() {
	    long accountNumber =
	        InputUtility.getPositiveLongInput("Enter account number: ");

	    Account account;
	    try {
	        account = db.getAccountByNumber(accountNumber);
	    } catch (InvalidAccountException e) {
	        System.out.println(e.getMessage());
	        return;
	    }

	    List<Transaction> transactions =
	        db.getAllTransactionsForAccount(account);

	    if (transactions.isEmpty()) {
	        System.out.println("No transactions for this account yet");
	        return;
	    }

	    BigDecimal totalDeposited = transactions.stream()
	        .filter(t -> "DEPOSIT".equalsIgnoreCase(t.getTransactionType()))
	        .map(Transaction::getAmount)
	        .reduce(BigDecimal.ZERO, BigDecimal::add);

	    BigDecimal totalWithdrawn = transactions.stream()
	        .filter(t -> "WITHDRAWAL".equalsIgnoreCase(t.getTransactionType()))
	        .map(Transaction::getAmount)
	        .reduce(BigDecimal.ZERO, BigDecimal::add);

	    long incomingTransfers = transactions.stream()
	        .filter(t -> "TRANSFER".equalsIgnoreCase(t.getTransactionType()))
	        .filter(t -> "IN".equalsIgnoreCase(t.getTransactionDirection()))
	        .count();

	    long outgoingTransfers = transactions.stream()
	        .filter(t -> "TRANSFER".equalsIgnoreCase(t.getTransactionType()))
	        .filter(t -> "OUT".equalsIgnoreCase(t.getTransactionDirection()))
	        .count();

	    BigDecimal incomingTransferAmount = transactions.stream()
	        .filter(t -> "TRANSFER".equalsIgnoreCase(t.getTransactionType()))
	        .filter(t -> "IN".equalsIgnoreCase(t.getTransactionDirection()))
	        .map(Transaction::getAmount)
	        .reduce(BigDecimal.ZERO, BigDecimal::add);

	    BigDecimal outgoingTransferAmount = transactions.stream()
	        .filter(t -> "TRANSFER".equalsIgnoreCase(t.getTransactionType()))
	        .filter(t -> "OUT".equalsIgnoreCase(t.getTransactionDirection()))
	        .map(Transaction::getAmount)
	        .reduce(BigDecimal.ZERO, BigDecimal::add);

	    BigDecimal netChange =
	        totalDeposited
	            .add(incomingTransferAmount)
	            .subtract(totalWithdrawn)
	            .subtract(outgoingTransferAmount);

	    System.out.println(
	        "\n=========== Transaction Summary for Account #"
	        + accountNumber + " ===========");
	    System.out.println("Total deposited: $" + (totalDeposited.add(incomingTransferAmount)));
	    System.out.println("Total withdrawn: $" + (totalWithdrawn.add(outgoingTransferAmount)));
	    System.out.println("Incoming transfers: " + incomingTransfers
	        + " (Total: $" + incomingTransferAmount + ")");
	    System.out.println("Outgoing transfers: " + outgoingTransfers
	        + " (Total: $" + outgoingTransferAmount + ")");
	    System.out.println("Net change in balance: $" + netChange);

	    System.out.println(
	        "\n=========== Transaction Details for Account #"
	        + accountNumber + " ===========");
	    transactions.forEach(Transaction::displayTransaction);
	}


	
}