package com.restaurant.dao;

import com.restaurant.model.Food;
import java.sql.SQLException;
import java.util.List;

public interface FoodDao {
    List<Food> findAll() throws SQLException;
    Food findByName(String name) throws SQLException;
    void insert(Food food) throws SQLException;
    void update(Food food) throws SQLException;
    void delete(String name) throws SQLException;
    boolean isReferencedByCombo(String foodName) throws SQLException;
}