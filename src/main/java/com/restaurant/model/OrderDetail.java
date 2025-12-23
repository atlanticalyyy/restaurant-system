package com.restaurant.model;

import java.math.BigDecimal;

public class OrderDetail {
    private String orderNum;
    private String foodName;
    private String fName;     // 冗余
    private String fType;     // 冗余
    private int fNum;
    private BigDecimal fPrice;

    // Getters & Setters
    public String getOrderNum() { return orderNum; }
    public void setOrderNum(String orderNum) { this.orderNum = orderNum; }
    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) { this.foodName = foodName; }
    public String getFName() { return fName; }
    public void setFName(String fName) { this.fName = fName; }
    public String getFType() { return fType; }
    public void setFType(String fType) { this.fType = fType; }
    public int getFNum() { return fNum; }
    public void setFNum(int fNum) { this.fNum = fNum; }
    public BigDecimal getFPrice() { return fPrice; }
    public void setFPrice(BigDecimal fPrice) { this.fPrice = fPrice; }
}