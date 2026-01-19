package com.securetrust.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for all account types demonstrating inheritance and abstraction.
 * Defines common attributes and abstract methods for deposit, withdraw, and interest calculation.
 * Each concrete account type (Savings, Investment, Cheque) implements these methods.
 */
public abstract class BaseAccount implements AccountOperations {
    protected String accountNumber;
    protected Double balance = 0.0;
    protected CustomerType customerType = CustomerType.INDIVIDUAL;
    protected List<Transaction> transactions = new ArrayList<>();
    protected LocalDateTime openedAt = LocalDateTime.now();
    protected AccountType accountType;

    public BaseAccount(String accountNumber, AccountType type) {
        this.accountNumber = accountNumber;
        this.accountType = type;
    }

    /**
     * Abstract method for deposits - implemented by each account type
     */
    @Override
    public abstract void deposit(double amount);

    /**
     * Abstract method for withdrawals - implemented by each account type
     */
    @Override
    public abstract void withdraw(double amount);

    /**
     * Abstract method for interest calculation - rates differ by account type
     */
    @Override
    public abstract void applyMonthlyInterest();

    /**
     * Records a transaction in the account history
     */
    protected void recordTransaction(TransactionType type, double amount, String description) {
        Transaction transaction = new Transaction();
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setBalanceAfter(balance);
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setDescription(description);
        transactions.add(transaction);
    }

    /**
     * Validates that an amount is positive
     */
    protected void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    /**
     * Validates that withdrawal amount is valid
     */
    protected void validateWithdrawal(double amount) {
        validateAmount(amount);
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds. Available: P " + String.format("%.2f", balance));
        }
    }

    // Getters and Setters
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    @Override
    public double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }

    public CustomerType getCustomerType() { return customerType; }
    public void setCustomerType(CustomerType customerType) { this.customerType = customerType; }

    @Override
    public List<Transaction> getTransactions() { return transactions; }
    public void setTransactions(List<Transaction> transactions) { this.transactions = transactions; }

    public LocalDateTime getOpenedAt() { return openedAt; }
    public void setOpenedAt(LocalDateTime openedAt) { this.openedAt = openedAt; }

    public AccountType getAccountType() { return accountType; }
    public void setAccountType(AccountType accountType) { this.accountType = accountType; }
}
