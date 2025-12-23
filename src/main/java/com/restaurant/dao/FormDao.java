// FormDao.java
package com.restaurant.dao;
import com.restaurant.model.Form;
import java.sql.SQLException;
import java.util.List;

public interface FormDao {
    List<Form> findByComboName(String comboName) throws SQLException;
    void insert(Form form) throws SQLException;
    void deleteByComboName(String comboName) throws SQLException; // 删除套餐时级联删除组成
}