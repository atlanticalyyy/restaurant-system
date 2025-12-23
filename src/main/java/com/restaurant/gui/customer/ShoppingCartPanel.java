// ShoppingCartPanel.java
package com.restaurant.gui.customer;

import com.restaurant.model.ShopCar;
import com.restaurant.service.OrderService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ShoppingCartPanel extends JPanel {
    private final CustomerMainGUI parent;
    private final OrderService orderService;
    private final String username;
    private JTable cartTable;
    private DefaultTableModel tableModel;

    public ShoppingCartPanel(CustomerMainGUI parent, OrderService orderService, String username) {
        this.parent = parent;
        this.orderService = orderService;
        this.username = username;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        JLabel title = new JLabel("🛒 我的购物车", JLabel.CENTER);
        title.setFont(new Font("微软雅黑", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        String[] cols = {"商品名", "类型", "单价", "数量", "小计"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        cartTable = new JTable(tableModel);
        add(new JScrollPane(cartTable), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton refreshBtn = new JButton("刷新");
        JButton clearBtn = new JButton("清空购物车");
        JButton checkoutBtn = new JButton("去结算");

        refreshBtn.addActionListener(e -> refresh());
        clearBtn.addActionListener(e -> clearCart());
        checkoutBtn.addActionListener(e -> parent.getJMenuBar().getMenu(0).getItem(2).doClick()); // 跳转结算

        btnPanel.add(refreshBtn);
        btnPanel.add(clearBtn);
        btnPanel.add(checkoutBtn);
        add(btnPanel, BorderLayout.SOUTH);
    }

    public void refresh() {
        try {
            tableModel.setRowCount(0);
            List<ShopCar> items = orderService.getCartItems(username);
            double total = 0;
            for (ShopCar item : items) {
                double subtotal = item.getPrice() * item.getNum();
                total += subtotal;
                tableModel.addRow(new Object[]{
                        item.getName(),
                        item.getType().equals("food") ? "菜品" : "套餐",
                        "¥" + String.format("%.2f", item.getPrice()),
                        item.getNum(),
                        "¥" + String.format("%.2f", subtotal)
                });
            }
            if (items.isEmpty()) {
                JOptionPane.showMessageDialog(this, "购物车为空", "提示", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "加载购物车失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearCart() {
        int confirm = JOptionPane.showConfirmDialog(this, "确定清空购物车？", "确认", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                orderService.clearCart(username);
                refresh();
                JOptionPane.showMessageDialog(this, "购物车已清空");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "清空失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}