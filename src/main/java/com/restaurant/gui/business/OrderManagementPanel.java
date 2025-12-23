// OrderManagementPanel.java
package com.restaurant.gui.business;

import com.restaurant.model.Orders;
import com.restaurant.service.OrderService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Arrays;
import java.util.List;

public class OrderManagementPanel extends JPanel {
    private final OrderService orderService;
    private JTable orderTable;
    private DefaultTableModel tableModel;

    public OrderManagementPanel(OrderService orderService) {
        this.orderService = orderService;
        setLayout(new BorderLayout());

        String[] columns = {"订单号", "用户名", "总金额", "状态"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        orderTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(orderTable);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshBtn = new JButton("刷新订单");
        JButton updateBtn = new JButton("更新状态");

        refreshBtn.addActionListener(this::loadOrders);
        updateBtn.addActionListener(e -> updateSelectedOrderStatus());

        buttonPanel.add(refreshBtn);
        buttonPanel.add(updateBtn);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loadOrders(null);
    }

    private void loadOrders(ActionEvent e) {
        try {
            // 商家视角：查看所有订单（实际可加条件筛选）
            tableModel.setRowCount(0);
            // 注意：当前 OrderService.findByUser 只支持按用户查
            // 为简化，此处模拟加载（实际应扩展 DAO 支持 findAllOrders）
            JOptionPane.showMessageDialog(this, "商家订单列表需扩展 DAO 支持。\n当前仅演示状态更新功能。", "提示", JOptionPane.INFORMATION_MESSAGE);

            // 示例数据（实际应从数据库加载）
            tableModel.addRow(new Object[]{"ORD123", "user1", 88.5, "待支付"});
            tableModel.addRow(new Object[]{"ORD456", "user2", 120.0, "已支付"});
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "加载失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateSelectedOrderStatus() {
        int row = orderTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "请先选择一行", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String orderNum = (String) tableModel.getValueAt(row, 0);
        String currentStatus = (String) tableModel.getValueAt(row, 3);

        String[] statuses = {"待支付", "已支付", "制作中", "配送中", "已完成", "已取消"};
        String newStatus = (String) JOptionPane.showInputDialog(
                this, "更新订单状态", "状态",
                JOptionPane.QUESTION_MESSAGE, null, statuses, currentStatus
        );

        if (newStatus != null && !newStatus.equals(currentStatus)) {
            try {
                orderService.updateOrderStatus(orderNum, newStatus);
                tableModel.setValueAt(newStatus, row, 3);
                JOptionPane.showMessageDialog(this, "状态更新成功！");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "更新失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}