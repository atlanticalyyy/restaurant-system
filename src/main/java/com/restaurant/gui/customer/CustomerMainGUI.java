// CustomerMainGUI.java
package com.restaurant.gui.customer;

import com.restaurant.dao.*;
import com.restaurant.service.MenuService;
import com.restaurant.service.OrderService;

import javax.swing.*;
import java.awt.*;

public class CustomerMainGUI extends JFrame {
    private final String username;
    private final MenuService menuService;
    private final OrderService orderService;

    public CustomerMainGUI(String username) {
        this.username = username;
        // 初始化服务
        this.menuService = new MenuService(
                new JdbcFoodDao(),
                new JdbcComboDao(),
                new JdbcFormDao()
        );
        this.orderService = new OrderService(
                new JdbcOrderDao(),
                new JdbcOrderDetailDao(),
                new JdbcShopCarDao()
        );

        setTitle("顾客点餐系统 - " + username);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);

        // 创建面板（传入自身和服务）
        MenuPanel menuPanel = new MenuPanel(this, menuService, username);
        ShoppingCartPanel cartPanel = new ShoppingCartPanel(this, orderService, username);
        OrderConfirmationPanel confirmPanel = new OrderConfirmationPanel(this, orderService, username);

        // 卡片布局
        var cardLayout = new CardLayout();
        var cardPanel = new JPanel(cardLayout);
        cardPanel.add(menuPanel, "MENU");
        cardPanel.add(cartPanel, "CART");
        cardPanel.add(confirmPanel, "CONFIRM");

        // 菜单栏
        var menuBar = new JMenuBar();
        var nav = new JMenu("导航");

        var menuItem = new JMenuItem("浏览菜单");
        var cartItem = new JMenuItem("我的购物车");
        var confirmItem = new JMenuItem("订单结算");

        menuItem.addActionListener(e -> cardLayout.show(cardPanel, "MENU"));
        cartItem.addActionListener(e -> {
            cartPanel.refresh(); // 刷新购物车
            cardLayout.show(cardPanel, "CART");
        });
        confirmItem.addActionListener(e -> cardLayout.show(cardPanel, "CONFIRM"));

        nav.add(menuItem);
        nav.add(cartItem);
        nav.add(confirmItem);
        menuBar.add(nav);

        setJMenuBar(menuBar);
        add(cardPanel);
        cardLayout.show(cardPanel, "MENU"); // 默认菜单页
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new CustomerMainGUI("test_user").setVisible(true)
        );
    }
}