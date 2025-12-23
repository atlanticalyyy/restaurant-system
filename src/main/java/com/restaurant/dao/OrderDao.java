// OrderDao.java
package com.restaurant.dao;
import com.restaurant.model.Orders;
import java.sql.SQLException;
import java.util.List;

public interface OrderDao {
    void insert(Orders order) throws SQLException;
    List<Orders> findByUser(String username) throws SQLException;
    Orders findByOrderNum(String orderNum) throws SQLException;
    void updateStatus(String orderNum, String status) throws SQLException;
}