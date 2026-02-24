package accounts;

import interfaces.Transaction;
import interfaces.AccountOperations;
import exceptions.InvalidAmountException;
import java.io.Serializable;

public abstract class Account implements Transaction, AccountOperations, Serializable {
    private String accountNumber;
    private String accountHolderName;
    protected double balance;  // protected so child classes can access

    // Fixed constructor
    public Account(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
    public double getBalance() { return balance; }

    @Override
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Deposit amount must be positive!");
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    @Override
    public void withdraw(double amount) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Withdrawal amount must be positive!");
        if (amount > balance) throw new InvalidAmountException("Insufficient funds!");
        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    public abstract void calculateInterest();

    @Override
    public void displayDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account No: " + accountNumber);
        System.out.println("Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
}