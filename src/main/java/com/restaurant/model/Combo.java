package com.restaurant.model;

import java.math.BigDecimal;

public class Combo {
    private String comboFood;
    private BigDecimal comboPrice;

    public String getComboFood() { return comboFood; }
    public void setComboFood(String comboFood) { this.comboFood = comboFood; }
    public BigDecimal getComboPrice() { return comboPrice; }
    public void setComboPrice(BigDecimal comboPrice) { this.comboPrice = comboPrice; }
}