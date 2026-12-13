package com.banking.model;

import java.math.BigDecimal;
import java.sql.Date;

import com.banking.utility.AccountNumberGenerator;

public abstract class Account {
	
	private long accountNumber;
	private int customerId;
	private BigDecimal balance;
	private Date createdDate;
	
	public Account(int customerId, Date createdDate) {
		this.accountNumber = AccountNumberGenerator.generateAccountNumber();
		this.customerId = customerId;
		this.createdDate = createdDate;
	}
	
	public abstract String getType();


	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}


	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}


	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}


	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public int getCustomerId() {
		return customerId;
	}

	public Date getCreatedDate() {
		return createdDate;
	}
	
	public BigDecimal getBalance() {
		return balance;
	}
	
	public void displayDetails() {
		System.out.printf(
		        "| %-10s | %-15s | %-9s | %12s |",
		        accountNumber,
		        getType() + " account",
		        createdDate,
		        String.format("$%.2f", balance)
		 
		    );
		System.out.println();
	}
	
	
}
