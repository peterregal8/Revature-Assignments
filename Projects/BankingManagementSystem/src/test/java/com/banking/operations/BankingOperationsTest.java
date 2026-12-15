package com.banking.operations;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.Date;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.banking.database.DBConnection;
import com.banking.exception.DatabaseOperationException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.Account;
import com.banking.model.CurrentAccount;
import com.banking.model.Customer;
import com.banking.model.Transaction;
import com.banking.utility.InputUtility;

public class BankingOperationsTest {

    private DBConnection database;
    private BankingOperations operations;
    private final PrintStream originalOut = System.out;
    private final java.util.Scanner originalScanner = InputUtility.sc;

    @BeforeEach
    void setUp() {
        database = mock(DBConnection.class);
        operations = new BankingOperations(database);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        InputUtility.sc = originalScanner;
    }

    private void setInput(String input) {
        InputUtility.sc = new java.util.Scanner(
            new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
    }

    private String captureOutput(Runnable action) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        System.setOut(new PrintStream(bytes));
        action.run();
        return bytes.toString();
    }

    @Test
    @DisplayName("Create customer prints success when insertion succeeds")
    void createCustomer_successBranch() {
        // Branch: Insert customer succeeds.
        setInput("Peter Person\npeter1@gmail.com\n123-456-7890\n");
        when(database.insertCustomer(any(Customer.class))).thenAnswer(invocation -> {
            Customer customer = invocation.getArgument(0);
            customer.setCustomerId(10);
            return true;
        });

        String output = captureOutput(() -> operations.createCustomer());

        assertTrue(output.contains("Customer created successfully"));
        verify(database).insertCustomer(any(Customer.class));
    }

    @Test
    @DisplayName("Create customer prints failure when insertion returns false")
    void createCustomer_failureBranch() {
        // Branch: Insert customer fails.
        setInput("Peter Person\npeter1@gmail.com\n123-456-7890\n");
        when(database.insertCustomer(any(Customer.class))).thenReturn(false);

        String output = captureOutput(() -> operations.createCustomer());

        assertTrue(output.contains("Customer could not be created"));
    }

    @Test
    @DisplayName("Create customer prints duplicate email cause")
    void createCustomer_duplicateEmailBranch() {
        // Branch: Insert fails because the customer's email already exists.
        setInput("Peter Person\npeter1@gmail.com\n123-456-7890\n");
        when(database.insertCustomer(any(Customer.class))).thenThrow(new DatabaseOperationException(
            "Customer could not be created; a customer with peter1@gmail.com already exists"));

        String output = captureOutput(() -> operations.createCustomer());

        assertTrue(output.contains("Customer could not be created; a customer with peter1@gmail.com already exists"));
    }

    @Test
    @DisplayName("Create bank account prints success for a savings account")
    void createBankAccount_successBranch() throws Exception {
        // Branch: Customer exists and account insertion succeeds.
        setInput("7\nSavings\n");
        when(database.getCustomerByID(7)).thenReturn(new Customer("Peter", "peter@example.com", "123-456-7890"));
        when(database.insertAccount(any(Account.class))).thenReturn(true);

        String output = captureOutput(() -> operations.createBankAccount());

        assertTrue(output.contains("Account created successfully"));
        verify(database).insertAccount(any(Account.class));
    }

    @Test
    @DisplayName("Create bank account stops when customer is missing")
    void createBankAccount_missingCustomerBranch() throws Exception {
        // Branch: Customer lookup throws InvalidAccountException.
        setInput("99\nSavings\n");
        when(database.getCustomerByID(99)).thenThrow(new InvalidAccountException("Customer 99 not found"));

        String output = captureOutput(() -> operations.createBankAccount());

        assertTrue(output.contains("Customer 99 not found"));
        assertFalse(output.contains("Account created successfully"));
    }

    @Test
    @DisplayName("Create bank account stops for an existing account")
    void createBankAccount_duplicateAccountBranch() throws Exception {
        // Branch: Customer exists but account insertion fails due to duplicate.
        setInput("7\nSavings\n");
        when(database.getCustomerByID(7)).thenReturn(new Customer("Peter", "peter@example.com", "123-456-7890"));
        when(database.insertAccount(any(Account.class))).thenThrow(new DatabaseOperationException("Account already exists"));

        String output = captureOutput(() -> operations.createBankAccount());

        assertTrue(output.contains("Account already exists"));
        assertFalse(output.contains("Account created successfully"));
    }

    @Test
    @DisplayName("View customer details stops for missing customer")
    void viewCustomerDetails_missingCustomerBranch() throws Exception {
        // Branch: Customer lookup fails and method returns.
        setInput("55\n");
        when(database.getCustomerByID(55)).thenThrow(new InvalidAccountException("Customer 55 not found"));

        String output = captureOutput(() -> operations.viewCustomerDetails());

        assertTrue(output.contains("Customer 55 not found"));
    }

    @Test
    @DisplayName("View customer details reports a customer with no accounts")
    void viewCustomerDetails_noAccountsBranch() throws Exception {
        // Branch: Customer exists but account list is empty.
        setInput("7\n");
        Customer customer = new Customer("Peter", "peter@example.com", "123-456-7890");
        customer.setCustomerId(7);
        when(database.getCustomerByID(7)).thenReturn(customer);
        when(database.getAccountsByCustomerId(7)).thenReturn(List.of());

        String output = captureOutput(() -> operations.viewCustomerDetails());

        assertTrue(output.contains("No accounts for this customer yet"));
    }

