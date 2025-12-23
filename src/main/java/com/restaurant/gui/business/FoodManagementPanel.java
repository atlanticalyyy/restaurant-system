// FoodManagementPanel.java
package com.restaurant.gui.business;

import com.restaurant.model.Food;
import com.restaurant.service.MenuService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class FoodManagementPanel extends JPanel {
    private final MenuService menuService;
    private JTable foodTable;
    private DefaultTableModel tableModel;

    public FoodManagementPanel(MenuService menuService) {
        this.menuService = menuService;
        setLayout(new BorderLayout());

        // 表格
        String[] columns = {"菜品名称", "价格", "描述"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        foodTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(foodTable);

        // 按钮区
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshBtn = new JButton("刷新");
        JButton addBtn = new JButton("新增菜品");
        JButton deleteBtn = new JButton("删除选中");

        refreshBtn.addActionListener(this::loadFoods);
        addBtn.addActionListener(e -> showAddFoodDialog());
        deleteBtn.addActionListener(e -> deleteSelectedFood());

        buttonPanel.add(refreshBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(deleteBtn);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loadFoods(null);
    }

    private void loadFoods(ActionEvent e) {
        try {
            tableModel.setRowCount(0);
            List<Food> foods = menuService.getAllFoods();
            for (Food f : foods) {
                tableModel.addRow(new Object[]{f.getFoodName(), f.getFoodPrice(), f.getFoodDescribe()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "加载失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAddFoodDialog() {
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField descField = new JTextField();

        Object[] message = {
                "菜品名称:", nameField,
                "价格:", priceField,
                "描述:", descField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "新增菜品", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText().trim();
                float price = Float.parseFloat(priceField.getText().trim());
                String desc = descField.getText().trim();
                if (name.isEmpty()) throw new IllegalArgumentException("名称不能为空");

                menuService.addFood(new Food(name, price, desc));
                loadFoods(null);
                JOptionPane.showMessageDialog(this, "添加成功！");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "输入无效: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteSelectedFood() {
        int row = foodTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "请先选择一行", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String foodName = (String) tableModel.getValueAt(row, 0);
        try {
            if (!menuService.canDeleteFood(foodName)) {
                JOptionPane.showMessageDialog(this, "该菜品已被套餐引用，无法删除！", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, "确定删除菜品 \"" + foodName + "\"？", "确认", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                menuService.deleteFood(foodName);
                loadFoods(null);
                JOptionPane.showMessageDialog(this, "删除成功！");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "删除失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
}