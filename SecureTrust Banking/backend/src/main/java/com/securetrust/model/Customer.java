package com.securetrust.model;

import java.time.LocalDateTime;
import java.util.List;

public class Customer {
    private Long id;
    
    private String customerId;
    
    private String firstName;
    
    private String surname;
    
    private String address;
    
    private String phoneNumber;
    
    private String email;
    
    private String password;
    
    private CustomerType customerType = CustomerType.INDIVIDUAL;
    
    private String companyName;
    
    private LocalDateTime createdAt = LocalDateTime.now();

    private List<Account> accounts;
    
    private SavingsAccount savingsAccount;

    // Default constructor
    public Customer() {
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public CustomerType getCustomerType() { return customerType; }
    public void setCustomerType(CustomerType customerType) { this.customerType = customerType; }
    
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public List<Account> getAccounts() { return accounts; }
    public void setAccounts(List<Account> accounts) { this.accounts = accounts; }
    
    public SavingsAccount getSavingsAccount() { return savingsAccount; }
    public void setSavingsAccount(SavingsAccount savingsAccount) { this.savingsAccount = savingsAccount; }
    
    // Helper method for full name
    public String getFullName() {
        if (customerType == CustomerType.COMPANY && companyName != null && !companyName.isEmpty()) {
            return companyName;
        }
        if (firstName != null && surname != null) {
            return firstName + " " + surname;
        } else if (firstName != null) {
            return firstName;
        } else if (surname != null) {
            return surname;
        }
        return "Unknown";
    }
    
    // Check if customer is a company
    public boolean isCompany() {
        return customerType == CustomerType.COMPANY;
    }
}
