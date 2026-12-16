# Banking Management System – Enhancement Objectives

## 1. Improved Validation for Creating a Customer

**Objective:** Improved validation for creating a customer. Instead of just accepting any string the user provides, we should have separate InputUtility methods to validate that the strings aren’t empty, remove any extra whitespace, and compare emails and phone numbers with regular expressions to validate.

**Prompt:**

You are a senior Java developer. Refactor the InputUtility class to validate the inputs that will be sent in to the banking operation methods.

- Create a method `getNameInput` that trims any whitespace, and enforces that the name input should have at least 3 characters. Keep prompting the user until they input a proper name.
- Create a method `getEmailInput` that trims any whitespace, and enforces with a regular expression that there is an ‘@’ in the middle, with a ‘.’ on the right hand side. There should be at least 3 characters before the ‘@’, at least 3 characters in between the ‘@’ and ‘.’, and at least 2 characters after the ‘.’. Keep prompting the user until they input a proper email.
- Create a method `getPhoneInput` that trims any whitespace, and enforces with a regular expression that the phone number follows the pattern xxx-xxx-xxxx. Keep prompting the user until they input a proper phone number.
- Refactor `getPositiveDoubleInput` to `getBigDecimalInput` and only accept an amount with up to 2 decimal places. If one decimal is given, such as 9.7, then the value should be 9.70.
- Refactor the `getIntRangeInput`, `getPositiveIntInput`, `getBigDecimalInput`, and `getPositiveLongInput` classes to also reject just typing the enter key with no input.

---

## 2. Improve Console Logging for Database Operations, and Implement Logging to an External File

**Objective:** Improve console logging for database operations, and implement logging to an external file.

**Prompt:**

You are a senior JDBC application developer. Improve the console logging for the DBOperations so that the user can see the relevant details for successful database calls.

**Requirements:**

- Upon successfully inserting a customer, a message should be printed to the console saying that the customer has been created, along with the generated customer id.
- Upon successfully inserting an account, a message should be printed to the console saying that the account has been created, along with the generated account id.
- Upon a successful deposit or withdrawal, a message should be printed to the console with “Deposit/Withdrawal successful! Balance changed from {old_balance} to {new_balance}”
- Upon a successful transaction entry, a message should be printed to the console with the relevant details.
- Handle SQL exceptions gracefully instead of printing the stack trace.

**Followup:**

Please implement the transfer method as well in a similar fashion.

---

## 3. Use Lambda Expressions and Streams to Filter Transaction Records and Calculate Transaction Summaries

**Objective:** Use Lambda expressions and streams to filter transaction records and calculate transaction summaries.

**Prompt:**

Use the Java Streams API and lambda expressions to enhance the transaction summary in the `viewTransactionHistory` method. With the list of transactions, calculate the total amount deposited, total amount withdrawn, and total number of transfers in and out, as well as the net change in balance. Print these values out before the transaction details section.

**Followup:**

Refactor the `displayTransaction` method to conditionally display transaction references and direction only if they exist for a transfer. The direction should be put in parentheses after TRANSFER, such as TRANSFER (IN) or TRANSFER(OUT). Format the outputting rows such that each column takes up the same amount of space in between the column dividers no matter the size of the text.

---

## 4. Generate Test Cases with AI

**Objective:** Generate test cases with AI.

**Prompt:**

Act as a senior Java developer who writes clean, maintainable unit tests.

Generate a JUnit 5 test class for the `InputUtility.java` class using JUnit5 and Mockito if needed.

**Rules:**

- Follow Arrange, Act, Assert and add a `@DisplayName` to every test.
- Cover every branch of every method, including edge cases.
- Write descriptive comments mentioning which branch each test covers.

---

## 5. Implement Logging for Database Operations

**Objective:** Implement logging for database operations.

**Prompt:**

You are a senior Java database analyst. Use the SLF4J Logging API to display appropriate logging for application behavior, database errors, exceptions, and operational events.

Keep logging logic separate from database operations to maintain clean separation of concerns.

Ensure all exceptions thrown display a meaningful message instead of just printing the stack trace.

**Followup:**

The detailed logs should only be appended to the external file.

Console logs should be in a user friendly format when the operation succeeds.

---

## 6. Check for Code Smells Throughout the Project

**Objective:** Check for code smells throughout the project.

**Prompt:**

You are a senior Java reviewer. List code smells that you can see in this project, ranked by impact. Don't change any code yet, but explain your reasoning for every problem that you see.

**Followup:**

Now fix the code smells by refactoring code and following proper coding standards.