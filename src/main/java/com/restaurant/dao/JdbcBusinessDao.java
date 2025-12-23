// JdbcBusinessDao.java
package com.restaurant.dao;

import com.restaurant.model.Business;
import java.sql.*;

/**
 * 商家 DAO 的 JDBC 实现
 */
public class JdbcBusinessDao implements BusinessDao {

    /**
     * 获取数据库连接
     * ⚠️ 请根据您的实际数据库配置修改 URL、用户名和密码
     */
    private Connection getConnection() throws SQLException {
        // 假设数据库名为 restaurant，使用 MySQL
        String url = "jdbc:mysql://localhost:3306/restaurant?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
        String user = "root";          // 替换为您的数据库用户名
        String password = "123456";    // 替换为您的数据库密码
        return DriverManager.getConnection(url, user, password);
    }

    @Override
    public Business findByUsername(String username) throws SQLException {
        String sql = "SELECT BusinessAccount, BusinessPassword FROM business WHERE BusinessAccount = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Business business = new Business();
                    business.setBusinessAccount(rs.getString("BusinessAccount"));
                    business.setBusinessPassword(rs.getString("BusinessPassword"));
                    return business;
                }
            }
        }
        return null; // 未找到
    }
}