// JdbcCustomerDao.java
package com.restaurant.dao;

import com.restaurant.model.Customer;
import java.sql.*;

public class JdbcCustomerDao implements CustomerDao {

    private Connection getConnection() throws SQLException {
        // 请根据您的实际数据库修改 URL、用户名、密码
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/restaurant?useSSL=false&serverTimezone=UTC",
                "root",
                "your_password"
        );
    }

    @Override
    public Customer findByUsername(String username) throws SQLException {
        String sql = "SELECT CustomerAccount, CustomerPassword FROM customer WHERE CustomerAccount = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Customer c = new Customer();
                c.setCustomerAccount(rs.getString("CustomerAccount"));
                c.setCustomerPassword(rs.getString("CustomerPassword"));
                return c;
            }
        }
        return null;
    }

    @Override
    public void save(Customer customer) throws SQLException {
        String sql = "INSERT INTO customer (CustomerAccount, CustomerPassword) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, customer.getCustomerAccount());
            stmt.setString(2, customer.getCustomerPassword());
            stmt.executeUpdate();
        }
    }
}