    @Test
    @DisplayName("Deposit prints a successful balance summary")
    void depositMoney_successBranch() throws Exception {
        // Branch: Account lookup and deposit both succeed.
        setInput("123\n50.00\n");
        Account account = new CurrentAccount(1, Date.valueOf("2026-12-09"));
        account.setAccountNumber(123L);
        when(database.getAccountByNumber(123L)).thenReturn(account);

        String output = captureOutput(() -> operations.depositMoney());

        assertTrue(output.contains("Deposit successful"));
        verify(database).deposit(account, new BigDecimal("50.00"));
    }

    @Test
    @DisplayName("Withdraw prints an invalid-account message")
    void withdrawMoney_invalidAccountBranch() throws Exception {
        // Branch: Account lookup throws InvalidAccountException.
        setInput("999\n25.00\n");
        when(database.getAccountByNumber(999L)).thenThrow(new InvalidAccountException("Account 999 not found"));

        String output = captureOutput(() -> operations.withdrawMoney());

        assertTrue(output.contains("Account 999 not found"));
    }

    @Test
    @DisplayName("Check balance prints the account balance")
    void checkAccountBalance_successBranch() throws Exception {
        // Branch: Account lookup succeeds and balance is displayed.
        setInput("123\n");
        Account account = new CurrentAccount(1, Date.valueOf("2026-12-09"));
        account.setAccountNumber(123L);
        account.setBalance(new BigDecimal("125.50"));
        when(database.getAccountByNumber(123L)).thenReturn(account);

        String output = captureOutput(() -> operations.checkAccountBalance());

        assertTrue(output.contains("Account balance for account #123"));
        assertTrue(output.contains("125.50"));
    }

    @Test
    @DisplayName("Check balance prints an invalid-account message")
    void checkAccountBalance_missingBranch() throws Exception {
        // Branch: Account lookup fails.
        setInput("999\n");
        when(database.getAccountByNumber(999L)).thenThrow(new InvalidAccountException("Account 999 not found"));

        String output = captureOutput(() -> operations.checkAccountBalance());

        assertTrue(output.contains("Account 999 not found"));
    }

    @Test
    @DisplayName("Transfer rejects identical sender and receiver accounts")
    void transferMoney_sameAccountBranch() throws Exception {
        // Branch: Both account numbers are equal.
        setInput("100\n100\n25.00\n");
        Account account = new CurrentAccount(1, Date.valueOf("2026-12-09"));
        account.setAccountNumber(100L);
        when(database.getAccountByNumber(100L)).thenReturn(account);

        String output = captureOutput(() -> operations.transferMoney());

        assertTrue(output.contains("cannot be the same"));
    }

    @Test
    @DisplayName("Transfer prints success for two distinct accounts")
    void transferMoney_successBranch() throws Exception {
        // Branch: Sender and receiver exist and transfer succeeds.
        setInput("100\n200\n25.00\n");
        Account sender = new CurrentAccount(1, Date.valueOf("2026-12-09"));
        sender.setAccountNumber(100L);
        sender.setBalance(new BigDecimal("100.00"));
        Account receiver = new CurrentAccount(2, Date.valueOf("2026-12-09"));
        receiver.setAccountNumber(200L);
        when(database.getAccountByNumber(100L)).thenReturn(sender);
        when(database.getAccountByNumber(200L)).thenReturn(receiver);

        String output = captureOutput(() -> operations.transferMoney());

        assertTrue(output.contains("Transfer successful"));
        verify(database).transfer(sender, receiver, new BigDecimal("25.00"));
    }

    @Test
    @DisplayName("Transaction history reports an account with no transactions")
    void viewTransactionHistory_emptyBranch() throws Exception {
        // Branch: Account exists but transaction list is empty.
        setInput("123\n");
        Account account = new CurrentAccount(1, Date.valueOf("2026-12-09"));
        account.setAccountNumber(123L);
        when(database.getAccountByNumber(123L)).thenReturn(account);
        when(database.getAllTransactionsForAccount(account)).thenReturn(List.of());

        String output = captureOutput(() -> operations.viewTransactionHistory());

        assertTrue(output.contains("No transactions for this account yet"));
    }

    @Test
    @DisplayName("Transaction history calculates deposits withdrawals and transfers")
    void viewTransactionHistory_summaryBranch() throws Exception {
        // Branch: Mixed transaction types populate all summary totals.
        setInput("123\n");
        Account account = new CurrentAccount(1, Date.valueOf("2026-12-09"));
        account.setAccountNumber(123L);
        java.sql.Timestamp now = new java.sql.Timestamp(System.currentTimeMillis());
        List<Transaction> transactions = List.of(
            new Transaction(123L, "DEPOSIT", new BigDecimal("100.00"), "TR-D", null, now),
            new Transaction(123L, "WITHDRAWAL", new BigDecimal("20.00"), "TR-W", null, now),
            new Transaction(123L, "TRANSFER", new BigDecimal("30.00"), "TR-IN", "IN", now),
            new Transaction(123L, "TRANSFER", new BigDecimal("10.00"), "TR-OUT", "OUT", now)
        );
        when(database.getAccountByNumber(123L)).thenReturn(account);
        when(database.getAllTransactionsForAccount(account)).thenReturn(transactions);

        String output = captureOutput(() -> operations.viewTransactionHistory());

        assertTrue(output.contains("Total deposited: $130.00"));
        assertTrue(output.contains("Total withdrawn: $30.00"));
        assertTrue(output.contains("Incoming transfers: 1"));
        assertTrue(output.contains("Outgoing transfers: 1"));
        assertTrue(output.contains("Net change in balance: $100.00"));
    }
}