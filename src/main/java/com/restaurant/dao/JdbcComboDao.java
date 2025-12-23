// JdbcComboDao.java
package com.restaurant.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcComboDao implements ComboDao {

    private Connection getConnection() throws SQLException {
        // 请根据您的实际配置修改
        String url = "jdbc:mysql://localhost:3306/restaurant?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
        String user = "root";
        String password = "your_password"; // ← 替换为您的密码
        return DriverManager.getConnection(url, user, password);
    }

    @Override
    public List<String> getFoodsInCombo(String comboName) throws SQLException {
        List<String> foods = new ArrayList<>();
        String sql = "SELECT FoodName FROM form WHERE ComboFood = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, comboName);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    foods.add(rs.getString("FoodName"));
                }
            }
        }
        return foods;
    }

    @Override
    public List<String> getCombosForFood(String foodName) throws SQLException {
        List<String> combos = new ArrayList<>();
        String sql = "SELECT ComboFood FROM form WHERE FoodName = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, foodName);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    combos.add(rs.getString("ComboFood"));
                }
            }
        }
        return combos;
    }
}