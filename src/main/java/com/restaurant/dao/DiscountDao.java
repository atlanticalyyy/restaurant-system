// DiscountDao.java
package com.restaurant.dao;
import com.restaurant.model.Discount;
import java.sql.SQLException;

public interface DiscountDao {
    Discount findByCode(String code) throws SQLException;
}