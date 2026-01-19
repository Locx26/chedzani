package com.securetrust.dao;

import com.securetrust.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BankingDao {

    private static final String DB_URL = "jdbc:h2:mem:bankdb;DB_CLOSE_DELAY=-1";

    public BankingDao() {
        init();
    }

    private void init() {
        try (Connection conn = DriverManager.getConnection(DB_URL, "sa", "");
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS customers (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    first_name VARCHAR(50),
                    surname VARCHAR(50),
                    email VARCHAR(100) UNIQUE,
                    password VARCHAR(100),
                    customer_type VARCHAR(20),
                    company_name VARCHAR(100)
                )
                """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS accounts (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    customer_id INT,
                    account_type VARCHAR(20),
                    account_number VARCHAR(20) UNIQUE,
                    balance DECIMAL(15,2),
                    employer VARCHAR(100),
                    employer_address VARCHAR(200),
                    FOREIGN KEY(customer_id) REFERENCES customers(id)
                )
                """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS transactions (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    account_id INT,
                    transaction_type VARCHAR(20),
                    amount DECIMAL(15,2),
                    description VARCHAR(200),
                    transaction_date TIMESTAMP,
                    balance_after DECIMAL(15,2),
                    FOREIGN KEY(account_id) REFERENCES accounts(id)
                )
                """);

            // Check if data already exists
            try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM customers")) {
                rs.next();
                if (rs.getInt(1) == 0) {
                    insertSampleData(conn);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void insertSampleData(Connection conn) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO customers (first_name, surname, email, password, customer_type) VALUES (?, ?, ?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS)) {

            // Sample customers
            String[][] customers = {
                {"Mooki", "Letswalo", "mooki@bac.bw", "123456", "INDIVIDUAL"},
                {"Naledi", "Mthembu", "naledi@bac.bw", "password1", "INDIVIDUAL"},
                {"Thabo", "Nkosi", "thabo@bac.bw", "pass123", "INDIVIDUAL"},
                {"Lindiwe", "Dlamini", "lindiwe@bac.bw", "secure99", "INDIVIDUAL"},
                {"Kagiso", "Mabuza", "kagiso@bac.bw", "pwd2024", "INDIVIDUAL"},
                {"SecureTrust Corp", "SecureTrust Corp", "admin@securetrust.bw", "corp123", "COMPANY"},
                {"Boitumelo", "Sepako", "boitumelo@bac.bw", "work456", "INDIVIDUAL"},
                {"Amara", "Khumalo", "amara@bac.bw", "bank789", "INDIVIDUAL"},
                {"Sipho", "Mkize", "sipho@bac.bw", "invest01", "INDIVIDUAL"},
                {"Mpilo", "Ncube", "mpilo@bac.bw", "safe999", "INDIVIDUAL"}
            };

            for (String[] customer : customers) {
                ps.setString(1, customer[0]);
                ps.setString(2, customer[1]);
                ps.setString(3, customer[2]);
                ps.setString(4, customer[3]);
                ps.setString(5, customer[4]);
                ps.executeUpdate();
                ps.getGeneratedKeys();
            }

            // Insert accounts for each customer
            insertSampleAccounts(conn);
        }
    }

    private void insertSampleAccounts(Connection conn) throws SQLException {
        String[] accountInserts = {
            // Mooki - Savings
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'SAVINGS', 'SAV-001', 5000.00, NULL, NULL FROM customers WHERE email='mooki@bac.bw'",
            // Naledi - Investment + Cheque
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'INVESTMENT', 'INV-001', 2000.00, NULL, NULL FROM customers WHERE email='naledi@bac.bw'",
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'CHEQUE', 'CHQ-001', 15000.00, 'Bank of Botswana', '2nd Floor, Government Enclave, Gaborone' FROM customers WHERE email='naledi@bac.bw'",
            // Thabo - Savings
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'SAVINGS', 'SAV-002', 8500.50, NULL, NULL FROM customers WHERE email='thabo@bac.bw'",
            // Lindiwe - Investment
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'INVESTMENT', 'INV-002', 1500.00, NULL, NULL FROM customers WHERE email='lindiwe@bac.bw'",
            // Kagiso - Cheque + Savings
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'CHEQUE', 'CHQ-002', 25000.00, 'Deloitte Botswana', '123 Lebala Lane, Gaborone' FROM customers WHERE email='kagiso@bac.bw'",
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'SAVINGS', 'SAV-003', 3200.00, NULL, NULL FROM customers WHERE email='kagiso@bac.bw'",
            // SecureTrust Corp - Investment (higher interest for company)
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'INVESTMENT', 'INV-003', 50000.00, NULL, NULL FROM customers WHERE email='admin@securetrust.bw'",
            // Boitumelo - Savings + Investment
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'SAVINGS', 'SAV-004', 4500.75, NULL, NULL FROM customers WHERE email='boitumelo@bac.bw'",
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'INVESTMENT', 'INV-004', 750.00, NULL, NULL FROM customers WHERE email='boitumelo@bac.bw'",
            // Amara - Cheque
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'CHEQUE', 'CHQ-003', 18500.00, 'Botswana Power Corporation', 'Phakalane, Gaborone' FROM customers WHERE email='amara@bac.bw'",
            // Sipho - Savings + Cheque
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'SAVINGS', 'SAV-005', 2100.00, NULL, NULL FROM customers WHERE email='sipho@bac.bw'",
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'CHEQUE', 'CHQ-004', 12000.00, 'Ministry of Health', 'Government Office Park, Gaborone' FROM customers WHERE email='sipho@bac.bw'",
            // Mpilo - Investment
            "INSERT INTO accounts (customer_id, account_type, account_number, balance, employer, employer_address) " +
            "SELECT id, 'INVESTMENT', 'INV-005', 3500.00, NULL, NULL FROM customers WHERE email='mpilo@bac.bw'"
        };

        try (Statement stmt = conn.createStatement()) {
            for (String insert : accountInserts) {
                stmt.executeUpdate(insert);
            }
        }
    }

    public Customer findCustomerByEmail(String email) {
        try (Connection conn = DriverManager.getConnection(DB_URL, "sa", "");
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM customers WHERE email = ?")) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Customer c = new Customer();
                c.setFirstName(rs.getString("first_name"));
                c.setSurname(rs.getString("surname"));
                c.setEmail(rs.getString("email"));
                c.setPassword(rs.getString("password"));
                c.setCustomerType(CustomerType.valueOf(rs.getString("customer_type")));
                c.setCompanyName(rs.getString("company_name"));

                // Load all accounts for this customer
                loadAccounts(c, conn);
                return c;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private void loadAccounts(Customer c, Connection conn) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("""
            SELECT * FROM accounts WHERE customer_id = 
            (SELECT id FROM customers WHERE email = ?)
            """);
        ps.setString(1, c.getEmail());
        ResultSet rs = ps.executeQuery();

        List<BaseAccount> accounts = new ArrayList<>();
        BaseAccount primaryAccount = null;

        while (rs.next()) {
            String accountType = rs.getString("account_type");
            String accountNumber = rs.getString("account_number");
            double balance = rs.getDouble("balance");
            BaseAccount account = null;

            switch (accountType) {
                case "SAVINGS":
                    account = new SavingsAccount(accountNumber);
                    break;
                case "INVESTMENT":
                    account = new InvestmentAccount(accountNumber);
                    break;
                case "CHEQUE":
                    String employer = rs.getString("employer");
                    String employerAddress = rs.getString("employer_address");
                    account = new ChequeAccount(accountNumber, employer, employerAddress);
                    break;
            }

            if (account != null) {
                account.setBalance(balance);
                account.setCustomerType(c.getCustomerType());
                accounts.add(account);
                
                // Use first account as primary (for dashboard)
                if (primaryAccount == null) {
                    primaryAccount = account;
                }
            }
        }

        // Store primary account for UI display
        if (primaryAccount instanceof SavingsAccount) {
            c.setSavingsAccount((SavingsAccount) primaryAccount);
        }
        // Store all accounts
        ps.close();
    }
}
