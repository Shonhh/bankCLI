import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bank {
    private double balance;
    private final ArrayList<Transaction> transactionHistory = new ArrayList<>();

    public Bank(double initialBalance) {
        if (initialBalance < 0.00) throw new IllegalArgumentException("Initial balance cannot be negative. Please enter a non-negative number for the initial balance.");
        balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive.");
        balance += amount;
        transactionHistory.add(new Transaction("Deposit", amount));
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive.");
        if (amount > balance) throw new IllegalArgumentException("Insufficient funds for withdrawal.");
        balance -= amount;
        transactionHistory.add(new Transaction("Withdrawal", amount));
    }
}