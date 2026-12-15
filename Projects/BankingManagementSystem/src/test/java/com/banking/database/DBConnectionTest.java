package com.banking.database;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.banking.exception.DatabaseOperationException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.CurrentAccount;
import com.banking.model.Customer;
import com.banking.model.SavingsAccount;

public class DBConnectionTest {

    private DBConnection databaseWith(Connection connection) {
        return new DBConnection() {
            @Override
            public Connection getConnection() {
                return connection;
            }
        };
    }

    @Test
    @DisplayName("getAccountByNumber returns a savings account when found")
    void getAccountByNumber_foundSavingsAccount() throws Exception {
        // Branch: Account row exists and account type is Savings.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true);
        when(result.getLong("account_number")).thenReturn(123456789L);
        when(result.getInt("customer_id")).thenReturn(9);
        when(result.getString("account_type")).thenReturn("Savings");
        when(result.getBigDecimal("balance")).thenReturn(new BigDecimal("250.00"));
        when(result.getDate("created_date")).thenReturn(Date.valueOf("2026-12-09"));

        var account = databaseWith(connection).getAccountByNumber(123456789L);

        assertTrue(account instanceof SavingsAccount);
        assertEquals(123456789L, account.getAccountNumber());
        assertEquals(new BigDecimal("250.00"), account.getBalance());
    }

    @Test
    @DisplayName("getAccountByNumber treats a missing account as invalid")
    void getAccountByNumber_missingAccount() throws Exception {
        // Branch: Account row does not exist.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(false);

        assertThrows(InvalidAccountException.class,
            () -> databaseWith(connection).getAccountByNumber(55L));
    }

    @Test
    @DisplayName("getCustomerByID returns a mapped customer when found")
    void getCustomerByID_found() throws Exception {
        // Branch: Customer row exists.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true);
        when(result.getInt("customer_id")).thenReturn(7);
        when(result.getString("customer_name")).thenReturn("Peter");
        when(result.getString("email")).thenReturn("peter@example.com");
        when(result.getString("phone")).thenReturn("123-456-7890");

        Customer customer = databaseWith(connection).getCustomerByID(7);

        assertEquals(7, customer.getCustomerId());
        assertEquals("Peter", customer.getCustomerName());
    }

    @Test
    @DisplayName("getCustomerByID throws when customer is missing")
    void getCustomerByID_missing() throws Exception {
        // Branch: Customer row does not exist.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(false);

        assertThrows(InvalidAccountException.class,
            () -> databaseWith(connection).getCustomerByID(99));
    }

    @Test
    @DisplayName("insertCustomer returns true after generated key is received")
    void insertCustomer_success() throws Exception {
        // Branch: One customer row is inserted and a generated key is available.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet keys = mock(ResultSet.class);
        when(connection.prepareStatement(anyString(), anyInt())).thenReturn(statement);
        when(statement.executeUpdate()).thenReturn(1);
        when(statement.getGeneratedKeys()).thenReturn(keys);
        when(keys.next()).thenReturn(true);
        when(keys.getInt(1)).thenReturn(42);
        Customer customer = new Customer("Peter", "peter@example.com", "123-456-7890");

        boolean inserted = databaseWith(connection).insertCustomer(customer);

        assertTrue(inserted);
        assertEquals(42, customer.getCustomerId());
    }

    @Test
    @DisplayName("insertCustomer rejects null input")
    void insertCustomer_nullInput() {
        // Branch: Null customer argument is rejected.
        assertThrows(IllegalArgumentException.class,
            () -> databaseWith(mock(Connection.class)).insertCustomer(null));
    }

    @Test
    @DisplayName("insertAccount returns true for a successful insert")
    void insertAccount_success() throws Exception {
        // Branch: Exactly one account row is inserted.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeUpdate()).thenReturn(1);
        CurrentAccount account = new CurrentAccount(5, Date.valueOf("2026-12-09"));

        boolean inserted = databaseWith(connection).insertAccount(account);

        assertTrue(inserted);
    }

    @Test
    @DisplayName("insertAccount returns false for no inserted rows")
    void insertAccount_noRows() throws Exception {
        // Branch: Insert executes but affects zero rows.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeUpdate()).thenReturn(0);
        CurrentAccount account = new CurrentAccount(5, Date.valueOf("2026-12-09"));

        boolean inserted = databaseWith(connection).insertAccount(account);

        assertFalse(inserted);
    }

