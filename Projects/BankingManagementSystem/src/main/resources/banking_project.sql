CREATE DATABASE IF NOT EXISTS banking_db;
USE banking_db;
--DROP TABLE IF EXISTS accounts;
--DROP TABLE IF EXISTS customers;
--DROP TABLE IF EXISTS transactions;

CREATE TABLE IF NOT EXISTS customers (
    customer_id   INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    email         VARCHAR(100) UNIQUE NOT NULL,
    phone         VARCHAR(15) NOT NULL
);

CREATE TABLE IF NOT EXISTS accounts (
    account_number  BIGINT PRIMARY KEY,
    customer_id     INT NOT NULL,
    account_type    VARCHAR(20) NOT NULL,
    balance         DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    created_date    DATE NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    CONSTRAINT chk_accountType CHECK (UPPER(account_type) IN ('SAVINGS', 'CURRENT')),
    CONSTRAINT chk_balance CHECK ((account_type = 'Savings' AND balance >= 100.00) OR (account_type = 'Current' AND balance >= 0))
);

CREATE TABLE IF NOT EXISTS transactions (
    transaction_id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    account_number         BIGINT NOT NULL,
    transaction_type       VARCHAR(20) NOT NULL,
    amount                 DECIMAL(12,2) NOT NULL,
    transaction_reference  VARCHAR(50) NOT NULL,
    transaction_direction  VARCHAR(20),
    transaction_date       TIMESTAMP NOT NULL,
    CONSTRAINT chk_transactionType CHECK (UPPER(transaction_type) IN ('DEPOSIT', 'WITHDRAWAL', 'TRANSFER')),
    CONSTRAINT chk_amount CHECK (amount > 0),
    CONSTRAINT chk_transactionDirection
        CHECK (
            (transaction_direction IS NULL) 
         OR (transaction_direction IN ('OUT', 'IN'))
        )
);