// DiscountService.java
package com.restaurant.service;
import com.restaurant.dao.DiscountDao;
import com.restaurant.model.Discount;

import java.sql.SQLException;

public class DiscountService {
    private final DiscountDao discountDao;

    public DiscountService(DiscountDao discountDao) {
        this.discountDao = discountDao;
    }

    public Discount validateDiscount(String code, double orderTotal) throws SQLException {
        Discount discount = discountDao.findByCode(code);
        if (discount == null) {
            throw new IllegalArgumentException("优惠码不存在");
        }
        if (!discount.canApply(orderTotal)) {
            throw new IllegalArgumentException("未满足使用条件或已过期");
        }
        return discount;
    }

    public double applyDiscount(double total, Discount discount) {
        if ("PERCENT".equals(discount.getDiscountType())) {
            return total * discount.getDiscountValue();
        } else if ("AMOUNT".equals(discount.getDiscountType())) {
            return Math.max(0, total - discount.getDiscountValue());
        }
        return total;
    }
}