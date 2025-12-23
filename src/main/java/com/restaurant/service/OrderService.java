// OrderService.java
package com.restaurant.service;
import com.restaurant.dao.OrderDao;
import com.restaurant.dao.OrderDetailDao;
import com.restaurant.dao.ShopCarDao;
import com.restaurant.model.OrderDetail;
import com.restaurant.model.Orders;
import com.restaurant.model.ShopCar;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

public class OrderService {
    private final OrderDao orderDao;
    private final OrderDetailDao orderDetailDao;
    private final ShopCarDao shopCarDao;

    public OrderService(OrderDao orderDao, OrderDetailDao orderDetailDao, ShopCarDao shopCarDao) {
        this.orderDao = orderDao;
        this.orderDetailDao = orderDetailDao;
        this.shopCarDao = shopCarDao;
    }

    public String createOrder(String username) throws SQLException {
        List<ShopCar> cart = shopCarDao.findByUser(username);
        if (cart.isEmpty()) throw new IllegalArgumentException("购物车为空");

        double total = cart.stream().mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();
        String orderNum = "ORD" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Orders order = new Orders(orderNum, username, total, "待支付");
        orderDao.insert(order);

        for (ShopCar item : cart) {
            OrderDetail detail = new OrderDetail(orderNum, item.getItemName(), item.getQuantity(), item.getPrice());
            orderDetailDao.insert(detail);
        }

        shopCarDao.clearCart(username); // 清空购物车
        return orderNum;
    }

    public void updateOrderStatus(String orderNum, String status) throws SQLException {
        orderDao.updateStatus(orderNum, status);
    }
}