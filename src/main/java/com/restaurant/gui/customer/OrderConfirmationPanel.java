// OrderConfirmationPanel.java
package com.restaurant.gui.customer;

import com.restaurant.service.OrderService;

import javax.swing.*;
import java.awt.*;

public class OrderConfirmationPanel extends JPanel {
    private final CustomerMainGUI parent;
    private final OrderService orderService;
    private final String username;

    public OrderConfirmationPanel(CustomerMainGUI parent, OrderService orderService, String username) {
        this.parent = parent;
        this.orderService = orderService;
        this.username = username;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        JLabel title = new JLabel("✅ 订单确认", JLabel.CENTER);
        title.setFont(new Font("微软雅黑", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        // 表单
        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JTextField addressField = new JTextField();
        JTextField phoneField = new JTextField();

        formPanel.add(new JLabel("配送地址:"));
        formPanel.add(addressField);
        formPanel.add(new JLabel("联系电话:"));
        formPanel.add(phoneField);

        JButton confirmBtn = new JButton("确认下单");
        confirmBtn.setFont(confirmBtn.getFont().deriveFont(Font.BOLD, 16));
        confirmBtn.setBackground(new Color(46, 204, 113));
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setFocusPainted(false);

        confirmBtn.addActionListener(e -> {
            String addr = addressField.getText().trim();
            String phone = phoneField.getText().trim();
            if (addr.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请填写完整信息！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                orderService.placeOrder(username, addr, phone);
                JOptionPane.showMessageDialog(this, "下单成功！\n订单正在处理中...", "成功", JOptionPane.INFORMATION_MESSAGE);
                // 清空购物车并返回菜单
                orderService.clearCart(username);
                parent.getJMenuBar().getMenu(0).getItem(0).doClick();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "下单失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        });

        add(formPanel, BorderLayout.CENTER);
        add(confirmBtn, BorderLayout.SOUTH);
    }
}