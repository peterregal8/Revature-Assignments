package com.banking.utility;

import java.util.Random;

public class AccountNumberGenerator {

	private static final long nextAccountNumber = 1000000000L;
	private static final Random random = new Random();
	
	public static long generateAccountNumber() {
		return nextAccountNumber + (long) (random.nextDouble() * 9 * nextAccountNumber);
	}
}
