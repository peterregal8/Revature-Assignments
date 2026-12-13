package com.banking.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ExceptionTest {

    @Test
    @DisplayName("InsufficientBalanceException exposes its message")
    void insufficientBalance_messageConstructor() {
        // Branch: Message-only insufficient-balance exception construction.
        InsufficientBalanceException exception =
            new InsufficientBalanceException("Insufficient funds");

        assertEquals("Insufficient funds", exception.getMessage());
    }

    @Test
    @DisplayName("InsufficientBalanceException preserves its cause")
    void insufficientBalance_messageAndCauseConstructor() {
        // Branch: Insufficient-balance exception construction with a cause.
        Throwable cause = new IllegalStateException("Database constraint");
        InsufficientBalanceException exception =
            new InsufficientBalanceException("Insufficient funds", cause);

        assertEquals("Insufficient funds", exception.getMessage());
        assertSame(cause, exception.getCause());
    }

    @Test
    @DisplayName("InvalidAccountException exposes its message")
    void invalidAccount_messageConstructor() {
        // Branch: Message-only invalid-account exception construction.
        InvalidAccountException exception =
            new InvalidAccountException("Account not found");

        assertEquals("Account not found", exception.getMessage());
    }

    @Test
    @DisplayName("InvalidAccountException preserves its cause")
    void invalidAccount_messageAndCauseConstructor() {
        // Branch: Invalid-account exception construction with a cause.
        Throwable cause = new java.sql.SQLException("Query failed");
        InvalidAccountException exception =
            new InvalidAccountException("Unable to retrieve account", cause);

        assertEquals("Unable to retrieve account", exception.getMessage());
        assertSame(cause, exception.getCause());
    }

    @Test
    @DisplayName("DatabaseOperationException exposes the cause and its user-facing message")
    void databaseOperation_messageAndCauseConstructor() {
        // Branch: Database operation failure is represented with a user-facing message and original SQL cause.
        Throwable cause = new java.sql.SQLException("Duplicate entry", "23000", 1062);
        DatabaseOperationException exception =
            new DatabaseOperationException("Customer could not be created; a customer with peter@gmail.com already exists", cause);

        assertEquals("Customer could not be created; a customer with peter@gmail.com already exists", exception.getMessage());
        assertSame(cause, exception.getCause());
    }
}