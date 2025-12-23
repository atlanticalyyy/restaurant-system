package com.restaurant.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Discount {
    private String discountCode;
    private String discountType;      // e.g., "percentage", "fixed"
    private BigDecimal discountValue;
    private BigDecimal minAmount;
    private LocalDate validUntil;

    // Getters & Setters
    public String getDiscountCode() { return discountCode; }
    public void setDiscountCode(String discountCode) { this.discountCode = discountCode; }
    public String getDiscountType() { return discountType; }
    public void setDiscountType(String discountType) { this.discountType = discountType; }
    public BigDecimal getDiscountValue() { return discountValue; }
    public void setDiscountValue(BigDecimal discountValue) { this.discountValue = discountValue; }
    public BigDecimal getMinAmount() { return minAmount; }
    public void setMinAmount(BigDecimal minAmount) { this.minAmount = minAmount; }
    public LocalDate getValidUntil() { return validUntil; }
    public void setValidUntil(LocalDate validUntil) { this.validUntil = validUntil; }
}