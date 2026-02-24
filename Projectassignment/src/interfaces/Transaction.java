package interfaces;

public interface Transaction {
    void deposit(double amount) throws Exception;
    void withdraw(double amount) throws Exception;
}