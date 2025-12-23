package com.restaurant.model;

public class ShopCar {
    private String userName;
    private String itemName;
    private int quantity;
    private double price;

    public ShopCar(String userName, String itemName, int quantity, double price) {
        this.userName = userName;
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters
    public String getUserName() { return userName; }
    public String getItemName() { return itemName; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}