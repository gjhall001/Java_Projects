
/*
Program name: Project_08 (Chapter 8 - Mulit-dimensional Arrays)
Author: Gregory Hall
Date created: 04-04-2025
Program description: The Game: nine heads and tails is described as nine coins being placed in a 3x3 matrix with some face up and some face down. The states are represented with values 0 (heads) and 1 (tails). Each state can be represented as a binary number. There are 512 possibilities, using 0 - 511 to represent all states of the matrix.
Financial Tsunami - Banks lend money to each other. In tough economic times, if a bank goes bankrupt, it may not be able to pay back the loan. If a bank's total assets are under a certain limit, the bank is unsafe. The money it borrowed cannot be returned to the lender, and the lender cannot count the loan in its total assets. Consequently, the lender may also be unsafe, it its total assets are below the limit. This program finds all the unsafe banks. First, the program takes n number of banks and limit as integers. It then reads n lines that describe the information for n banks with IDs from 0 to n-1. Sample data set:
5 201 (n banks and limit)
25 2 1 100.5 4 320.5
125 2 2 40 3 85
175 2 0 125 3 75
75 1 0 125
181 1 2 125
The first number in the line is the bank's balance, the second number indicates the number of banks that borrowed money from the bank, and the rest are pairs of two numbers. Each pair describes a borrower. The first number in the pair is the borrower's ID and the second is the amount borrowed.
 */
import java.util.Scanner;

public class Gregory_Hall_Proj08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int selection, choice;
        do {
            preMenu();
            do {
                System.out.print("Enter your selction (1-2): ");
                selection = input.nextInt();
            } while ((selection != 2) && (selection != 1));

            switch (selection) {
                case 1:
                    int decimal;
                    do {
                        System.out.print("Enter an integer representing the state of the coins: ");
                        decimal = input.nextInt();
                    } while ((decimal < 0) || (decimal > 512));
                    // Print coins
                    printHeadsAndTails(decimalToBinary(decimal));
                    break;
                case 2:
                    System.out.print("Enter the number of banks: ");
                    int numberOfBanks = input.nextInt();
                    System.out.print("Enter the limit: ");
                    int limit = input.nextInt();
                    double[][] banks = new double[numberOfBanks][];
                    banks[0] = new double[6];
                    banks[1] = new double[6];
                    banks[2] = new double[6];
                    banks[3] = new double[4];
                    banks[4] = new double[4];
                    fillArray(banks, input);

                    boolean[] results = unsafeBanks(banks, limit, numberOfBanks);
                    System.out.print("Unsafe banks are ");
                    for (int i = 0; i < results.length; i++) {
                        if (results[i]) {
                            System.out.print(i + " ");
                        }
                    }
                    break;
                default:
                    System.out.println("Invalid entry.");
            }

            postMenu();
            do {
                System.out.print("Enter your choice (1-2): ");
                choice = input.nextInt();
            } while (choice != 1 && choice != 2);

        } while (choice == 1);

        System.out.println("Good-bye!");
    }

    public static String decimalToBinary(int decimal) {
        String binary = Integer.toBinaryString(decimal);
        String binaryNineDigits = String.format("%9s", binary).replace(' ', '0');
        return binaryNineDigits;
    }

    public static void printHeadsAndTails(String binary) {
        // Array to store the 9 binary digits
        int[] temp = new int[9];

        // Convert binary string to int
        for (int i = 0; i < temp.length; i++) {
            temp[i] = (int) binary.charAt(i) - 48;
        }

        for (int i = 0; i < temp.length; i++) {
            if (temp[i] == 0) {
                System.out.print("H");
            } else {
                System.out.print("T");
            }
            // Print new line after 3 element per line
            if ((i + 1) % 3 == 0) {
                System.out.println();
            }
        }
    }

    public static void preMenu() {
        System.out.println("\n============ Main Menu ============");
        System.out.println("1. Game - Nine Heads and Tails");
        System.out.println("2. Financial Tsunami - Banks Lend Money to Each Other");
    }

    public static void postMenu() {
        System.out.println("\n============ Restart or Exit ============");
        System.out.println("1. Re-run the program");
        System.out.println("2. Exit the Program");
    }

    public static void fillArray(double[][] banks, Scanner input) {
        System.out.println("Enter the bank information for the banks.");
        for (int i = 0; i < banks.length; i++) {
            for (int j = 0; j < banks[i].length; j++) {
                banks[i][j] = input.nextDouble();
            }
        }
    }

    // return a boolean array where true means a bank is unsafe
    public static boolean[] unsafeBanks(double[][] banks, int limit, int numberOfBanks) {

        double sum = 0;
        int target = 0;
        boolean[] unsafeBanks = new boolean[banks.length];

        // loop through banks and determine if assets are less than limit
        for (int i = 0; i < banks.length; i++) {
            sum = banks[i][0];
            for (int j = 3; j < banks[i].length; j = j + 2) {
                sum += banks[i][j];
            }
            // if assets less than limit, then bank i is unsafe
            if (sum < limit) {
                unsafeBanks[i] = true;
                target = i;
                contains(banks, target);
            }
        }

        for (int i = 0; i < banks.length; i++) {
            sum = banks[i][0];
            for (int j = 3; j < banks[i].length; j++) {
                sum += banks[i][j];
            }
            if (sum < limit) {
                unsafeBanks[i] = true;
                target = i;
                contains(banks, target);
            }
        }

        return unsafeBanks;
    }

    // search for banks who have loaned money to bank[i]
    public static void contains(double[][] array, int target) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length - 1; j++) {
                if ((int) array[i][j] == target) {
                    array[i][j + 1] = 0;
                }
            }
        }
    }
}