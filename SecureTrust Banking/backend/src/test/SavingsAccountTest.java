package com.securetrust.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for all account types demonstrating polymorphism
 */
class SavingsAccountTest {

    // ===== SAVINGS ACCOUNT TESTS =====
    @Test
    void savingsDeposit_increases_balance() {
        SavingsAccount acc = new SavingsAccount("SAV-TEST-001");
        acc.deposit(3000.50);
        assertEquals(3000.50, acc.getBalance(), 0.01);
    }

    @Test
    void savingsApplyMonthlyInterest_adds_correct_amount_individual() {
        SavingsAccount acc = new SavingsAccount("SAV-TEST-002");
        acc.setCustomerType(CustomerType.INDIVIDUAL);
        acc.deposit(12000);

        acc.applyMonthlyInterest();
        double expectedInterest = 12000 * (0.025 / 12);
        assertEquals(12000 + expectedInterest, acc.getBalance(), 0.01);
    }

    @Test
    void savingsApplyMonthlyInterest_adds_correct_amount_company() {
        SavingsAccount acc = new SavingsAccount("SAV-TEST-003");
        acc.setCustomerType(CustomerType.COMPANY);
        acc.deposit(12000);

        acc.applyMonthlyInterest();
        double expectedInterest = 12000 * (0.075 / 12);
        assertEquals(12000 + expectedInterest, acc.getBalance(), 0.01);
    }

