package com.restaurant.model;

import java.math.BigDecimal;

public class ShopCarItem {
    private String customerAccount;
    private String foodName;
    private String name;        // 冗余：菜品名
    private BigDecimal price;   // 冗余：单价
    private String type;        // 冗余：类型
    private int num;
    private BigDecimal totalPrice;

    // Getters & Setters
    public String getCustomerAccount() { return customerAccount; }
    public void setCustomerAccount(String customerAccount) { this.customerAccount = customerAccount; }
    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) { this.foodName = foodName; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getNum() { return num; }
    public void setNum(int num) { this.num = num; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
}