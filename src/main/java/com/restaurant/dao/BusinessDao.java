// BusinessDao.java
package com.restaurant.dao;

import com.restaurant.model.Business;
import java.sql.SQLException;

/**
 * 商家数据访问接口
 */
public interface BusinessDao {
    /**
     * 根据商家账号查询商家信息
     * @param username 商家账号（即 BusinessAccount）
     * @return Business 对象，若不存在则返回 null
     * @throws SQLException 数据库异常
     */
    Business findByUsername(String username) throws SQLException;
}