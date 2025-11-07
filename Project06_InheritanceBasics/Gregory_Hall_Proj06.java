
/*
Program name: Project_06 (Chapter 6 - Methods)
Author: Gregory Hall
Date created: 02-27-2025
Program description: This program has two sub-projects, 1.) check password and 2.) credit card number validation. 
 */
import java.util.Scanner;

public class Gregory_Hall_Proj06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String response;

        // do-while loop to run the program again
        do {
            response = "";

            System.out.print(
                    "Enter a password. (Valid password: minimum eight characters, only letters " +
                            "and digits, and least two digits): ");
            String password = input.next();

            // If password is invalid, while loop will run until valid password is provided
            while (!passwordValidation(password)) {
                System.out.println("Invalid password.");
                System.out.print(
                        "Enter a password. (Valid password: minimum eight characters, only letters " +
                                "and digits, and least two digits): ");
                password = input.next();
            }

            if (passwordValidation(password)) {
                System.out.println("Valid password.");
            }

            System.out.print("Enter a credit card number as a long integer: ");
            long creditCardNumber = input.nextLong();
            String cardType = "";

            // Obtain first 4 prefix digits of credit card number
            long prefix = getPrefix(creditCardNumber, 4);
            System.out.println("Credit Card prefix(4 digits): " + prefix);

            // If the prefix digits match the beginning of the credit card number,
            // the credit card type is assigned
            if (prefixMatched(creditCardNumber, (int) prefix) && ((int) prefix / 1000 == 4)) {
                cardType = "Visa card";
            } else if (prefixMatched(creditCardNumber, (int) prefix) && ((int) prefix / 1000 == 5)) {
                cardType = "Master card";
            } else if (prefixMatched(creditCardNumber, (int) prefix) && ((int) prefix / 100 == 37)) {
                cardType = "American Express card";
            } else if (prefixMatched(creditCardNumber, (int) prefix) && ((int) prefix / 1000 == 6)) {
                cardType = "Discovery card";
            } else {
                cardType = "N/A";
            }

            System.out.println("Credit Card type: " + cardType);

            if (isValid(creditCardNumber)) {

                System.out.println(creditCardNumber + " is valid");

            } else {
                System.out.println(creditCardNumber + " is invalid");
            }

            do {
                System.out.print("Do it again? (Y/N): ");
                response = input.next();
            } while (!response.equalsIgnoreCase("Y") && !response.equalsIgnoreCase("N"));

            System.out.println();

        } while (response.equalsIgnoreCase("Y"));

        System.out.println("Good-bye!");
    } // **********End of main method**********

    public static boolean passwordValidation(String password) {
        int stringLength = password.length();
        boolean letterAndDigitValidation = true;
        int digitCount = 0;

        // Validate that each char is either a digit or letter, if not the loop
        // terminates and boolean letterAndDigitValidation is false
        for (int i = 0; i < stringLength; i++) {
            if ((!Character.isDigit(password.charAt(i))) && (!Character.isLetter(password.charAt(i)))) {
                letterAndDigitValidation = false;
                break;
            }
        }

        // Validate the number of digits
        for (int i = 0; i < stringLength; i++) {
            if (Character.isDigit(password.charAt(i))) {
                digitCount++;
            }
        }

        return ((stringLength >= 8) && (letterAndDigitValidation) && (digitCount >= 2));
    }

    // Return true if the card number is valid
    public static boolean isValid(long number) {
        int total = sumOfDoubleEventPlace(number) + sumOfOddPlace(number);
        return (total % 10 == 0);
    }

    // Return the sum of every second digit from right to left
    public static int sumOfDoubleEventPlace(long number) {
        String creditCardString = "" + number;
        int stringLength = getSized(number);
        int convertToInt = 0, evenSum = 0;

        for (int i = stringLength - 2; i >= 0; i = i - 2) {
            convertToInt = ((int) creditCardString.charAt(i) - 48) * 2;
            evenSum += getDigit(convertToInt);
        }

        return evenSum;
    }

    // Return this number if it is a single digit, otherwise, return the sum of the
    // two digits
    public static int getDigit(int number) {

        int firstDigit = 0, secondDigit = 0;
        if (number < 9) {
            return number;
        } else {
            firstDigit = (number / 10) % 10;
            secondDigit = number % 10;
            return firstDigit + secondDigit;
        }
    }

    // Return the sum of all digits in the odd places from right to left in the card
    // number
    public static int sumOfOddPlace(long number) {
        String creditCardString = "" + number;
        int stringLength = getSized(number);
        int oddSum = 0;

        for (int i = stringLength - 1; i >= 0; i = i - 2) {
            oddSum += (int) creditCardString.charAt(i) - 48;
        }

        return oddSum;
    }

    // Return true if the number d is a prefix for number
    public static boolean prefixMatched(long number, int d) {
        long prefix = getPrefix(number, 4);

        return ((long) d == prefix);
    }

    public static int getSized(long d) {
        String creditCardString = "" + d;
        int stringLength = creditCardString.length();
        return stringLength;
    }

    // Return the first k number of digits from number. If the number
    // of digits in number is less than k, return number
    public static long getPrefix(long number, int k) {
        String creditCardString = Long.toString(number);
        int stringLength = getSized(number);
        if (stringLength < k) {
            return number;
        } else {
            String ccPrefix = creditCardString.substring(0, k);
            return (Long.parseLong(ccPrefix));
        }
    }
}