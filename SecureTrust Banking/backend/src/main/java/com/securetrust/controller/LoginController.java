package com.securetrust.controller;

import com.securetrust.dao.BankingDao;
import com.securetrust.model.Customer;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label statusLabel;

    private final BankingDao dao = new BankingDao();

    @FXML
    private void handleLogin() {
        String email = emailField.getText().trim();
        String pass = passwordField.getText();

        if (email.isEmpty() || pass.isEmpty()) {
            statusLabel.setText("Email and password required");
            return;
        }

        Customer customer = dao.findCustomerByEmail(email);

        if (customer != null && customer.getPassword().equals(pass)) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/dashboard.fxml"));
                Scene scene = new Scene(loader.load(), 800, 700);

                DashboardController ctrl = loader.getController();
                ctrl.setCustomer(customer);

                Stage stage = (Stage) emailField.getScene().getWindow();
                stage.setScene(scene);
            } catch (IOException e) {
                statusLabel.setText("Error loading dashboard");
                e.printStackTrace();
            }
        } else {
            statusLabel.setText("Invalid login credentials");
        }
    }
}