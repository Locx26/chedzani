package com.securetrust.model;

/**
 * Cheque Account extending BaseAccount - demonstrates inheritance and polymorphism.
 * 
 * Features:
 * - Only for employed customers (must provide employer information)
 * - Deposits allowed (any amount)
 * - Withdrawals allowed
 * - NO interest payments
 * - Transaction tracking
 */
public class ChequeAccount extends BaseAccount {
    private String employer;
    private String employerAddress;

    public ChequeAccount(String accountNumber, String employer, String employerAddress) {
        super(accountNumber, AccountType.CHEQUE);
        this.employer = employer;
        this.employerAddress = employerAddress;
    }

    /**
     * Deposits money into the account (typically salary)
     */
    @Override
    public void deposit(double amount) {
        validateAmount(amount);
        balance += amount;
        recordTransaction(TransactionType.DEPOSIT, amount, "Salary deposit of P " + String.format("%.2f", amount));
    }

    /**
     * Withdraws money from the account
     */
    @Override
    public void withdraw(double amount) {
        validateWithdrawal(amount);
        balance -= amount;
        recordTransaction(TransactionType.WITHDRAWAL, amount, "Cheque withdrawal of P " + String.format("%.2f", amount));
    }

    /**
     * Cheque accounts do not earn interest
     */
    @Override
    public void applyMonthlyInterest() {
        throw new UnsupportedOperationException("Cheque accounts do not earn interest");
    }

    /**
     * Validates that account holder is employed
     */
    public static void validateEmployment(String employer, String employerAddress) {
        if (employer == null || employer.trim().isEmpty()) {
            throw new IllegalArgumentException("Employer name is required for cheque account");
        }
        if (employerAddress == null || employerAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("Employer address is required for cheque account");
        }
    }

    // Getters and Setters
    public String getEmployer() { return employer; }
    public void setEmployer(String employer) { this.employer = employer; }

    public String getEmployerAddress() { return employerAddress; }
    public void setEmployerAddress(String employerAddress) { this.employerAddress = employerAddress; }

    @Override
    public String toString() {
        return "Cheque (" + employer + ") - Balance: P " + String.format("%.2f", balance);
    }
}
