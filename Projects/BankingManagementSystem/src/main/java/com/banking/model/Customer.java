package com.banking.model;

public class Customer {

	private int customerId;
	private String customerName;
	private String email;
	private String phone;
	
	
	public Customer(String name, String email, String phone) {
		
		this.customerName = name;
		this.email = email;
		this.phone = phone;
	}

	
	
	public int getCustomerId() {
		return customerId;
	}

	

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}



	public String getCustomerName() {
		return customerName;
	}



	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getPhone() {
		return phone;
	}



	public void setPhone(String phone) {
		this.phone = phone;
	}

	
	public void printCustomerDetails() {
		System.out.println("Customer details for ID " + customerId
						 +  ":\nName: " + customerName
						 +  " | Email: " + email
						 +  " | Phone: " + phone);
	}
	
	
}
