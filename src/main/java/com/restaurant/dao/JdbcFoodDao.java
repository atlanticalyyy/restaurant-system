package com.restaurant.dao;

import com.restaurant.model.Food;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static com.restaurant.dao.DBUtil.getConnection;

public class JdbcFoodDao implements FoodDao {

    @Override
    public List<Food> findAll() throws SQLException {
        List<Food> foods = new ArrayList<>();
        String sql = "SELECT FoodName, FoodPrice, FoodType, FoodDescribe FROM food";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Food f = new Food();
                f.setFoodName(rs.getString("FoodName"));
                f.setFoodPrice(rs.getFloat("FoodPrice"));
                f.setFoodType(rs.getString("FoodType"));
                f.setFoodDescribe(rs.getString("FoodDescribe"));
                foods.add(f);
            }
        }
        return foods;
    }

    @Override
    public Food findByName(String name) throws SQLException {
        String sql = "SELECT FoodName, FoodPrice, FoodType, FoodDescribe FROM food WHERE FoodName = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Food f = new Food();
                    f.setFoodName(rs.getString("FoodName"));
                    f.setFoodPrice(rs.getFloat("FoodPrice"));
                    f.setFoodType(rs.getString("FoodType"));
                    f.setFoodDescribe(rs.getString("FoodDescribe"));
                    return f;
                }
            }
        }
        return null;
    }

    @Override
    public void insert(Food food) throws SQLException {
        String sql = "INSERT INTO Food (FoodName, FoodType, FoodPrice, FoodDescribe) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, food.getFoodName());
            stmt.setString(2, food.getFoodType());
            stmt.setFloat(3, food.getFoodPrice());
            stmt.setString(4, food.getFoodDescription());
            stmt.executeUpdate();
        }
    }

    @Override
    public void update(Food food) throws SQLException {
        String sql = "UPDATE Food SET FoodType = ?, FoodPrice = ?, FoodDescribe = ? WHERE FoodName = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, food.getFoodType());
            stmt.setFloat(2, food.getFoodPrice());
            stmt.setString(3, food.getFoodDescription());
            stmt.setString(4, food.getFoodName());
            stmt.executeUpdate();
        }
    }

    @Override
    public void delete(String foodName) throws SQLException {
        String sql = "DELETE FROM Food WHERE FoodName = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, foodName);
            stmt.executeUpdate();
        }
    }

    @Override
    public boolean isReferencedByCombo(String foodName) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Form WHERE FoodName = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, foodName);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
}