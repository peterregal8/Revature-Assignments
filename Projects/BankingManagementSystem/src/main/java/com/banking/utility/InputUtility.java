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
                System.out.println("Please input a number!");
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
                System.out.println("Please input a number!");
            }
        }
    }

    public static int getPositiveIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Please input a number!");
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
                System.out.println("Please input a number!");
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

                return amount.setScale(2, java.math.RoundingMode.UNNECESSARY);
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

            if (name.length() >= 3) {
                return name;
            }

            System.out.println("Name must contain at least 3 characters");
        }
    }

    public static String getEmailInput(String prompt) {
        // [A-Za-z]{3,} = at least 3 before @
        // [A-Za-z0-9.-]{3,} = at least 3 between @ and .
        // [A-Za-z]{2,} = at least 2 after .
        String emailRegex = "^[A-Za-z]{3,}@[A-Za-z0-9.-]{3,}\\.[A-Za-z]{2,}$";

        while (true) {
            System.out.print(prompt);
            String email = sc.nextLine().trim();

            if (email.matches(emailRegex)) {
                return email;
            }

            System.out.println("Please enter a valid email address");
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

