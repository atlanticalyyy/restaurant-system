// Food.java
package com.restaurant.model;

public class Food {
    private String foodName;
    private float foodPrice;      // 或 double / BigDecimal
    private String foodType;
    private String foodDescribe;  // ← 字段名与数据库列名对应（驼峰转下划线）

    // 无参构造函数（必须有！）
    public Food() {}

    // 带参构造函数（用于新增）
    public Food(String foodName, float foodPrice, String foodDescribe) {
        this.foodName = foodName;
        this.foodPrice = foodPrice;
        this.foodDescribe = foodDescribe;
    }

    // Getter / Setter
    public String getFoodName() { return foodName; }
    public void setFoodName(String foodName) { this.foodName = foodName; }

    public float getFoodPrice() { return foodPrice; }
    public void setFoodPrice(float foodPrice) { this.foodPrice = foodPrice; }

    public String getFoodType() { return foodType; }
    public void setFoodType(String foodType) { this.foodType = foodType; }

    // 👇 关键：必须有这个方法！
    public String getFoodDescribe() { return foodDescribe; }
    public void setFoodDescribe(String foodDescribe) { this.foodDescribe = foodDescribe; }
}