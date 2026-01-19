package com.securetrust.model;

/**
 * Interface defining account operations to demonstrate polymorphism and abstraction.
 * All account types must implement these core operations.
 */
public interface AccountOperations {
    /**
     * Deposits money into the account
     * @param amount The amount to deposit (must be positive)
     * @throws IllegalArgumentException if amount is not positive
     */
    void deposit(double amount);

    /**
     * Withdraws money from the account
     * @param amount The amount to withdraw (must be positive and not exceed balance)
     * @throws IllegalArgumentException if amount is invalid
     * @throws UnsupportedOperationException if account doesn't support withdrawals
     */
    void withdraw(double amount);

    /**
     * Applies monthly interest based on account type and customer type
     */
    void applyMonthlyInterest();

    /**
     * Gets the current account balance
     * @return The current balance
     */
    double getBalance();

    /**
     * Gets transaction history for this account
     * @return List of transactions
     */
    java.util.List<Transaction> getTransactions();
}
