// ComboManagementPanel.java
package com.restaurant.gui.business;

import com.restaurant.model.Combo;
import com.restaurant.model.Food;
import com.restaurant.model.Form;
import com.restaurant.service.MenuService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class ComboManagementPanel extends JPanel {
    private final MenuService menuService;
    private JTable comboTable;
    private DefaultTableModel tableModel;

    public ComboManagementPanel(MenuService menuService) {
        this.menuService = menuService;
        setLayout(new BorderLayout());

        String[] columns = {"套餐名称", "价格", "描述"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        comboTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(comboTable);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshBtn = new JButton("刷新");
        JButton addBtn = new JButton("新增套餐");
        JButton deleteBtn = new JButton("删除选中");

        refreshBtn.addActionListener(this::loadCombos);
        addBtn.addActionListener(e -> showAddComboDialog());
        deleteBtn.addActionListener(e -> deleteSelectedCombo());

        buttonPanel.add(refreshBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(deleteBtn);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loadCombos(null);
    }

    private void loadCombos(ActionEvent e) {
        try {
            tableModel.setRowCount(0);
            List<Combo> combos = menuService.getAllCombos();
            for (Combo c : combos) {
                tableModel.addRow(new Object[]{c.getComboName(), c.getComboPrice(), c.getComboDescription()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "加载失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAddComboDialog() {
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField descField = new JTextField();

        Object[] message = {
                "套餐名称:", nameField,
                "价格:", priceField,
                "描述:", descField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "新增套餐", JOptionPane.OK_CANCEL_OPTION);
        if (option != JOptionPane.OK_OPTION) return;

        try {
            String name = nameField.getText().trim();
            float price = Float.parseFloat(priceField.getText().trim());
            String desc = descField.getText().trim();
            if (name.isEmpty()) throw new IllegalArgumentException("名称不能为空");

            // 获取所有菜品供选择
            List<Food> foods = menuService.getAllFoods();
            if (foods.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请先添加菜品！", "提示", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 构建菜品选择面板
            JPanel formPanel = new JPanel(new GridLayout(0, 2));
            List<JSpinner> spinners = new ArrayList<>();
            for (Food f : foods) {
                formPanel.add(new JLabel(f.getFoodName() + ":"));
                JSpinner spinner = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
                spinners.add(spinner);
                formPanel.add(spinner);
            }

            int formOption = JOptionPane.showConfirmDialog(this, new JScrollPane(formPanel), "选择套餐组成", JOptionPane.OK_CANCEL_OPTION);
            if (formOption != JOptionPane.OK_OPTION) return;

            // 收集非零项
            List<Form> contents = new ArrayList<>();
            for (int i = 0; i < foods.size(); i++) {
                int qty = (Integer) spinners.get(i).getValue();
                if (qty > 0) {
                    contents.add(new Form(name, foods.get(i).getFoodName(), qty));
                }
            }

            if (contents.isEmpty()) {
                JOptionPane.showMessageDialog(this, "至少选择一种菜品！", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            menuService.addCombo(new Combo(name, price, desc), contents);
            loadCombos(null);
            JOptionPane.showMessageDialog(this, "套餐创建成功！");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "输入无效: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedCombo() {
        int row = comboTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "请先选择一行", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String comboName = (String) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "确定删除套餐 \"" + comboName + "\"？\n（包含的菜品组成将一并删除）", "确认", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                menuService.deleteCombo(comboName);
                loadCombos(null);
                JOptionPane.showMessageDialog(this, "删除成功！");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "删除失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}