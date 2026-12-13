package com.banking.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ModelTest {

    private final PrintStream originalOut = System.out;

    @AfterEach
    void restoreOutput() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("Savings account initializes the savings balance and type")
    void savingsAccount_initializesDefaults() {
        // Branch: SavingsAccount constructor sets the savings balance.
        Date date = Date.valueOf("2026-12-09");
        SavingsAccount account = new SavingsAccount(7, date);

        assertEquals("Savings", account.getType());
        assertEquals(0, account.getBalance().compareTo(BigDecimal.valueOf(100)));
        assertEquals(7, account.getCustomerId());
        assertEquals(date, account.getCreatedDate());
        assertTrue(account.getAccountNumber() >= 1_000_000_000L);
    }

    @Test
    @DisplayName("Current account initializes a zero balance and current type")
    void currentAccount_initializesDefaults() {
        // Branch: CurrentAccount constructor sets the current-account balance.
        Date date = Date.valueOf("2026-12-09");
        CurrentAccount account = new CurrentAccount(8, date);

        assertEquals("Current", account.getType());
        assertEquals(BigDecimal.ZERO, account.getBalance());
        assertEquals(8, account.getCustomerId());
        assertEquals(date, account.getCreatedDate());
    }

    @Test
    @DisplayName("Account setters update all mutable account fields")
    void account_settersUpdateFields() {
        // Branch: Account mutable setter methods are exercised.
        Account account = new CurrentAccount(1, Date.valueOf("2026-12-09"));
        Date newDate = Date.valueOf("2027-01-01");

        account.setAccountNumber(123456789012L);
        account.setCustomerId(42);
        account.setCreatedDate(newDate);
        account.setBalance(new BigDecimal("321.45"));

        assertEquals(123456789012L, account.getAccountNumber());
        assertEquals(42, account.getCustomerId());
        assertEquals(newDate, account.getCreatedDate());
        assertEquals(new BigDecimal("321.45"), account.getBalance());
    }

    @Test
    @DisplayName("Customer getters and setters preserve customer information")
    void customer_gettersAndSetters() {
        // Branch: Customer constructor, setters, and getters are exercised.
        Customer customer = new Customer("Peter", "peter@example.com", "123-456-7890");
        customer.setCustomerId(99);
        customer.setCustomerName("John");
        customer.setEmail("john@example.com");
        customer.setPhone("987-654-3210");

        assertEquals(99, customer.getCustomerId());
        assertEquals("John", customer.getCustomerName());
        assertEquals("john@example.com", customer.getEmail());
        assertEquals("987-654-3210", customer.getPhone());
    }

    @Test
    @DisplayName("Customer details print a complete formatted message")
    void customer_printCustomerDetails() {
        // Branch: Customer detail output is produced.
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        Customer customer = new Customer("Peter", "peter@example.com", "123-456-7890");
        customer.setCustomerId(12);

        customer.printCustomerDetails();

        String text = output.toString();
        assertTrue(text.contains("Customer details for ID 12"));
        assertTrue(text.contains("Peter"));
        assertTrue(text.contains("peter@example.com"));
        assertTrue(text.contains("123-456-7890"));
    }

    @Test
    @DisplayName("Transaction four-argument constructor initializes optional fields as null")
    void transaction_fourArgumentConstructor() {
        // Branch: Basic Transaction constructor leaves reference and direction unset.
        Timestamp timestamp = Timestamp.valueOf("2026-12-09 10:30:00");
        Transaction transaction = new Transaction(1234L, "DEPOSIT", new BigDecimal("50.00"), timestamp);

        assertEquals(1234L, transaction.getAccountNumber());
        assertEquals("DEPOSIT", transaction.getTransactionType());
        assertEquals(new BigDecimal("50.00"), transaction.getAmount());
        assertEquals(timestamp, transaction.getTransactionDate());
        assertNull(transaction.getTransactionReference());
        assertNull(transaction.getTransactionDirection());
    }

    @Test
    @DisplayName("Transaction six-argument constructor stores reference and direction")
    void transaction_sixArgumentConstructor() {
        // Branch: Full Transaction constructor stores transfer metadata.
        Timestamp timestamp = Timestamp.valueOf("2026-12-09 10:30:00");
        Transaction transaction = new Transaction(1234L, "TRANSFER", new BigDecimal("25.00"),
            "TR-ABC123", "OUT", timestamp);

        assertEquals("TR-ABC123", transaction.getTransactionReference());
        assertEquals("OUT", transaction.getTransactionDirection());
        assertEquals(timestamp, transaction.getTransactionDate());
    }

    @Test
    @DisplayName("Transaction setters update all mutable fields")
    void transaction_settersUpdateFields() {
        // Branch: All Transaction setters are exercised.
        Transaction transaction = new Transaction(1L, "DEPOSIT", BigDecimal.TEN,
            Timestamp.valueOf("2026-12-09 10:30:00"));
        Timestamp timestamp = Timestamp.valueOf("2027-01-01 12:00:00");

        transaction.setTransactionId(5);
        transaction.setAccountNumber(99L);
        transaction.setTransactionType("WITHDRAWAL");
        transaction.setAmount(new BigDecimal("15.25"));
        transaction.setTransactionReference("TR-TEST123");
        transaction.setTransactionDirection("IN");
        transaction.setTransactionDate(timestamp);

        assertEquals(5, transaction.getTransactionId());
        assertEquals(99L, transaction.getAccountNumber());
        assertEquals("WITHDRAWAL", transaction.getTransactionType());
        assertEquals(new BigDecimal("15.25"), transaction.getAmount());
        assertEquals("TR-TEST123", transaction.getTransactionReference());
        assertEquals("IN", transaction.getTransactionDirection());
        assertEquals(timestamp, transaction.getTransactionDate());
    }

    @Test
    @DisplayName("Transaction display includes transfer direction and reference")
    void transaction_displayTransferWithReference() {
        // Branch: Transfer transaction with direction and reference uses the formatted transfer label.
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        Transaction transaction = new Transaction(1234L, "TRANSFER", new BigDecimal("25.00"),
            "TR-ABC123", "out", Timestamp.valueOf("2026-12-09 10:30:00"));

        transaction.displayTransaction();

        assertTrue(output.toString().contains("TRANSFER (OUT)"));
        assertTrue(output.toString().contains("TR-ABC123"));
    }

    @Test
    @DisplayName("Transaction display uses defaults for null optional values")
    void transaction_displayUsesDefaults() {
        // Branch: Null type, direction, reference, and date use safe display defaults.
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        Transaction transaction = new Transaction(1234L, null, new BigDecimal("25.00"),
            null, null, null);

        transaction.displayTransaction();

        String text = output.toString();
        assertTrue(text.contains("-"));
        assertTrue(text.contains("$25.00"));
    }
}