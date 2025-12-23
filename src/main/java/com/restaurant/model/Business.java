// Business.java
package com.restaurant.model;

public class Business {
    private String businessAccount;    // ← 必须与表字段名一致
    private String businessPassword;

    public Business() {}

    public String getBusinessAccount() {
        return businessAccount;
    }

    public void setBusinessAccount(String businessAccount) {
        this.businessAccount = businessAccount;
    }

    public String getBusinessPassword() {
        return businessPassword;
    }

    public void setBusinessPassword(String businessPassword) {
        this.businessPassword = businessPassword;
    }
}