// JdbcFormDao.java
package com.restaurant.dao;
import com.restaurant.model.Form;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcFormDao implements FormDao {
    @Override
    public List<Form> findByComboName(String comboName) throws SQLException {
        List<Form> forms = new ArrayList<>();
        String sql = "SELECT comboName, foodName, quantity FROM form WHERE comboName = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, comboName);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    forms.add(new Form(
                            rs.getString("comboName"),
                            rs.getString("foodName"),
                            rs.getInt("quantity")
                    ));
                }
            }
        }
        return forms;
    }

    @Override
    public void insert(Form form) throws SQLException {
        String sql = "INSERT INTO form (comboName, foodName, quantity) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, form.getComboName());
            stmt.setString(2, form.getFoodName());
            stmt.setInt(3, form.getQuantity());
            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteByComboName(String comboName) throws SQLException {
        String sql = "DELETE FROM form WHERE comboName = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, comboName);
            stmt.executeUpdate();
        }
    }
}