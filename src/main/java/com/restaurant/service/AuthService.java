// AuthService.java
package com.restaurant.service;

import com.restaurant.dao.BusinessDao;
import com.restaurant.dao.CustomerDao;
import com.restaurant.model.Business;
import com.restaurant.model.Customer;

import java.sql.SQLException;

public class AuthService {

    // 角色枚举：顾客 / 商家 / 未知
    public enum Role {
        CUSTOMER,
        BUSINESS,
        UNKNOWN
    }

    private final CustomerDao customerDao;
    private final BusinessDao businessDao;

    // 构造函数：注入两个 DAO
    public AuthService(CustomerDao customerDao, BusinessDao businessDao) {
        this.customerDao = customerDao;
        this.businessDao = businessDao;
    }

    /**
     * 用户登录认证
     * @param username 用户名
     * @param password 密码（明文）
     * @return 对应角色，若未找到则返回 UNKNOWN
     * @throws SQLException 数据库异常
     */
    public Role authenticate(String username, String password) throws SQLException {
        // 先查顾客表
        Customer customer = customerDao.findByUsername(username);
        if (customer != null && customer.getCustomerPassword().equals(password)) {
            return Role.CUSTOMER;
        }

        // 再查商家表
        Business business = businessDao.findByUsername(username);
        if (business != null && business.getBusinessPassword().equals(password)) {
            return Role.BUSINESS;
        }

        // 都没找到
        return Role.UNKNOWN;
    }

    /**
     * 注册新顾客（仅支持顾客注册，商家由管理员后台添加）
     * @param username 用户名（必须唯一）
     * @param password 密码（明文存储，仅用于演示）
     * @throws SQLException 若用户名已存在或数据库错误
     */
    public void registerCustomer(String username, String password) throws SQLException {
        // 检查是否已存在于顾客表
        if (customerDao.findByUsername(username) != null) {
            throw new SQLException("用户名已存在（顾客）");
        }
        // 检查是否已存在于商家表（避免冲突）
        if (businessDao.findByUsername(username) != null) {
            throw new SQLException("用户名已被商家占用");
        }

        // 创建并保存新顾客
        Customer customer = new Customer();
        customer.setCustomerAccount(username);
        customer.setCustomerPassword(password); // 明文密码（实际项目建议加密）
        customerDao.save(customer);
    }

    /**
     * （可选）检查用户名是否可用
     * @param username 用户名
     * @return true 表示可用
     * @throws SQLException 数据库异常
     */
    public boolean isUsernameAvailable(String username) throws SQLException {
        return customerDao.findByUsername(username) == null &&
                businessDao.findByUsername(username) == null;
    }
}