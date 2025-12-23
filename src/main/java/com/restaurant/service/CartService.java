// CartService.java
package com.restaurant.service;
import com.restaurant.dao.ShopCarDao;
import com.restaurant.model.ShopCar;

import java.sql.SQLException;
import java.util.List;

public class CartService {
    private final ShopCarDao shopCarDao;

    public CartService(ShopCarDao shopCarDao) {
        this.shopCarDao = shopCarDao;
    }

    public List<ShopCar> getCart(String username) throws SQLException {
        return shopCarDao.findByUser(username);
    }

    public void addToCart(ShopCar item) throws SQLException {
        shopCarDao.insert(item);
    }

    public void updateQuantity(String username, String itemName, int quantity) throws SQLException {
        if (quantity <= 0) {
            shopCarDao.deleteItem(username, itemName);
        } else {
            shopCarDao.updateQuantity(username, itemName, quantity);
        }
    }

    public void removeFromCart(String username, String itemName) throws SQLException {
        shopCarDao.deleteItem(username, itemName);
    }

    public void clearCart(String username) throws SQLException {
        shopCarDao.clearCart(username);
    }
}