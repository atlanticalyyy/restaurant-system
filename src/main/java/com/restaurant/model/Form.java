// src/main/java/com/restaurant/model/Form.java

package com.restaurant.model;

public class Form {
    private String comboName;   // 套餐名称
    private String foodName;    // 菜品名称
    private int quantity;       // 该菜品在套餐中的份数

    public Form(String comboName, String foodName, int quantity) {
        this.comboName = comboName;
        this.foodName = foodName;
        this.quantity = quantity;
    }

    // Getters
    public String getComboName() {
        return comboName;
    }

    public String getFoodName() {
        return foodName;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters（可选，通常只读）
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Form form = (Form) o;
        return comboName.equals(form.comboName) &&
                foodName.equals(form.foodName);
    }

    @Override
    public int hashCode() {
        return comboName.hashCode() * 31 + foodName.hashCode();
    }
}