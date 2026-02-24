package accounts;

public class FixedDepositAccount extends Account {
    private int depositTerm; // months
    private double interestRate;

    public FixedDepositAccount(String accNo, String name, double balance, int depositTerm, double interestRate) {
        super(accNo, name, balance);  // fixed super call
        this.depositTerm = depositTerm;
        this.interestRate = interestRate;
    }

    @Override
    public void calculateInterest() {
        double interest = balance * interestRate * depositTerm / 1200;
        System.out.println("Fixed Deposit Interest: " + interest);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Account Type: Fixed Deposit");
        System.out.println("Term: " + depositTerm + " months");
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}