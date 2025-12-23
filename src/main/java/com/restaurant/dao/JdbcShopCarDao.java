// JdbcShopCarDao.java
package com.restaurant.dao;
import com.restaurant.model.ShopCar;
import com.restaurant.model.ShopCarItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static com.restaurant.dao.DBUtil.getConnection;

public class JdbcShopCarDao implements ShopCarDao {
    @Override
    public List<ShopCar> findByUser(String username) throws SQLException {
        List<ShopCar> items = new ArrayList<>();
        String sql = "SELECT userName, itemName, quantity, price FROM shopcar WHERE userName = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    items.add(new ShopCar(
                            rs.getString("userName"),
                            rs.getString("itemName"),
                            rs.getInt("quantity"),
                            rs.getDouble("price")
                    ));
                }
            }
        }
        return items;
    }

    @Override
    public void insert(ShopCar item) throws SQLException {
        String sql = "INSERT INTO shopcar (userName, itemName, quantity, price) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, item.getUserName());
            stmt.setString(2, item.getItemName());
            stmt.setInt(3, item.getQuantity());
            stmt.setDouble(4, item.getPrice());
            stmt.executeUpdate();
        }
    }

    @Override
    public void updateQuantity(String username, String itemName, int quantity) throws SQLException {
        String sql = "UPDATE shopcar SET quantity = ? WHERE userName = ? AND itemName = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, quantity);
            stmt.setString(2, username);
            stmt.setString(3, itemName);
            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteItem(String username, String itemName) throws SQLException {
        String sql = "DELETE FROM shopcar WHERE userName = ? AND itemName = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, itemName);
            stmt.executeUpdate();
        }
    }

    @Override
    public void clearCart(String username) throws SQLException {
        String sql = "DELETE FROM shopcar WHERE userName = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.executeUpdate();
        }
    }
    public void save(ShopCarItem item) throws SQLException {
        String sql = "INSERT INTO shopcar (CustomerAccount, FoodName, Name, Price, Type, Num, TotalPrice) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, item.getCustomerAccount());
            stmt.setString(2, item.getFoodName());
            stmt.setString(3, item.getName());
            stmt.setBigDecimal(4, item.getPrice());
            stmt.setString(5, item.getType());
            stmt.setInt(6, item.getNum());
            stmt.setBigDecimal(7, item.getTotalPrice());
            stmt.executeUpdate();
        }
    }
}