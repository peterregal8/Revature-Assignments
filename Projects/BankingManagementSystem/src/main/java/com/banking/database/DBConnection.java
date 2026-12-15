package com.banking.database;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.banking.exception.DatabaseOperationException;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.model.Account;
import com.banking.model.CurrentAccount;
import com.banking.model.Customer;
import com.banking.model.SavingsAccount;
import com.banking.model.Transaction;


public class DBConnection {

	private static final Logger logger = LoggerFactory.getLogger(DBConnection.class);

	public Connection getConnection() {
		Properties props = new Properties();

		try (InputStream input = DBConnection.class.getResourceAsStream("/db.properties") != null
				? DBConnection.class.getResourceAsStream("/db.properties")
				: DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
			if (input == null) {
				throw new IllegalStateException("Database configuration file 'db.properties' was not found");
			}
			props.load(input);
		} catch (IOException e) {
			logger.error("Unable to read database configuration 'db.properties'", e);
			throw new IllegalStateException("Unable to read database configuration 'db.properties'", e);
		}

		String dbURL = props.getProperty("jdbc.url");
		String dbUsername = props.getProperty("jdbc.username");
		String dbPasswd = props.getProperty("jdbc.password");

		if (dbURL == null || dbUsername == null || dbPasswd == null) {
			throw new IllegalStateException("Database configuration is incomplete: jdbc.url, jdbc.username, and jdbc.password are required");
		}

		try {
			Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPasswd);
			logger.debug("Database connection established successfully");
			return conn;
		} catch (SQLException e) {
			logger.error("Unable to connect to the configured database: {}", dbURL, e);
			throw new IllegalStateException("Unable to connect to the configured database", e);
		}
	}
	
	// ── Customer operations ──────────────────────────────────────────────
	
	public Customer getCustomerByID(int customerId) throws InvalidAccountException {
		String sql = "SELECT customer_id, customer_name, email, phone FROM customers WHERE customer_id=?";

		try (Connection conn = getConnection();
			 PreparedStatement statement = conn.prepareStatement(sql)) {
			statement.setInt(1, customerId);
			try (ResultSet result = statement.executeQuery()) {
				if (result.next()) {
					Customer customer = mapRowToCustomer(result);
					logger.debug("Retrieved customer {}", customerId);
					return customer;
				}
			}
			logger.warn("Customer {} was not found", customerId);
			throw new InvalidAccountException("Customer " + customerId + " not found");
		} catch (SQLException e) {
			logDatabaseError("retrieve customer " + customerId, e);
			throw new InvalidAccountException("Unable to retrieve customer " + customerId + " because of a database error", e);
		}
	}
	
	public boolean insertCustomer(Customer customer) {
		if (customer == null) {
			throw new IllegalArgumentException("Customer must not be null");
		}

		String sql = "INSERT INTO customers (customer_name, email, phone) VALUES (?, ?, ?)";

		try (Connection conn = getConnection();
			 PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			statement.setString(1, customer.getCustomerName());
			statement.setString(2, customer.getEmail());
			statement.setString(3, customer.getPhone());

			int rows = statement.executeUpdate();
			try (ResultSet keys = statement.getGeneratedKeys()) {
				if (rows == 1 && keys.next()) {
					int customerId = keys.getInt(1);
					customer.setCustomerId(customerId);
					logger.info("Customer created successfully. Customer ID: {}", customerId);
					return true;
				}
				logger.warn("Customer could not be created");
			}
		} catch (SQLException e) {
			logDatabaseError("create customer", e);
			throw createCustomerInsertException(customer, e);
		}
		return false;
	}
	
    // ── Account operations ───────────────────────────────────────────────

    public List<Account> getAccountsByCustomerId(int customerId) {
        String sql = "SELECT account_number, customer_id, account_type, balance, created_date "
                   + "FROM accounts WHERE customer_id = ? ORDER BY created_date";
        List<Account> accounts = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, customerId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    accounts.add(mapRowToAccount(rs));
                }
            }

            logger.debug("Retrieved {} accounts for customer {}", accounts.size(), customerId);
            return accounts;

        } catch (SQLException e) {
            logDatabaseError("retrieve accounts for customer " + customerId, e);
            throw new DatabaseOperationException("Unable to retrieve accounts for customer " + customerId, e);
        }
    }

	public Account getAccountByNumber(long accountNumber) throws InvalidAccountException {
		String sql = "SELECT account_number, customer_id, account_type, balance, created_date FROM accounts WHERE account_number=?";

		try (Connection conn = getConnection();
			 PreparedStatement statement = conn.prepareStatement(sql)) {
			statement.setLong(1, accountNumber);
			try (ResultSet result = statement.executeQuery()) {
				if (result.next()) {
					Account account = mapRowToAccount(result);
					logger.debug("Retrieved account {}", accountNumber);
					return account;
				}
			}
			logger.warn("Account {} was not found", accountNumber);
			throw new InvalidAccountException("Account " + accountNumber + " not found");
		} catch (SQLException e) {
			logDatabaseError("retrieve account " + accountNumber, e);
			throw new InvalidAccountException("Unable to retrieve account " + accountNumber + " because of a database error", e);
		}
	}


	public boolean insertAccount(Account account) {
		if (account == null) {
			throw new IllegalArgumentException("Account must not be null");
		}

		String sql = "INSERT INTO accounts (account_number, customer_id, account_type, balance, created_date) VALUES (?, ?, ?, ?, ?)";

		try (Connection conn = getConnection();
			 PreparedStatement statement = conn.prepareStatement(sql)) {
			statement.setLong(1, account.getAccountNumber());
			statement.setInt(2, account.getCustomerId());
			statement.setString(3, account.getType());
			statement.setBigDecimal(4, account.getBalance());
			statement.setDate(5, account.getCreatedDate());

			int rows = statement.executeUpdate();
			if (rows == 1) {
				logger.info("Account created successfully. Account number: {}", account.getAccountNumber());
				return true;
			}
			logger.warn("Account {} could not be created", account.getAccountNumber());
		} catch (SQLException e) {
			logDatabaseError("create account " + account.getAccountNumber(), e);
			throw createAccountInsertException(account, e);
		}
		return false;
	}

	private DatabaseOperationException createCustomerInsertException(Customer customer, SQLException exception) {
		String sqlMessage = exception.getMessage() == null ? "" : exception.getMessage().toLowerCase();
		if (exception.getErrorCode() == 1062 || sqlMessage.contains("duplicate entry")
				|| sqlMessage.contains("email")) {
			return new DatabaseOperationException(
				"Customer could not be created; a customer with email " + customer.getEmail() + " already exists",
				exception);
		}
		if (exception.getErrorCode() == 1452 || sqlMessage.contains("foreign key")) {
			return new DatabaseOperationException(
				"Customer could not be created; the customer record referenced invalid database data",
				exception);
		}
		return new DatabaseOperationException(
			"Customer could not be created due to a database error: "
				+ (exception.getMessage() == null ? "unknown database failure" : exception.getMessage()),
			exception);
	}

	private DatabaseOperationException createAccountInsertException(Account account, SQLException exception) {
		String sqlMessage = exception.getMessage() == null ? "" : exception.getMessage().toLowerCase();
		if (exception.getErrorCode() == 1062 || sqlMessage.contains("duplicate entry")) {
			return new DatabaseOperationException(
				"Account could not be created; account number " + account.getAccountNumber() + " already exists",
				exception);
		}
		if (exception.getErrorCode() == 1452 || sqlMessage.contains("foreign key")) {
			return new DatabaseOperationException(
				"Account could not be created; customer ID " + account.getCustomerId() + " does not exist",
				exception);
		}
		if (sqlMessage.contains("chk_balance") || sqlMessage.contains("check constraint")) {
			return new DatabaseOperationException(
				"Account could not be created; the balance or account type violates the account constraints",
				exception);
		}
		return new DatabaseOperationException(
			"Account could not be created due to a database error: "
				+ (exception.getMessage() == null ? "unknown database failure" : exception.getMessage()),
			exception);
	}
	
    // ── Transaction operations ────────────────────────────────────────────────────────────────

	public void deposit(Account account, BigDecimal amount) throws InsufficientBalanceException {
		validateTransaction(account, amount);

		BigDecimal oldBalance = account.getBalance();
		BigDecimal newBalance = oldBalance.add(amount);
		String updateSQL = "UPDATE accounts SET balance=balance + ? WHERE account_number=?";
		String insertSQL = "INSERT INTO transactions (account_number, transaction_type, amount, transaction_reference, transaction_date) VALUES (?, ?, ?, ?, ?)";

		try (Connection conn = getConnection()) {
			conn.setAutoCommit(false);
			try (PreparedStatement updateStatement = conn.prepareStatement(updateSQL);
				 PreparedStatement insertStatement = conn.prepareStatement(insertSQL)) {
				updateStatement.setBigDecimal(1, amount);
				updateStatement.setLong(2, account.getAccountNumber());
				int rows = updateStatement.executeUpdate();
				if (rows != 1) {
					throw new SQLException("Account " + account.getAccountNumber() + " was not updated");
				}

				Timestamp time = new Timestamp(System.currentTimeMillis());
				String reference = createTransactionReference();
				insertStatement.setLong(1, account.getAccountNumber());
				insertStatement.setString(2, "DEPOSIT");
				insertStatement.setBigDecimal(3, amount);
				insertStatement.setString(4, reference);
				insertStatement.setTimestamp(5, time);
				insertStatement.executeUpdate();

				conn.commit();
				account.setBalance(newBalance);
				logger.info("Deposit successful. Account: {}, old balance: {}, new balance: {}, amount: {}, reference: {}",
					account.getAccountNumber(), oldBalance, newBalance, amount, reference);
			} catch (SQLException e) {
				rollback(conn, "deposit to account " + account.getAccountNumber());
				if (isBalanceConstraintViolation(e)) {
					throw new InsufficientBalanceException("Unable to deposit " + amount + " into account " + account.getAccountNumber());
				}
				logDatabaseError("deposit to account " + account.getAccountNumber(), e);
				throw new IllegalStateException("Unable to complete deposit for account " + account.getAccountNumber(), e);
			}
		} catch (SQLException e) {
			logDatabaseError("prepare deposit transaction for account " + account.getAccountNumber(), e);
			throw new IllegalStateException("Unable to access the database while depositing to account " + account.getAccountNumber(), e);
		}
	}

	public void withdraw(Account account, BigDecimal amount) throws InsufficientBalanceException {
		validateTransaction(account, amount);

		BigDecimal oldBalance = account.getBalance();
		BigDecimal newBalance = oldBalance.subtract(amount);
		if (newBalance.signum() < 0) {
			throw new InsufficientBalanceException("Insufficient balance in account " + account.getAccountNumber());
		}

		String updateSQL = "UPDATE accounts SET balance=balance - ? WHERE account_number=?";
		String insertSQL = "INSERT INTO transactions (account_number, transaction_type, amount, transaction_reference, transaction_date) VALUES (?, ?, ?, ?, ?)";

		try (Connection conn = getConnection()) {
			conn.setAutoCommit(false);
			try (PreparedStatement updateStatement = conn.prepareStatement(updateSQL);
				 PreparedStatement insertStatement = conn.prepareStatement(insertSQL)) {
				updateStatement.setBigDecimal(1, amount);
				updateStatement.setLong(2, account.getAccountNumber());
				int rows = updateStatement.executeUpdate();
				if (rows != 1) {
					throw new SQLException("Account " + account.getAccountNumber() + " was not updated");
				}

				Timestamp time = new Timestamp(System.currentTimeMillis());
				String reference = createTransactionReference();
				insertStatement.setLong(1, account.getAccountNumber());
				insertStatement.setString(2, "WITHDRAWAL");
				insertStatement.setBigDecimal(3, amount);
				insertStatement.setString(4, reference);
				insertStatement.setTimestamp(5, time);
				insertStatement.executeUpdate();

				conn.commit();
				account.setBalance(newBalance);
				logger.info("Withdrawal successful. Account: {}, old balance: {}, new balance: {}, amount: {}, reference: {}",
					account.getAccountNumber(), oldBalance, newBalance, amount, reference);
			} catch (SQLException e) {
				rollback(conn, "withdrawal from account " + account.getAccountNumber());
				if (isBalanceConstraintViolation(e)) {
					throw new InsufficientBalanceException("Insufficient balance in account " + account.getAccountNumber());
				}
				logDatabaseError("withdrawal from account " + account.getAccountNumber(), e);
				throw new IllegalStateException("Unable to complete withdrawal for account " + account.getAccountNumber(), e);
			}
		} catch (SQLException e) {
			logDatabaseError("prepare withdrawal transaction for account " + account.getAccountNumber(), e);
			throw new IllegalStateException("Unable to access the database while withdrawing from account " + account.getAccountNumber(), e);
		}
	}

	public void transfer(Account sender, Account receiver, BigDecimal amount) throws InsufficientBalanceException {
		if (sender == null) {
			throw new IllegalArgumentException("Sender account must not be null");
		}
		if (receiver == null) {
			throw new IllegalArgumentException("Receiver account must not be null");
		}
		validateAmount(amount);
		if (sender.getAccountNumber() == receiver.getAccountNumber()) {
			throw new IllegalArgumentException("Sender and receiver accounts must be different");
		}

		BigDecimal senderOldBalance = sender.getBalance();
		BigDecimal receiverOldBalance = receiver.getBalance();
		BigDecimal senderNewBalance = senderOldBalance.subtract(amount);
		if (senderNewBalance.signum() < 0) {
			throw new InsufficientBalanceException("Insufficient balance in account " + sender.getAccountNumber());
		}
		BigDecimal receiverNewBalance = receiverOldBalance.add(amount);

		String updateSenderSQL = "UPDATE accounts SET balance=balance - ? WHERE account_number=?";
		String updateReceiverSQL = "UPDATE accounts SET balance=balance + ? WHERE account_number=?";
		String insertSenderSQL = "INSERT INTO transactions (account_number, transaction_type, amount, transaction_reference, transaction_direction, transaction_date) VALUES (?, ?, ?, ?, ?, ?)";
		String insertReceiverSQL = "INSERT INTO transactions (account_number, transaction_type, amount, transaction_reference, transaction_direction, transaction_date) VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection conn = getConnection()) {
			conn.setAutoCommit(false);
			try (PreparedStatement updateSender = conn.prepareStatement(updateSenderSQL);
				 PreparedStatement updateReceiver = conn.prepareStatement(updateReceiverSQL);
				 PreparedStatement insertSender = conn.prepareStatement(insertSenderSQL);
				 PreparedStatement insertReceiver = conn.prepareStatement(insertReceiverSQL)) {
				updateSender.setBigDecimal(1, amount);
				updateSender.setLong(2, sender.getAccountNumber());
				int senderRows = updateSender.executeUpdate();

				updateReceiver.setBigDecimal(1, amount);
				updateReceiver.setLong(2, receiver.getAccountNumber());
				int receiverRows = updateReceiver.executeUpdate();

				if (senderRows != 1 || receiverRows != 1) {
					throw new SQLException("Unable to update both transfer accounts: sender rows=" + senderRows + ", receiver rows=" + receiverRows);
				}

				Timestamp time = new Timestamp(System.currentTimeMillis());
				String reference = createTransactionReference();

				insertSender.setLong(1, sender.getAccountNumber());
				insertSender.setString(2, "TRANSFER");
				insertSender.setBigDecimal(3, amount);
				insertSender.setString(4, reference);
				insertSender.setString(5, "OUT");
				insertSender.setTimestamp(6, time);
				insertSender.executeUpdate();

				insertReceiver.setLong(1, receiver.getAccountNumber());
				insertReceiver.setString(2, "TRANSFER");
				insertReceiver.setBigDecimal(3, amount);
				insertReceiver.setString(4, reference);
				insertReceiver.setString(5, "IN");
				insertReceiver.setTimestamp(6, time);
				insertReceiver.executeUpdate();

				conn.commit();
				sender.setBalance(senderNewBalance);
				receiver.setBalance(receiverNewBalance);
				logger.info("Transfer successful. Sender: {}, old: {}, new: {}; receiver: {}, old: {}, new: {}; amount: {}, reference: {}",
					sender.getAccountNumber(), senderOldBalance, senderNewBalance,
					receiver.getAccountNumber(), receiverOldBalance, receiverNewBalance,
					amount, reference);
			} catch (SQLException e) {
				rollback(conn, "transfer from account " + sender.getAccountNumber() + " to account " + receiver.getAccountNumber());
				if (isBalanceConstraintViolation(e)) {
					throw new InsufficientBalanceException("Insufficient balance in account " + sender.getAccountNumber());
				}
				logDatabaseError("transfer from account " + sender.getAccountNumber() + " to account " + receiver.getAccountNumber(), e);
				throw new IllegalStateException("Unable to complete transfer from account " + sender.getAccountNumber() + " to account " + receiver.getAccountNumber(), e);
			}
		} catch (SQLException e) {
			logDatabaseError("prepare transfer transaction", e);
			throw new IllegalStateException("Unable to access the database while completing the transfer", e);
		}
	}
	
    // ── Transaction history ──────────────────────────────────────────────
	
	public List<Transaction> getAllTransactionsForAccount(Account account) {
		if (account == null) {
			throw new IllegalArgumentException("Account must not be null when retrieving transactions");
		}

		String sql = "SELECT transaction_id, account_number, transaction_type, amount, transaction_reference, transaction_direction, transaction_date FROM transactions WHERE account_number=?";
		List<Transaction> transactions = new ArrayList<>();

		try (Connection conn = getConnection();
			 PreparedStatement statement = conn.prepareStatement(sql)) {
			statement.setLong(1, account.getAccountNumber());
			try (ResultSet result = statement.executeQuery()) {
				while (result.next()) {
					transactions.add(mapRowToTransaction(result));
				}
			}
			logger.debug("Retrieved {} transactions for account {}", transactions.size(), account.getAccountNumber());
		} catch (SQLException e) {
			logDatabaseError("retrieve transactions for account " + account.getAccountNumber(), e);
		}

		return transactions;
	}
	
    // ── Helpers ──────────────────────────────────────────────────────────

	private void validateTransaction(Account account, BigDecimal amount) {
		if (account == null) {
			throw new IllegalArgumentException("Account must not be null");
		}
		validateAmount(amount);
	}

	private void validateAmount(BigDecimal amount) {
		if (amount == null) {
			throw new IllegalArgumentException("Transaction amount must not be null");
		}
		if (amount.signum() <= 0) {
			throw new IllegalArgumentException("Transaction amount must be greater than zero");
		}
	}

	private String createTransactionReference() {
		return "TR-" + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
	}

	private boolean isBalanceConstraintViolation(SQLException exception) {
		String message = exception.getMessage();
		return message != null && message.toLowerCase().contains("chk_balance");
	}

	private void rollback(Connection connection, String operation) {
		try {
			connection.rollback();
			logger.warn("Transaction rolled back after failed {}", operation);
		} catch (SQLException rollbackException) {
			logger.error("Unable to roll back transaction after failed {}", operation, rollbackException);
		}
	}

	private void logDatabaseError(String operation, SQLException exception) {
		logger.error("Database operation failed while attempting to {}. SQL state: {}, error code: {}",
			operation, exception.getSQLState(), exception.getErrorCode(), exception);
	}
	
    // ── Row mappers ──────────────────────────────────────────────────────

   private Account mapRowToAccount(ResultSet rs) throws SQLException {
        String accountType = rs.getString("account_type");
        int customerId = rs.getInt("customer_id");
        Date createdDate = rs.getDate("created_date");

        Account account;
        if ("Savings".equals(accountType)) {
            account = new SavingsAccount(customerId, createdDate);
        } else {
            account = new CurrentAccount(customerId, createdDate);
        }

        account.setAccountNumber(rs.getLong("account_number"));
        account.setBalance(rs.getBigDecimal("balance"));
        return account;
    }

    private Customer mapRowToCustomer(ResultSet rs) throws SQLException {
        Customer customer = new Customer(
            rs.getString("customer_name"),
            rs.getString("email"),
            rs.getString("phone")
        );
        customer.setCustomerId(rs.getInt("customer_id"));
        return customer;
    }

    private Transaction mapRowToTransaction(ResultSet rs) throws SQLException {
        Transaction transaction = new Transaction(
            rs.getLong("account_number"),
            rs.getString("transaction_type"),
            rs.getBigDecimal("amount"),
            rs.getString("transaction_reference"),
            rs.getString("transaction_direction"),
            rs.getTimestamp("transaction_date")
        );
        transaction.setTransactionId(rs.getInt("transaction_id"));
        return transaction;
	}
}
