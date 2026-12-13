package com.banking.utility;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;

public class AccountNumberGeneratorTest {

    @RepeatedTest(20)
    @DisplayName("Generated account numbers remain in the supported range")
    void generateAccountNumber_staysInRange() {
        // Branch: Random account-number generation is exercised repeatedly.
        long accountNumber = AccountNumberGenerator.generateAccountNumber();

        assertTrue(accountNumber >= 1_000_000_000L);
        assertTrue(accountNumber < 10_000_000_000L);
    }
}