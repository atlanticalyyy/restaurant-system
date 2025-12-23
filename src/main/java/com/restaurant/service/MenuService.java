// MenuService.java
package com.restaurant.service;

import com.restaurant.dao.FoodDao;
import com.restaurant.dao.ComboDao;
import com.restaurant.dao.ShopCarDao;
import com.restaurant.model.Food;
import com.restaurant.model.ShopCarItem;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

/**
 * 菜单与购物车业务逻辑服务类
 */
public class MenuService {

    private final FoodDao foodDao;
    private final ComboDao comboDao;
    private final ShopCarDao shopCarDao;

    /**
     * 构造函数：注入所需 DAO（使用具体 JDBC 实现）
     */
    public MenuService() {
        this.foodDao = new com.restaurant.dao.JdbcFoodDao();
        this.comboDao = new com.restaurant.dao.JdbcComboDao();
        this.shopCarDao = new com.restaurant.dao.JdbcShopCarDao();
    }

    /**
     * 获取所有菜品（按类型分组显示用）
     */
    public List<Food> getAllFoods() throws SQLException {
        return foodDao.findAll();
    }

    /**
     * 获取所有套餐名称列表（用于前端展示）
     */
    public List<String> getAllComboNames() throws SQLException {
        return comboDao.getAllComboNames(); // 需在 ComboDao 中实现
    }

    /**
     * 将单个菜品加入购物车
     *
     * @param username   当前登录顾客账号
     * @param foodName   菜品名称（必须存在于 food 表）
     * @param quantity   数量（>=1）
     * @throws SQLException 数据库异常
     */
    public void addToCart(String username, String foodName, int quantity) throws SQLException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("数量必须大于0");
        }

        Food food = foodDao.findByName(foodName);
        if (food == null) {
            throw new IllegalArgumentException("菜品不存在: " + foodName);
        }

        ShopCarItem item = new ShopCarItem();
        item.setCustomerAccount(username);
        item.setFoodName(foodName);
        item.setName(food.getFoodName());
        item.setPrice(BigDecimal.valueOf(food.getFoodPrice()));
        item.setType(food.getFoodType());
        item.setNum(quantity);
        item.setTotalPrice(BigDecimal.valueOf(food.getFoodPrice() * quantity));

        shopCarDao.save(item);
    }

    /**
     * 将套餐加入购物车（自动拆解为多个菜品）
     *
     * @param username   顾客账号
     * @param comboName  套餐名称（必须存在于 combo 表）
     * @param quantity   套餐份数（如点2份套餐，则每道菜加2份）
     * @throws SQLException
     */
    public void addComboToCart(String username, String comboName, int quantity) throws SQLException {
        if (quantity <= 0) {
            throw new IllegalArgumentException("数量必须大于0");
        }

        // 1. 检查套餐是否存在（可选：通过 combo 表验证）
        // （当前通过 form 表反查即可，若无记录则视为无效）

        // 2. 获取该套餐包含的所有菜品名
        List<String> foodNames = comboDao.getFoodsInCombo(comboName);
        if (foodNames.isEmpty()) {
            throw new IllegalArgumentException("套餐不存在或未包含任何菜品: " + comboName);
        }

        // 3. 对每个菜品，加入购物车
        for (String foodName : foodNames) {
            Food food = foodDao.findByName(foodName);
            if (food == null) {
                // 跳过已删除的菜品（健壮性处理）
                continue;
            }

            ShopCarItem item = new ShopCarItem();
            item.setCustomerAccount(username);
            item.setFoodName(foodName);
            item.setName(food.getFoodName());
            item.setPrice(BigDecimal.valueOf(food.getFoodPrice()));
            item.setType(food.getFoodType());
            item.setNum(quantity); // 每份套餐含1份该菜，所以数量 = 套餐份数
            item.setTotalPrice(BigDecimal.valueOf(food.getFoodPrice() * quantity));

            shopCarDao.save(item);
        }
    }
}