// MenuPanel.java
package com.restaurant.gui.customer;

import com.restaurant.model.Combo;
import com.restaurant.model.Food;
import com.restaurant.service.MenuService;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class MenuPanel extends JPanel {
    private final CustomerMainGUI parent;
    private final MenuService menuService;
    private final String username;

    public MenuPanel(CustomerMainGUI parent, MenuService menuService, String username) {
        this.parent = parent;
        this.menuService = menuService;
        this.username = username;
        setLayout(new BorderLayout());

        // 标题
        JLabel title = new JLabel("🍽️ 今日菜单", JLabel.CENTER);
        title.setFont(new Font("微软雅黑", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // 内容滚动区
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        try {
            // 菜品列表
            List<Food> foods = menuService.getAllFoods();
            if (!foods.isEmpty()) {
                JLabel foodHeader = new JLabel("🥗 菜品", JLabel.LEFT);
                foodHeader.setFont(new Font("微软雅黑", Font.BOLD, 18));
                foodHeader.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 0));
                content.add(foodHeader);

                for (Food f : foods) {
                    content.add(createMenuItem(f.getFoodName(), f.getFoodPrice(), f.getFoodDescribe(), false));
                }
            }

            // 套餐列表
            List<Combo> combos = menuService.getAllCombos();
            if (!combos.isEmpty()) {
                JLabel comboHeader = new JLabel("🍱 套餐", JLabel.LEFT);
                comboHeader.setFont(new Font("微软雅黑", Font.BOLD, 18));
                comboHeader.setBorder(BorderFactory.createEmptyBorder(20, 10, 5, 0));
                content.add(comboHeader);

                for (Combo c : combos) {
                    content.add(createMenuItem(c.getComboName(), c.getComboPrice(), c.getComboDescription(), true));
                }
            }
        } catch (Exception e) {
            content.add(new JLabel("加载菜单失败: " + e.getMessage()));
        }

        JScrollPane scroll = new JScrollPane(content);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel createMenuItem(String name, float price, String desc, boolean isCombo) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel nameLabel = new JLabel("<html><b>" + name + "</b></html>");
        JLabel priceLabel = new JLabel("¥" + String.format("%.2f", price));
        JLabel descLabel = new JLabel(desc);
        descLabel.setForeground(Color.GRAY);
        descLabel.setFont(descLabel.getFont().deriveFont(12f));

        JButton addToCartButton = new JButton("加入购物车");
        addToCartButton.addActionListener(e -> {
            try {
                if (isCombo) {
                    menuService.addComboToCart(username, name, 1); // ✅ 新方法：处理套餐
                } else {
                    menuService.addToCart(username, name, 1);      // ✅ 原方法：处理单个菜品
                }
                JOptionPane.showMessageDialog(MenuPanel.this, "已加入购物车！");
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(MenuPanel.this, "添加失败：" + ex.getMessage());
            }
        });

        JPanel left = new JPanel(new GridLayout(3, 1));
        left.add(nameLabel);
        left.add(priceLabel);
        left.add(descLabel);

        panel.add(left, BorderLayout.CENTER);
        panel.add(addButton, BorderLayout.EAST);
        return panel;
    }
}