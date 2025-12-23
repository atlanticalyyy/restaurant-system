// BusinessMainGUI.java
package com.restaurant.gui.business;

import com.restaurant.dao.*;
import com.restaurant.gui.LoginGUI;
import com.restaurant.service.MenuService;
import com.restaurant.service.OrderService;

import javax.swing.*;
import java.awt.*;

public class BusinessMainGUI extends JFrame {
    private CardLayout cardLayout;
    private JPanel cardPanel;

    public BusinessMainGUI(String businessName) {
        setTitle("商家后台 - " + businessName);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);

        // 初始化 Service
        MenuService menuService = new MenuService(
                new JdbcFoodDao(),
                new JdbcComboDao(),
                new JdbcFormDao()
        );
        OrderService orderService = new OrderService(
                new JdbcOrderDao(),
                new JdbcOrderDetailDao(),
                new JdbcShopCarDao()
        );

        // 创建面板
        FoodManagementPanel foodPanel = new FoodManagementPanel(menuService);
        ComboManagementPanel comboPanel = new ComboManagementPanel(menuService);
        OrderManagementPanel orderPanel = new OrderManagementPanel(orderService);

        // 卡片布局
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.add(foodPanel, "FOOD");
        cardPanel.add(comboPanel, "COMBO");
        cardPanel.add(orderPanel, "ORDER");

        // 菜单栏
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("功能");
        JMenuItem foodItem = new JMenuItem("菜品管理");
        JMenuItem comboItem = new JMenuItem("套餐管理");
        JMenuItem orderItem = new JMenuItem("订单管理");
        JMenuItem logoutItem = new JMenuItem("退出登录");

        foodItem.addActionListener(e -> cardLayout.show(cardPanel, "FOOD"));
        comboItem.addActionListener(e -> cardLayout.show(cardPanel, "COMBO"));
        orderItem.addActionListener(e -> cardLayout.show(cardPanel, "ORDER"));
        logoutItem.addActionListener(e -> {
            dispose();
            // 返回登录界面（假设 LoginGUI 存在）
            SwingUtilities.invokeLater(() -> new LoginGUI().setVisible(true));
        });

        menu.add(foodItem);
        menu.add(comboItem);
        menu.add(orderItem);
        menu.addSeparator();
        menu.add(logoutItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        add(cardPanel);
        cardLayout.show(cardPanel, "FOOD"); // 默认显示菜品
    }
}