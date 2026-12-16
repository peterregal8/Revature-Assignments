package com.banking.utility;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class InputUtility {

    public static Scanner sc = new Scanner(System.in);

    public static int getIntRangeInput(String prompt, int lower, int upper) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("You cannot input an empty line.");
                continue;
            }
            
            if (!input.matches("-?\\d+")) {
            	System.out.println("You cannot input a string.");
            	continue;
            }

            try {
                int choice = Integer.parseInt(input);
                if (choice < lower || choice > upper) {
                    System.out.println("Number must be between " + lower + " and " + upper);
                } else {
                    return choice;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please input an integer between " + lower + " and " + upper);
            }
        }
    }

    public static int getPositiveIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("You cannot input an empty line.");
                continue;
            }
            
            if (!input.matches("-?\\d+")) {
            	System.out.println("You cannot input a string.");
            	continue;
            }

            try {
                int choice = Integer.parseInt(input);
                if (choice <= 0) {
                    System.out.println("Please input a positive number");
                } else {
                    return choice;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please input an integer.");
            }
        }
    }

    public static BigDecimal getBigDecimalInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Please input a valid cash amount!");
                continue;
            }

            try {
                BigDecimal amount = new BigDecimal(input);

                if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("Please input a positive amount");
                    continue;
                }
                
                if (amount.scale() > 2) {
                    System.out.println("Amount can have at most 2 decimal places");
                    continue;
                }
                
                BigDecimal newAmount = amount.setScale(2, java.math.RoundingMode.UNNECESSARY);
                if (newAmount.compareTo(BigDecimal.valueOf(9999999999.99)) > 0) {
                	System.out.println("Amount is too large");
                	continue;
                }

                return newAmount;
            } catch (NumberFormatException e) {
                System.out.println("Please input a valid cash amount!");
            }
        }
    }

    public static long getPositiveLongInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Please input a number!");
                continue;
            }

            try {
                long choice = Long.parseLong(input);
                if (choice <= 0) {
                    System.out.println("Please input a positive number");
                } else {
                    return choice;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please input a number!");
            }
        }
    }

    public static String getNameInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = sc.nextLine().trim();

            if (name.matches(".*\\d.*")) {
                System.out.println("Name cannot contain numbers");
                continue;
            }

            if (name.length() >= 3) {
                return name;
            }

            System.out.println("Name must contain at least 3 characters");
        }
    }

    public static String getEmailInput(String prompt) {
        // Gmail local part must contain at least five characters.
        String emailRegex = "^[A-Za-z0-9]{5,}@gmail\\.com$";

        while (true) {
            System.out.print(prompt);
            String email = sc.nextLine().trim();

            if (email.matches(emailRegex)) {
                return email;
            }

            System.out.println("Please enter a valid Gmail address with at least 5 characters before @gmail.com");
        }
    }

    public static String getPhoneInput(String prompt) {
        String phoneRegex = "^\\d{3}-\\d{3}-\\d{4}$";

        while (true) {
            System.out.print(prompt);
            String phone = sc.nextLine().trim();

            if (phone.matches(phoneRegex)) {
                return phone;
            }

            System.out.println("Phone number must follow the pattern xxx-xxx-xxxx");
        }
    }

    public static String getStringInput(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    public static String getStringChoiceInput(String prompt, List<String> choices) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            if (choices.contains(input)) {
                return input;
            }

            System.out.println("Please enter one of the choices!");
        }
    }
}