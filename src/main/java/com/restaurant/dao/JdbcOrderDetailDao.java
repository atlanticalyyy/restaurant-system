// JdbcOrderDetailDao.java
package com.restaurant.dao;
import com.restaurant.model.OrderDetail;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcOrderDetailDao implements OrderDetailDao {
    @Override
    public void insert(OrderDetail detail) throws SQLException {
        String sql = "INSERT INTO orderdetail (orderNum, itemName, quantity, price) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, detail.getOrderNum());
            stmt.setString(2, detail.getItemName());
            stmt.setInt(3, detail.getQuantity());
            stmt.setDouble(4, detail.getPrice());
            stmt.executeUpdate();
        }
    }

    @Override
    public List<OrderDetail> findByOrderNum(String orderNum) throws SQLException {
        List<OrderDetail> details = new ArrayList<>();
        String sql = "SELECT orderNum, itemName, quantity, price FROM orderdetail WHERE orderNum = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, orderNum);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    details.add(new OrderDetail(
                            rs.getString("orderNum"),
                            rs.getString("itemName"),
                            rs.getInt("quantity"),
                            rs.getDouble("price")
                    ));
                }
            }
        }
        return details;
    }
}