package com.securetrust.model;

/**
 * Investment Account extending BaseAccount - demonstrates inheritance and polymorphism.
 * 
 * Features:
 * - Minimum opening balance: BWP 500.00
 * - Deposits allowed (any amount)
 * - Withdrawals allowed
 * - Higher interest than savings: 5% annual for individuals, 10% annual for companies
 * - Transaction tracking
 */
public class InvestmentAccount extends BaseAccount {
    private static final double MINIMUM_OPENING_BALANCE = 500.00;

    public InvestmentAccount(String accountNumber) {
        super(accountNumber, AccountType.INVESTMENT);
    }

    /**
     * Deposits money into the account
     */
    @Override
    public void deposit(double amount) {
        validateAmount(amount);
        balance += amount;
        recordTransaction(TransactionType.DEPOSIT, amount, "Investment deposit of P " + String.format("%.2f", amount));
    }

    /**
     * Withdraws money from the account
     */
    @Override
    public void withdraw(double amount) {
        validateWithdrawal(amount);
        balance -= amount;
        recordTransaction(TransactionType.WITHDRAWAL, amount, "Investment withdrawal of P " + String.format("%.2f", amount));
    }

    /**
     * Applies monthly interest based on customer type
     * Individual: 5% annual (0.05 / 12 per month)
     * Company: 10% annual (0.10 / 12 per month)
     */
    @Override
    public void applyMonthlyInterest() {
        double annualRate = customerType == CustomerType.COMPANY ? 0.10 : 0.05;
        double monthlyInterest = balance * (annualRate / 12);
        balance += monthlyInterest;
        recordTransaction(TransactionType.INTEREST, monthlyInterest, "Investment interest: P " + String.format("%.2f", monthlyInterest));
    }

    /**
     * Validates opening balance for investment account
     */
    public static void validateOpeningBalance(double amount) {
        if (amount < MINIMUM_OPENING_BALANCE) {
            throw new IllegalArgumentException("Investment account requires minimum opening balance of P " + String.format("%.2f", MINIMUM_OPENING_BALANCE));
        }
    }

    @Override
    public String toString() {
        return "Investment - Balance: P " + String.format("%.2f", balance);
    }
}
