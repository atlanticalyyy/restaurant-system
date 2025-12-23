// JdbcDiscountDao.java
package com.restaurant.dao;
import com.restaurant.model.Discount;
import java.sql.*;
import java.time.LocalDate;

public class JdbcDiscountDao implements DiscountDao {
    @Override
    public Discount findByCode(String code) throws SQLException {
        String sql = "SELECT discountCode, discountType, discountValue, minAmount, validUntil FROM discount WHERE discountCode = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, code);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Discount(
                            rs.getString("discountCode"),
                            rs.getString("discountType"),
                            rs.getDouble("discountValue"),
                            rs.getDouble("minAmount"),
                            rs.getDate("validUntil").toLocalDate()
                    );
                }
            }
        }
        return null;
    }
}