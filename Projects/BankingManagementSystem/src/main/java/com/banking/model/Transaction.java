package com.banking.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Transaction {

	private int transactionId;
	private long accountNumber;
	private String transactionType;
	private BigDecimal amount;
	private String transactionReference;
	private String transactionDirection;
	private Timestamp transactionDate;
	
	public Transaction(long accountNumber, String transactionType, BigDecimal amount, Timestamp transactionDate) {
		this.accountNumber = accountNumber;
		this.transactionType = transactionType;
		this.amount = amount;
		this.transactionDate = transactionDate;
		this.transactionReference = null;
		this.transactionDirection = null;
	}
	
	public Transaction(long accountNumber, String transactionType, BigDecimal amount, String transactionReference, String transactionDirection, Timestamp transactionDate) {
		this.accountNumber = accountNumber;
		this.transactionType = transactionType;
		this.amount = amount;
		this.transactionDate = transactionDate;
		this.transactionReference = transactionReference;
		this.transactionDirection = transactionDirection;
	}
	
	
	
	public String getTransactionDirection() {
		return transactionDirection;
	}

	public void setTransactionDirection(String transactionDirection) {
		this.transactionDirection = transactionDirection;
	}

	public int getTransactionId() {
		return transactionId;
	}



	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}



	public long getAccountNumber() {
		return accountNumber;
	}



	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}



	public String getTransactionType() {
		return transactionType;
	}



	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}



	public BigDecimal getAmount() {
		return amount;
	}



	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}



	public String getTransactionReference() {
		return transactionReference;
	}



	public void setTransactionReference(String transactionReference) {
		this.transactionReference = transactionReference;
	}



	public Timestamp getTransactionDate() {
		return transactionDate;
	}



	public void setTransactionDate(Timestamp transactionDate) {
		this.transactionDate = transactionDate;
	}



	public void displayTransaction() {
	    String type = transactionType == null ? "" : transactionType;

	    if ("TRANSFER".equalsIgnoreCase(type)
	            && transactionDirection != null
	            && !transactionDirection.trim().isEmpty()) {
	        type = "TRANSFER (" + transactionDirection.trim().toUpperCase() + ")";
	    }

	    String reference = "-";
	    if (transactionReference != null
	            && !transactionReference.trim().isEmpty()) {
	        reference = transactionReference.trim();
	    }

	    String date = transactionDate == null ? "-" : transactionDate.toString();

	    System.out.printf(
	        "| %-24s | %-15s | %14s | %-12s |%n",
	        date,
	        type,
	        String.format("$%.2f", amount),
	        reference
	    );
	}
}