    @Test
    @DisplayName("deposit rejects null account and non-positive amount")
    void deposit_validationBranches() {
        // Branch: Null-account and invalid-amount validation are both rejected.
        DBConnection database = databaseWith(mock(Connection.class));

        assertThrows(IllegalArgumentException.class,
            () -> database.deposit(null, BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class,
            () -> database.deposit(new CurrentAccount(1, Date.valueOf("2026-12-09")), BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class,
            () -> database.deposit(new CurrentAccount(1, Date.valueOf("2026-12-09")), null));
    }

    @Test
    @DisplayName("withdraw rejects an insufficient in-memory balance")
    void withdraw_insufficientBalance() {
        // Branch: Withdrawal amount exceeds the account balance before SQL executes.
        DBConnection database = databaseWith(mock(Connection.class));
        CurrentAccount account = new CurrentAccount(1, Date.valueOf("2026-12-09"));

        assertThrows(InsufficientBalanceException.class,
            () -> database.withdraw(account, BigDecimal.ONE));
    }

    @Test
    @DisplayName("transfer rejects same accounts and insufficient sender balance")
    void transfer_validationBranches() {
        // Branch: Same-account and insufficient-sender validation branches.
        DBConnection database = databaseWith(mock(Connection.class));
        CurrentAccount sender = new CurrentAccount(1, Date.valueOf("2026-12-09"));
        sender.setAccountNumber(100L);
        CurrentAccount receiver = new CurrentAccount(2, Date.valueOf("2026-12-09"));
        receiver.setAccountNumber(200L);

        assertThrows(IllegalArgumentException.class,
            () -> database.transfer(sender, sender, BigDecimal.ONE));
        assertThrows(InsufficientBalanceException.class,
            () -> database.transfer(sender, receiver, BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class,
            () -> database.transfer(sender, receiver, BigDecimal.ZERO));
    }

    @Test
    @DisplayName("getAccountsByCustomerId maps and returns every account row")
    void getAccountsByCustomerId_success() throws Exception {
        // Branch: PreparedStatement executes and ResultSet contains multiple rows.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet result = mock(ResultSet.class);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(result);
        when(result.next()).thenReturn(true, true, false);
        when(result.getLong("account_number")).thenReturn(100L, 200L);
        when(result.getInt("customer_id")).thenReturn(1, 1);
        when(result.getString("account_type")).thenReturn("Savings", "Current");
        when(result.getBigDecimal("balance")).thenReturn(BigDecimal.valueOf(100), BigDecimal.ZERO);
        when(result.getDate("created_date")).thenReturn(Date.valueOf("2026-12-09"));

        var accounts = databaseWith(connection).getAccountsByCustomerId(1);

        assertEquals(2, accounts.size());
        verify(statement).setInt(1, 1);
    }

    @Test
    @DisplayName("getAllTransactions rejects a null account")
    void getAllTransactions_nullAccount() {
        // Branch: Null account argument is rejected before a query is prepared.
        assertThrows(IllegalArgumentException.class,
            () -> databaseWith(mock(Connection.class)).getAllTransactionsForAccount(null));
    }

    @Test
    @DisplayName("insertAccount rejects null input")
    void insertAccount_nullInput() {
        // Branch: Null account argument is rejected.
        assertThrows(IllegalArgumentException.class,
            () -> databaseWith(mock(Connection.class)).insertAccount(null));
    }

    @Test
    @DisplayName("database SQL errors are converted by retrieval methods")
    void getAccountByNumber_sqlFailure() throws Exception {
        // Branch: SQLException is handled as an invalid-account database error.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenThrow(new SQLException("Query failed", "HY000", 100));

        InvalidAccountException exception = assertThrows(InvalidAccountException.class,
            () -> databaseWith(connection).getAccountByNumber(123L));

        assertTrue(exception.getMessage().contains("database error"));
        assertTrue(exception.getCause() instanceof SQLException);
    }

    @Test
    @DisplayName("insertCustomer handles generated-key absence")
    void insertCustomer_noGeneratedKey() throws Exception {
        // Branch: Insert succeeds but no generated key is returned.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        ResultSet keys = mock(ResultSet.class);
        when(connection.prepareStatement(anyString(), anyInt())).thenReturn(statement);
        when(statement.executeUpdate()).thenReturn(1);
        when(statement.getGeneratedKeys()).thenReturn(keys);
        when(keys.next()).thenReturn(false);

        boolean inserted = databaseWith(connection).insertCustomer(
            new Customer("Peter", "peter@example.com", "123-456-7890"));

        assertFalse(inserted);
    }

    @Test
    @DisplayName("insertCustomer translates a duplicate-email error")
    void insertCustomer_duplicateEmail() throws Exception {
        // Branch: SQLException for a duplicate email is translated to a database error.
        Connection connection = mock(Connection.class);
        PreparedStatement statement = mock(PreparedStatement.class);
        when(connection.prepareStatement(anyString(), anyInt())).thenReturn(statement);
        when(statement.executeUpdate()).thenThrow(new SQLException("Duplicate entry 'peter@example.com' for key 'email'", "23000", 1062));

        Customer customer = new Customer("Peter", "peter@example.com", "123-456-7890");

        DatabaseOperationException exception = assertThrows(DatabaseOperationException.class,
            () -> databaseWith(connection).insertCustomer(customer));

        assertEquals(
            "Customer could not be created; a customer with email peter@example.com already exists",
            exception.getMessage());
    }
}