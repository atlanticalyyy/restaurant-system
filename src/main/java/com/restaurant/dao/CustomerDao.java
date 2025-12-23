// CustomerDao.java
package com.restaurant.dao;

import com.restaurant.model.Customer;
import java.sql.SQLException;

public interface CustomerDao {
    Customer findByUsername(String username) throws SQLException;
    void save(Customer customer) throws SQLException;
}