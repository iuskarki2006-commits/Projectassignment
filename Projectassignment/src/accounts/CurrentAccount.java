package accounts;

import exceptions.InvalidAmountException;

public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accNo, String name, double balance, double overdraftLimit) {
        super(accNo, name, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws InvalidAmountException {
        if (amount <= 0)
            throw new InvalidAmountException("Withdrawal must be positive!");

        if (amount > balance + overdraftLimit)
            throw new InvalidAmountException("Exceeded overdraft limit!");

        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    @Override
    public void calculateInterest() {
        System.out.println("Current Account has no interest.");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Account Type: Current");
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}