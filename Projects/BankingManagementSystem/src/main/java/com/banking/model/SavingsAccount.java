package com.banking.model;

import java.math.BigDecimal;
import java.sql.Date;

public class SavingsAccount extends Account {
	
	private static final double MIN_BALANCE = 100;
	
	private String type = "Savings";

	public SavingsAccount(int customerId, Date createdDate) {
		super(customerId, createdDate);
		setBalance(BigDecimal.valueOf(MIN_BALANCE));
	}
	
	
	@Override
	public String getType() {
		return type;
	}


	public static double getMinBalance() {
		return MIN_BALANCE;
	}

	
	
}
