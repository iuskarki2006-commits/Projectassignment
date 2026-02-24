package main;

import accounts.*;
import utils.FileHandler;
import exceptions.InvalidAmountException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Account> accounts = FileHandler.loadAccounts();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Bank System Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> createAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> transfer();
                case 5 -> displayAccounts();
                case 6 -> System.out.println("Exiting system...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 6);
        FileHandler.saveAccounts(accounts);
    }

    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();
        System.out.println("Select Account Type: 1-Savings 2-Current 3-Fixed Deposit");
        int type = sc.nextInt();
        sc.nextLine();
        switch (type) {
            case 1 -> accounts.add(new SavingsAccount(accNo, name, balance, 4.0));
            case 2 -> accounts.add(new CurrentAccount(accNo, name, balance, 5000));
            case 3 -> accounts.add(new FixedDepositAccount(accNo, name, balance, 12, 6.0));
            default -> System.out.println("Invalid type!");
        }
        System.out.println("Account created successfully!");
        FileHandler.saveAccounts(accounts);
    }

    private static Account findAccount(String accNo) {
        return accounts.stream().filter(a -> a.getAccountNumber().equals(accNo)).findFirst().orElse(null);
    }

    private static void deposit() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        Account acc = findAccount(accNo);
        if (acc != null) {
            System.out.print("Enter amount to deposit: ");
            double amount = sc.nextDouble();
            sc.nextLine();
            try { acc.deposit(amount); }
            catch (Exception e) { System.out.println(e.getMessage()); }
        } else System.out.println("Account not found!");
        FileHandler.saveAccounts(accounts);
    }

    private static void withdraw() {
        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        Account acc = findAccount(accNo);
        if (acc != null) {
            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();
            sc.nextLine();
            try { acc.withdraw(amount); }
            catch (Exception e) { System.out.println(e.getMessage()); }
        } else System.out.println("Account not found!");
        FileHandler.saveAccounts(accounts);
    }

    private static void transfer() {
        System.out.print("Enter Sender Account Number: ");
        String fromAccNo = sc.nextLine();
        Account fromAcc = findAccount(fromAccNo);
        System.out.print("Enter Receiver Account Number: ");
        String toAccNo = sc.nextLine();
        Account toAcc = findAccount(toAccNo);

        if (fromAcc != null && toAcc != null) {
            System.out.print("Enter amount to transfer: ");
            double amount = sc.nextDouble();
            sc.nextLine();
            try {
                fromAcc.withdraw(amount);
                toAcc.deposit(amount);
                System.out.println("Transfer successful!");
            } catch (Exception e) {
                System.out.println("Transfer failed: " + e.getMessage());
            }
        } else System.out.println("Invalid account(s)!");
        FileHandler.saveAccounts(accounts);
    }

    private static void displayAccounts() {
        accounts.forEach(Account::displayDetails);
    }
}