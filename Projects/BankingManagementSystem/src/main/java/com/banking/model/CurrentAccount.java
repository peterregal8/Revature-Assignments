package com.banking.model;

import java.math.BigDecimal;
import java.sql.Date;

public class CurrentAccount extends Account {
	
	private String type = "Current";

	public CurrentAccount(int customerId, Date createdDate) {
		super(customerId, createdDate);
		setBalance(BigDecimal.ZERO);
	}
	
	@Override
	public String getType() {
		return type;
	}
	
	
}