    @Test
    void savingsNegativeDeposit_throws_exception() {
        SavingsAccount acc = new SavingsAccount("SAV-TEST-004");
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(-500));
    }

    @Test
    void savingsWithdraw_throws_exception() {
        SavingsAccount acc = new SavingsAccount("SAV-TEST-005");
        acc.deposit(1000);
        assertThrows(UnsupportedOperationException.class, () -> acc.withdraw(100));
    }

    @Test
    void savingsTransactions_recorded() {
        SavingsAccount acc = new SavingsAccount("SAV-TEST-006");
        acc.deposit(1000);
        acc.applyMonthlyInterest();
        
        assertEquals(2, acc.getTransactions().size());
        assertEquals(TransactionType.DEPOSIT, acc.getTransactions().get(0).getType());
        assertEquals(TransactionType.INTEREST, acc.getTransactions().get(1).getType());
    }

    // ===== INVESTMENT ACCOUNT TESTS =====
    @Test
    void investmentDeposit_increases_balance() {
        InvestmentAccount acc = new InvestmentAccount("INV-TEST-001");
        acc.deposit(1000);
        assertEquals(1000, acc.getBalance(), 0.01);
    }

    @Test
    void investmentWithdraw_decreases_balance() {
        InvestmentAccount acc = new InvestmentAccount("INV-TEST-002");
        acc.deposit(5000);
        acc.withdraw(1000);
        assertEquals(4000, acc.getBalance(), 0.01);
    }

    @Test
    void investmentWithdraw_insufficient_funds_throws() {
        InvestmentAccount acc = new InvestmentAccount("INV-TEST-003");
        acc.deposit(1000);
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(2000));
    }

    @Test
    void investmentApplyMonthlyInterest_individual() {
        InvestmentAccount acc = new InvestmentAccount("INV-TEST-004");
        acc.setCustomerType(CustomerType.INDIVIDUAL);
        acc.deposit(10000);

        acc.applyMonthlyInterest();
        double expectedInterest = 10000 * (0.05 / 12);
        assertEquals(10000 + expectedInterest, acc.getBalance(), 0.01);
    }

    @Test
    void investmentApplyMonthlyInterest_company() {
        InvestmentAccount acc = new InvestmentAccount("INV-TEST-005");
        acc.setCustomerType(CustomerType.COMPANY);
        acc.deposit(10000);

        acc.applyMonthlyInterest();
        double expectedInterest = 10000 * (0.10 / 12);
        assertEquals(10000 + expectedInterest, acc.getBalance(), 0.01);
    }

    @Test
    void investmentMinimumBalance_validation() {
        assertThrows(IllegalArgumentException.class, () -> {
            InvestmentAccount.validateOpeningBalance(400);
        });
    }

    @Test
    void investmentMinimumBalance_accepted() {
        assertDoesNotThrow(() -> {
            InvestmentAccount.validateOpeningBalance(500);
        });
    }

    // ===== CHEQUE ACCOUNT TESTS =====
    @Test
    void chequeDeposit_increases_balance() {
        ChequeAccount acc = new ChequeAccount("CHQ-TEST-001", "Test Corp", "123 Street");
        acc.deposit(5000);
        assertEquals(5000, acc.getBalance(), 0.01);
    }

    @Test
    void chequeWithdraw_decreases_balance() {
        ChequeAccount acc = new ChequeAccount("CHQ-TEST-002", "Test Corp", "123 Street");
        acc.deposit(3000);
        acc.withdraw(500);
        assertEquals(2500, acc.getBalance(), 0.01);
    }

    @Test
    void chequeInterest_not_supported() {
        ChequeAccount acc = new ChequeAccount("CHQ-TEST-003", "Test Corp", "123 Street");
        assertThrows(UnsupportedOperationException.class, () -> acc.applyMonthlyInterest());
    }

    @Test
    void chequeEmployment_validation() {
        assertThrows(IllegalArgumentException.class, () -> {
            ChequeAccount.validateEmployment("", "Address");
        });
    }

    @Test
    void chequeEmploymentAddress_validation() {
        assertThrows(IllegalArgumentException.class, () -> {
            ChequeAccount.validateEmployment("Corp", "");
        });
    }

    // ===== POLYMORPHISM TESTS =====
    @Test
    void polymorphic_array_test() {
        BaseAccount[] accounts = {
            new SavingsAccount("SAV-POLY-001"),
            new InvestmentAccount("INV-POLY-001"),
            new ChequeAccount("CHQ-POLY-001", "Corp", "Address")
        };

        for (BaseAccount acc : accounts) {
            acc.deposit(1000);
            assertEquals(1000, acc.getBalance(), 0.01);
        }
    }

    @Test
    void polymorphic_interface_test() {
        AccountOperations[] operations = {
            new SavingsAccount("SAV-OPS-001"),
            new InvestmentAccount("INV-OPS-001"),
            new ChequeAccount("CHQ-OPS-001", "Corp", "Address")
        };

        for (AccountOperations op : operations) {
            op.deposit(2000);
            assertEquals(2000, op.getBalance(), 0.01);
        }
    }

    @Test
    void interest_rate_variance() {
        // Test that different account types have different interest rates
        SavingsAccount savings = new SavingsAccount("SAV-INT-001");
        savings.setCustomerType(CustomerType.INDIVIDUAL);
        savings.deposit(12000);
        
        InvestmentAccount investment = new InvestmentAccount("INV-INT-001");
        investment.setCustomerType(CustomerType.INDIVIDUAL);
        investment.deposit(12000);

        double beforeSavings = savings.getBalance();
        double beforeInvestment = investment.getBalance();

        savings.applyMonthlyInterest();
        investment.applyMonthlyInterest();

        double savingsInterest = savings.getBalance() - beforeSavings;
        double investmentInterest = investment.getBalance() - beforeInvestment;

        // Investment interest should be higher than savings interest
        assertTrue(investmentInterest > savingsInterest);
    }

    @Test
    void company_vs_individual_interest() {
        // Same account type, different customer types
        InvestmentAccount individual = new InvestmentAccount("INV-CUST-001");
        individual.setCustomerType(CustomerType.INDIVIDUAL);
        individual.deposit(12000);

        InvestmentAccount company = new InvestmentAccount("INV-CUST-002");
        company.setCustomerType(CustomerType.COMPANY);
        company.deposit(12000);

        individual.applyMonthlyInterest();
        company.applyMonthlyInterest();

        // Company should earn more interest
        assertTrue(company.getBalance() > individual.getBalance());
    }
}