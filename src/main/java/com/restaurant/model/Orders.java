package com.restaurant.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Orders {
    private String orderNum;
    private String customerAccount;
    private BigDecimal orderPrice;
    private LocalDateTime orderTime;
    private String orderStatus; // e.g., "待付款", "已支付", "已完成"

    // Getters & Setters
    public String getOrderNum() { return orderNum; }
    public void setOrderNum(String orderNum) { this.orderNum = orderNum; }
    public String getCustomerAccount() { return customerAccount; }
    public void setCustomerAccount(String customerAccount) { this.customerAccount = customerAccount; }
    public BigDecimal getOrderPrice() { return orderPrice; }
    public void setOrderPrice(BigDecimal orderPrice) { this.orderPrice = orderPrice; }
    public LocalDateTime getOrderTime() { return orderTime; }
    public void setOrderTime(LocalDateTime orderTime) { this.orderTime = orderTime; }
    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
}