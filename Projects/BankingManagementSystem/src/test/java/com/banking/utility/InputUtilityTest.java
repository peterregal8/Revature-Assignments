package com.banking.utility;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class InputUtilityTest {

    private void setInput(String input) {
        InputUtility.sc = new java.util.Scanner(
            new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8))
        );
    }

    @AfterEach
    void resetScanner() {
        InputUtility.sc = new java.util.Scanner(System.in);
    }

    @Test
    @DisplayName("getIntRangeInput returns a value inside the requested range")
    void getIntRangeInput_returnsValidChoice() {
        // Arrange
        setInput("5\n");

        // Act
        int result = InputUtility.getIntRangeInput("Choice: ", 1, 10);

        // Assert
        assertEquals(5, result);
    }

    @Test
    @DisplayName("getIntRangeInput rejects empty input")
    void getIntRangeInput_rejectsEmptyInput() {
        // Arrange
        setInput("\n3\n");

        // Act
        int result = InputUtility.getIntRangeInput("Choice: ", 1, 10);

        // Assert
        assertEquals(3, result);
    }
    
    @Test
    @DisplayName("getIntRangeInput rejects below-range input")
    void getIntRangeInput_rejectsBelowRangeInput() {
    	// Arrange
        setInput("0\n5\n");
        
        // Act
        int result = InputUtility.getIntRangeInput("Choice: ", 1, 10);
        
        // Assert
        assertEquals(5, result);
    }

    @Test
    @DisplayName("getIntRangeInput rejects out-of-range input")
    void getIntRangeInput_rejectsOutOfRangeInput() {
        // Arrange
        setInput("11\n4\n");

        // Act
        int result = InputUtility.getIntRangeInput("Choice: ", 1, 10);

        // Assert
        assertEquals(4, result);
    }

    @Test
    @DisplayName("getIntRangeInput rejects non-numeric input")
    void getIntRangeInput_rejectsNonNumericInput() {
        // Arrange
        setInput("abc\n7\n");

        // Act
        int result = InputUtility.getIntRangeInput("Choice: ", 1, 10);

        // Assert
        assertEquals(7, result);
    }
    
    @Test
    @DisplayName("getIntRangeInput accepts the lower boundary")
    void getIntRangeInput_acceptsLowerBoundary() {
    	// Arrange
        setInput("1\n");
        
        // Act/assert
        assertEquals(1, InputUtility.getIntRangeInput("Choice: ", 1, 10));
    }

    @Test
    @DisplayName("getIntRangeInput accepts the upper boundary")
    void getIntRangeInput_acceptsUpperBoundary() {
    	// Arrange
        setInput("10\n");
        
        // Act/assert
        assertEquals(10, InputUtility.getIntRangeInput("Choice: ", 1, 10));
    }
    

    @Test
    @DisplayName("getPositiveIntInput returns a positive integer")
    void getPositiveIntInput_returnsPositiveInteger() {
        // Arrange
        setInput("42\n");

        // Act
        int result = InputUtility.getPositiveIntInput("Integer: ");

        // Assert
        assertEquals(42, result);
    }

    @Test
    @DisplayName("getPositiveIntInput rejects empty input")
    void getPositiveIntInput_rejectsEmptyInput() {
        // Arrange
        setInput("\n8\n");

        // Act
        int result = InputUtility.getPositiveIntInput("Integer: ");

        // Assert
        assertEquals(8, result);
    }

    @Test
    @DisplayName("getPositiveIntInput rejects zero and negative values")
    void getPositiveIntInput_rejectsNonPositiveValues() {
        // Arrange
        setInput("0\n-5\n6\n");

        // Act
        int result = InputUtility.getPositiveIntInput("Integer: ");

        // Assert
        assertEquals(6, result);
    }
    

    @Test
    @DisplayName("getPositiveIntInput rejects non-numeric input")
    void getPositiveIntInput_rejectsNonNumericInput() {
        // Arrange
        setInput("twenty\n9\n");

        // Act
        int result = InputUtility.getPositiveIntInput("Integer: ");

        // Assert
        assertEquals(9, result);
    }

    @Test
    @DisplayName("getPositiveIntInput rejects an integer outside the int range")
    void getPositiveIntInput_rejectsIntegerOverflow() {
        // Branch: Numeric input exceeds Integer limits and reaches NumberFormatException handling.
        setInput("999999999999\n9\n");

        int result = InputUtility.getPositiveIntInput("Integer: ");

        assertEquals(9, result);
    }

    @Test
    @DisplayName("getBigDecimalInput returns an amount with two decimal places")
    void getBigDecimalInput_formatsOneDecimal() {
        // Arrange
        setInput("9.7\n");

        // Act
        BigDecimal result =
            InputUtility.getBigDecimalInput("Amount: ");

        // Assert
        assertEquals(new BigDecimal("9.70"), result);
    }

    @Test
    @DisplayName("getBigDecimalInput preserves an amount with two decimal places")
    void getBigDecimalInput_preservesTwoDecimalPlaces() {
        // Arrange
        setInput("12.34\n");

        // Act
        BigDecimal result =
            InputUtility.getBigDecimalInput("Amount: ");

        // Assert
        assertEquals(new BigDecimal("12.34"), result);
    }
    
    @Test
    @DisplayName("getBigDecimalInput formats a whole number to two decimal places")
    void getBigDecimalInput_formatsWholeNumber() {
    	// Arrange
        setInput("50\n");
        
        // Act/assert
        assertEquals(new BigDecimal("50.00"),
            InputUtility.getBigDecimalInput("Amount: "));
    }

    @Test
    @DisplayName("getBigDecimalInput rejects empty input")
    void getBigDecimalInput_rejectsEmptyInput() {
        // Arrange
        setInput("\n15.00\n");

        // Act
        BigDecimal result =
            InputUtility.getBigDecimalInput("Amount: ");

        // Assert
        assertEquals(new BigDecimal("15.00"), result);
    }

    @Test
    @DisplayName("getBigDecimalInput rejects zero and negative amounts")
    void getBigDecimalInput_rejectsNonPositiveAmounts() {
        // Arrange
        setInput("0\n-12.50\n20.25\n");

        // Act
        BigDecimal result =
            InputUtility.getBigDecimalInput("Amount: ");

        // Assert
        assertEquals(new BigDecimal("20.25"), result);
    }

    @Test
    @DisplayName("getBigDecimalInput rejects more than two decimal places")
    void getBigDecimalInput_rejectsExcessDecimalPlaces() {
        // Arrange
        setInput("10.123\n10.12\n");

        // Act
        BigDecimal result =
            InputUtility.getBigDecimalInput("Amount: ");

        // Assert
        assertEquals(new BigDecimal("10.12"), result);
    }

    @Test
    @DisplayName("getBigDecimalInput rejects non-numeric input")
    void getBigDecimalInput_rejectsNonNumericInput() {
        // Arrange
        setInput("cash\n25.50\n");

        // Act
        BigDecimal result =
            InputUtility.getBigDecimalInput("Amount: ");

        // Assert
        assertEquals(new BigDecimal("25.50"), result);
    }

    @Test
    @DisplayName("getPositiveLongInput returns a positive long")
    void getPositiveLongInput_returnsPositiveLong() {
        // Arrange
        setInput("12345678901\n");

        // Act
        long result =
            InputUtility.getPositiveLongInput("Account: ");

        // Assert
        assertEquals(12345678901L, result);
    }

    @Test
    @DisplayName("getPositiveLongInput rejects empty input")
    void getPositiveLongInput_rejectsEmptyInput() {
        // Arrange
        setInput("\n100\n");

        // Act
        long result =
            InputUtility.getPositiveLongInput("Account: ");

        // Assert
        assertEquals(100L, result);
    }

    @Test
    @DisplayName("getPositiveLongInput rejects zero and negative values")
    void getPositiveLongInput_rejectsNonPositiveValues() {
        // Arrange
        setInput("0\n-100\n200\n");

        // Act
        long result =
            InputUtility.getPositiveLongInput("Account: ");

        // Assert
        assertEquals(200L, result);
    }

    @Test
    @DisplayName("getPositiveLongInput rejects non-numeric input")
    void getPositiveLongInput_rejectsNonNumericInput() {
        // Arrange
        setInput("account\n300\n");

        // Act
        long result =
            InputUtility.getPositiveLongInput("Account: ");

        // Assert
        assertEquals(300L, result);
    }

    @Test
    @DisplayName("getNameInput accepts a name with at least three characters")
    void getNameInput_acceptsValidName() {
        // Arrange
        setInput("  Peter  \n");

        // Act
        String result =
            InputUtility.getNameInput("Name: ");

        // Assert
        assertEquals("Peter", result);
    }

    @Test
    @DisplayName("getNameInput rejects names shorter than three characters")
    void getNameInput_rejectsShortName() {
        // Arrange
        setInput("Jo\nMary\n");

        // Act
        String result =
            InputUtility.getNameInput("Name: ");

        // Assert
        assertEquals("Mary", result);
    }
    
    @Test
    @DisplayName("getNameInput accepts a name with exactly three characters")
    void getNameInput_acceptsMinimumLengthName() {
    	// Arrange
        setInput("Bob\n");
        
        // Act/assert
        assertEquals("Bob", InputUtility.getNameInput("Name: "));
    }

    @Test
    @DisplayName("getNameInput rejects whitespace-only input")
    void getNameInput_rejectsBlankName() {
        // Arrange
        setInput("   \nJane\n");

        // Act
        String result =
            InputUtility.getNameInput("Name: ");

        // Assert
        assertEquals("Jane", result);
    }

    @Test
    @DisplayName("getNameInput rejects names containing numbers")
    void getNameInput_rejectsNumbersInName() {
        // Branch: A name containing digits is rejected before length validation.
        setInput("Pete3r\nPeter\n");

        String result = InputUtility.getNameInput("Name: ");

        assertEquals("Peter", result);
    }

    @Test
    @DisplayName("getEmailInput accepts a Gmail address with five local characters")
    void getEmailInput_acceptsGmailAddress() {
        // Arrange: At least five alphanumeric characters precede @gmail.com.
        setInput("  peter1@gmail.com  \n");

        // Act
        String result = InputUtility.getEmailInput("Email: ");

        // Assert
        assertEquals("peter1@gmail.com", result);
    }

    @Test
    @DisplayName("getEmailInput rejects fewer than five local characters")
    void getEmailInput_rejectsShortGmailLocalPart() {
        // Branch: The local part has fewer than five characters.
        setInput("john@gmail.com\npetra@gmail.com\n");

        String result = InputUtility.getEmailInput("Email: ");

        assertEquals("petra@gmail.com", result);
    }

    @Test
    @DisplayName("getEmailInput rejects an address on a non-Gmail domain")
    void getEmailInput_rejectsNonGmailDomain() {
        // Branch: The address is otherwise valid but ends with another domain.
        setInput("peter@example.com\npeter@gmail.com\n");

        String result = InputUtility.getEmailInput("Email: ");

        assertEquals("peter@gmail.com", result);
    }

    @Test
    @DisplayName("getEmailInput rejects Gmail address with an incorrect suffix")
    void getEmailInput_rejectsIncorrectGmailSuffix() {
        // Branch: The suffix is close to Gmail but is not exactly @gmail.com.
        setInput("peter@gmailnet.com\npeter@gmail.com\n");

        String result = InputUtility.getEmailInput("Email: ");

        assertEquals("peter@gmail.com", result);
    }

    @Test
    @DisplayName("getEmailInput rejects a Gmail address with invalid local characters")
    void getEmailInput_rejectsInvalidLocalCharacters() {
        // Branch: Punctuation is rejected in the Gmail local part.
        setInput("peter.one@gmail.com\npeter1@gmail.com\n");

        String result = InputUtility.getEmailInput("Email: ");

        assertEquals("peter1@gmail.com", result);
    }


    @Test
    @DisplayName("getPhoneInput accepts a formatted phone number")
    void getPhoneInput_acceptsValidPhoneNumber() {
        // Arrange
        setInput("  123-456-7890  \n");

        // Act
        String result =
            InputUtility.getPhoneInput("Phone: ");

        // Assert
        assertEquals("123-456-7890", result);
    }

    @Test
    @DisplayName("getPhoneInput rejects invalid phone formats")
    void getPhoneInput_rejectsInvalidPhoneFormat() {
        // Arrange
        setInput("1234567890\n123-45-7890\n123-456-789\n"
            + "123-456-7890\n");

        // Act
        String result =
            InputUtility.getPhoneInput("Phone: ");

        // Assert
        assertEquals("123-456-7890", result);
    }

    @Test
    @DisplayName("getPhoneInput rejects blank phone input")
    void getPhoneInput_rejectsBlankPhone() {
        // Arrange
        setInput("\n123-456-7890\n");

        // Act
        String result =
            InputUtility.getPhoneInput("Phone: ");

        // Assert
        assertEquals("123-456-7890", result);
    }

    @Test
    @DisplayName("getStringInput trims whitespace and returns the input")
    void getStringInput_trimsAndReturnsInput() {
        // Arrange
        setInput("  hello world  \n");

        // Act
        String result =
            InputUtility.getStringInput("Text: ");

        // Assert
        assertEquals("hello world", result);
    }

    @Test
    @DisplayName("getStringInput accepts an empty line")
    void getStringInput_acceptsEmptyInput() {
        // Arrange
        setInput("\n");

        // Act
        String result =
            InputUtility.getStringInput("Text: ");

        // Assert
        assertEquals("", result);
    }

    @Test
    @DisplayName("getStringChoiceInput accepts a listed choice")
    void getStringChoiceInput_acceptsValidChoice() {
        // Arrange
        setInput("Savings\n");
        List<String> choices =
            Arrays.asList("Savings", "Current");

        // Act
        String result =
            InputUtility.getStringChoiceInput("Account type: ", choices);

        // Assert
        assertEquals("Savings", result);
    }

    @Test
    @DisplayName("getStringChoiceInput trims input and rejects unlisted choices")
    void getStringChoiceInput_rejectsInvalidChoice() {
        // Arrange
        setInput(" Checking \n Current \n");
        List<String> choices =
            Arrays.asList("Savings", "Current");

        // Act
        String result =
            InputUtility.getStringChoiceInput("Account type: ", choices);

        // Assert
        assertEquals("Current", result);
    }

    @Test
    @DisplayName("getStringChoiceInput rejects a blank choice")
    void getStringChoiceInput_rejectsBlankChoice() {
        // Arrange
        setInput("\nSavings\n");
        List<String> choices =
            Arrays.asList("Savings", "Current");

        // Act
        String result =
            InputUtility.getStringChoiceInput("Account type: ", choices);

        // Assert
        assertEquals("Savings", result);
    }

    @Test
    @DisplayName("getStringChoiceInput throws when choices list is empty")
    void getStringChoiceInput_throwsWithEmptyList() {
        setInput("anything\nSavings\n");
        List<String> choices = List.of();
        assertThrows(java.util.NoSuchElementException.class,
            () -> InputUtility.getStringChoiceInput("Choice: ", choices));
    }

    @Test
    @DisplayName("getIntRangeInput rejects a string distinctly from an integer")
    void getIntRangeInput_rejectsStringInput() {
        // Branch: Alphabetic input matches neither the signed-integer pattern nor the valid range branch.
        setInput("abc\n7\n");

        int result = InputUtility.getIntRangeInput("Choice: ", 1, 10);

        assertEquals(7, result);
    }

    @Test
    @DisplayName("getIntRangeInput rejects an integer outside the int range")
    void getIntRangeInput_rejectsIntegerOverflow() {
        // Branch: Numeric input parses beyond Integer limits and reaches NumberFormatException handling.
        setInput("999999999999\n5\n");

        int result = InputUtility.getIntRangeInput("Choice: ", 1, 10);

        assertEquals(5, result);
    }
}
