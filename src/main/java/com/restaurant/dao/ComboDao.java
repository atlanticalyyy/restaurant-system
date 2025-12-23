// ComboDao.java
package com.restaurant.dao;

import java.sql.SQLException;
import java.util.List;

/**
 * 套餐数据访问接口
 */
public interface ComboDao {

    /**
     * 根据套餐名称，获取该套餐包含的所有菜品名称列表
     * @param comboName 套餐名（对应 combo.ComboFood）
     * @return 菜品名称列表（如 ["宫保鸡丁", "米饭"]）
     * @throws SQLException 数据库异常
     */
    List<String> getFoodsInCombo(String comboName) throws SQLException;

    /**
     * （可选）根据菜品名称，获取包含该菜品的所有套餐名
     * @param foodName 菜品名
     * @return 套餐名称列表
     * @throws SQLException
     */
    List<String> getCombosForFood(String foodName) throws SQLException;
}