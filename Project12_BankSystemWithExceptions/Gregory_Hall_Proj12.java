/*
Program name: Project_12 (Chapter 12 - Exception Handling and Text I/O)
Author: Gregory Hall
Date created: 05-09-2025
Program description: Implementation of bank Account family classes. The Account class is base class. CheckingAccount and SavingsAccount are derived classes. Two exception classes IllegalAmountException and NoSufficientFundsException are created to handle exceptions.
 */
public class Gregory_Hall_Proj12 {
    public static void main(String[] args) {
        Account[] accounts = new Account[4];
        accounts[0] = new CheckingAccount();
        accounts[0].setId(100);
        accounts[0].setBalance(600);
        accounts[1] = new CheckingAccount();
        accounts[1].setId(101);
        accounts[1].setBalance(800);
        System.out.printf("CA id: %d Initial balance: $%.0f\n", accounts[0].getId(), accounts[0].getBalance());
        System.out.printf("CA id: %d Initial balance: $%.0f\n", accounts[1].getId(), accounts[1].getBalance());
        System.out.println("==================================");
        
        accounts[2] = new SavingAccount();
        accounts[3] = new SavingAccount();
        accounts[2].setId(102);
        accounts[2].setBalance(5000);
        ((SavingAccount) accounts[2]).setInterestRate(15);
        accounts[3].setId(103);
        accounts[3].setBalance(12000);
        ((SavingAccount) accounts[3]).setInterestRate(12);
        System.out.printf("SA id: %d, balance: $%.0f Interest rate: %.0f%%\n", accounts[2].getId(), accounts[2].getBalance(), ((SavingAccount) accounts[2]).getInterestRate());
        System.out.printf("SA id: %d, balance: $%.0f Interest rate: %.0f%%\n", accounts[3].getId(), accounts[3].getBalance(), ((SavingAccount) accounts[3]).getInterestRate());
        System.out.println("==================================");

        accounts[0].deposit(300);
        System.out.println("Deposit $300 CA " + accounts[0].getId());
        accounts[1].deposit(120);
        System.out.println("Deposit $120 CA " + accounts[1].getId());
        System.out.println("==================================");

        accounts[2].deposit(600);
        System.out.printf("Deposit $600 %3s %d\n", "SA", accounts[2].getId());
        accounts[3].deposit(2500);
        System.out.printf("Deposit $2500 %2s %d\n", "SA", accounts[3].getId());
        System.out.println("==================================");
        
        System.out.println("Withdraw -$50 CA " + accounts[0].getId());
        accounts[0].withdraw(-50);
        System.out.println("Withdraw $60 CA " + accounts[1].getId());
        accounts[1].withdraw(60);
        System.out.println("==================================");

        System.out.printf("Withdraw $200 %6s%d\n", "SA ", accounts[2].getId());
        accounts[2].withdraw(200);
        System.out.printf("Withdraw $16000 %4s%d\n", "SA ", accounts[3].getId());
        accounts[3].withdraw(16000);
        System.out.println("==================================");

        System.out.println("Updated Account Information:");
        System.out.println("==================================");
        System.out.println(accounts[0].toString());
        System.out.println(accounts[1].toString());
        System.out.println();
        ((SavingAccount) accounts[2]).addInterest();
        ((SavingAccount) accounts[3]).addInterest();
        System.out.println(accounts[2].toString());
        System.out.println(accounts[3].toString());
    }
}