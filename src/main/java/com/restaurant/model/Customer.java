// Customer.java
package com.restaurant.model;

public class Customer {
    private String customerAccount;    // 对应 CustomerAccount
    private String customerPassword;   // 对应 CustomerPassword

    public Customer() {}

    // Getter / Setter
    public String getCustomerAccount() { return customerAccount; }
    public void setCustomerAccount(String customerAccount) { this.customerAccount = customerAccount; }

    public String getCustomerPassword() { return customerPassword; }
    public void setCustomerPassword(String customerPassword) { this.customerPassword = customerPassword; }
}