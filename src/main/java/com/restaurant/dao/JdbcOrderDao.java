// JdbcOrderDao.java
package com.restaurant.dao;
import com.restaurant.model.Orders;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcOrderDao implements OrderDao {
    @Override
    public void insert(Orders order) throws SQLException {
        String sql = "INSERT INTO orders (orderNum, userName, totalAmount, orderStatus) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, order.getOrderNum());
            stmt.setString(2, order.getUserName());
            stmt.setDouble(3, order.getTotalAmount());
            stmt.setString(4, order.getOrderStatus());
            stmt.executeUpdate();
        }
    }

    @Override
    public List<Orders> findByUser(String username) throws SQLException {
        List<Orders> orders = new ArrayList<>();
        String sql = "SELECT orderNum, userName, totalAmount, orderStatus FROM orders WHERE userName = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(new Orders(
                            rs.getString("orderNum"),
                            rs.getString("userName"),
                            rs.getDouble("totalAmount"),
                            rs.getString("orderStatus")
                    ));
                }
            }
        }
        return orders;
    }

    @Override
    public Orders findByOrderNum(String orderNum) throws SQLException {
        String sql = "SELECT orderNum, userName, totalAmount, orderStatus FROM orders WHERE orderNum = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, orderNum);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Orders(
                            rs.getString("orderNum"),
                            rs.getString("userName"),
                            rs.getDouble("totalAmount"),
                            rs.getString("orderStatus")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public void updateStatus(String orderNum, String status) throws SQLException {
        String sql = "UPDATE orders SET orderStatus = ? WHERE orderNum = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setString(2, orderNum);
            stmt.executeUpdate();
        }
    }
}