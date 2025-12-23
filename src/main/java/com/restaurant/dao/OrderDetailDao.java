// OrderDetailDao.java
package com.restaurant.dao;
import com.restaurant.model.OrderDetail;
import java.sql.SQLException;
import java.util.List;

public interface OrderDetailDao {
    void insert(OrderDetail detail) throws SQLException;
    List<OrderDetail> findByOrderNum(String orderNum) throws SQLException;
}