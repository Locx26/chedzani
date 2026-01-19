package com.securetrust.model;

/**
 * Represents a Savings Account with deposits, interest calculations, and transaction tracking.
 * Inherits from BaseAccount demonstrating inheritance and polymorphism.
 * 
 * Features:
 * - Deposits allowed
 * - Withdrawals NOT allowed
 * - Monthly interest: 2.5% annual for individuals, 7.5% annual for companies
 * - Transaction tracking
 */
public class SavingsAccount extends BaseAccount {

    public SavingsAccount(String accountNumber) {
        super(accountNumber, AccountType.SAVINGS);
    }

    /**
     * Deposits money into the account
     */
    @Override
    public void deposit(double amount) {
        validateAmount(amount);
        balance += amount;
        recordTransaction(TransactionType.DEPOSIT, amount, "Deposit of P " + String.format("%.2f", amount));
    }

    /**
     * Withdrawals are not supported for savings accounts
     */
    @Override
    public void withdraw(double amount) {
        throw new UnsupportedOperationException("Withdrawals are not supported for savings accounts");
    }

    /**
     * Applies monthly interest based on customer type
     * Individual: 2.5% annual (0.025 / 12 per month)
     * Company: 7.5% annual (0.075 / 12 per month)
     */
    @Override
    public void applyMonthlyInterest() {
        double annualRate = customerType == CustomerType.COMPANY ? 0.075 : 0.025;
        double monthlyInterest = balance * (annualRate / 12);
        balance += monthlyInterest;
        recordTransaction(TransactionType.INTEREST, monthlyInterest, "Monthly interest: P " + String.format("%.2f", monthlyInterest));
    }


    @Override
    public String toString() {
        return "Savings - Balance: P " + String.format("%.2f", balance);
    }
}
