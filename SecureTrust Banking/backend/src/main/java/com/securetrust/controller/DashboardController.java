package com.securetrust.controller;

import com.securetrust.model.Customer;
import com.securetrust.model.SavingsAccount;
import com.securetrust.model.Transaction;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DashboardController {

    @FXML private Label welcomeLabel;
    @FXML private Label balanceLabel;
    @FXML private TextField depositField;
    @FXML private ListView<String> transactionList;
    @FXML private Label statusLabel;

    private Customer customer;
    private SavingsAccount account;

    public void setCustomer(Customer c) {
        this.customer = c;
        this.account = c.getSavingsAccount();

        if (account == null) {
            account = new SavingsAccount("SAV-" + System.currentTimeMillis());
            c.setSavingsAccount(account);
            statusLabel.setText("Created new savings account");
        }

        welcomeLabel.setText("Welcome, " + c.getFullName());
        refreshUI();
    }

    private void refreshUI() {
        balanceLabel.setText(String.format("P %.2f", account.getBalance()));

        transactionList.getItems().clear();
        if (account.getTransactions() != null) {
            account.getTransactions().forEach(t -> transactionList.getItems().add(t.toString()));
        }
    }

    @FXML
    private void handleDeposit() {
        try {
            double amt = Double.parseDouble(depositField.getText().trim());
            account.deposit(amt);
            statusLabel.setText("Deposit completed");
            refreshUI();
            depositField.clear();
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid amount");
        } catch (IllegalArgumentException e) {
            statusLabel.setText(e.getMessage());
        }
    }

    @FXML
    private void handleApplyInterest() {
        account.applyMonthlyInterest();
        statusLabel.setText("Interest applied");
        refreshUI();
    }

    @FXML
    private void handleLogout() {
        try {
            // Load login screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));
            Scene loginScene = new Scene(loader.load());

            // Get current stage and switch to login
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(loginScene);
            stage.setTitle("SecureTrust Bank - Login");
        } catch (Exception e) {
            statusLabel.setText("Error logging out: " + e.getMessage());
        }
    }
}