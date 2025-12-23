// ShopCarDao.java
package com.restaurant.dao;
import com.restaurant.model.ShopCar;
import com.restaurant.model.ShopCarItem;

import java.sql.SQLException;
import java.util.List;

public interface ShopCarDao {
    List<ShopCar> findByUser(String username) throws SQLException;
    void insert(ShopCar item) throws SQLException;
    void updateQuantity(String username, String itemName, int quantity) throws SQLException;
    void deleteItem(String username, String itemName) throws SQLException;
    void clearCart(String username) throws SQLException;
    void save(ShopCarItem item) throws SQLException;
}