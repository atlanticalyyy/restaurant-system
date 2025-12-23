// LoginGUI.java
package com.restaurant.gui;

import com.restaurant.dao.JdbcBusinessDao;
import com.restaurant.dao.JdbcCustomerDao;
import com.restaurant.gui.business.BusinessMainGUI;
import com.restaurant.gui.customer.CustomerMainGUI;
import com.restaurant.service.AuthService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class LoginGUI extends JFrame {

    private AuthService authService;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    // 登录组件
    private JTextField loginUsernameField;
    private JPasswordField loginPasswordField;
    private JComboBox<String> roleComboBox;
    private JLabel loginMessageLabel;

    // 注册组件
    private JTextField registerUsernameField;
    private JPasswordField registerPasswordField;
    private JPasswordField registerConfirmPasswordField;
    private JLabel registerMessageLabel;

    public LoginGUI() {
        // 初始化 AuthService（使用具体 JDBC 实现类）
        this.authService = new AuthService(new JdbcCustomerDao(), new JdbcBusinessDao());

        setTitle("🍽️ 餐厅点餐系统 - 登录");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 320);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createLoginPanel(), "LOGIN");
        mainPanel.add(createRegisterPanel(), "REGISTER");

        add(mainPanel);
        cardLayout.show(mainPanel, "LOGIN");
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // 标题
        JLabel titleLabel = new JLabel("用户登录");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 20));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // 账号
        gbc.gridwidth = 1; gbc.gridy = 1;
        panel.add(new JLabel("账号:"), gbc);
        loginUsernameField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(loginUsernameField, gbc);

        // 密码
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("密码:"), gbc);
        loginPasswordField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(loginPasswordField, gbc);

        // 角色
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("角色:"), gbc);
        roleComboBox = new JComboBox<>(new String[]{"顾客", "商家"});
        gbc.gridx = 1;
        panel.add(roleComboBox, gbc);

        // 消息提示
        loginMessageLabel = new JLabel("");
        loginMessageLabel.setForeground(Color.RED);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(loginMessageLabel, gbc);

        // 按钮
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton loginButton = new JButton("登录");
        JButton toRegisterButton = new JButton("注册新账号");

        loginButton.addActionListener(this::handleLogin);
        toRegisterButton.addActionListener(e -> cardLayout.show(mainPanel, "REGISTER"));

        buttonPanel.add(loginButton);
        buttonPanel.add(toRegisterButton);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("顾客注册");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 20));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // 账号
        gbc.gridwidth = 1; gbc.gridy = 1;
        panel.add(new JLabel("账号:"), gbc);
        registerUsernameField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(registerUsernameField, gbc);

        // 密码
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("密码:"), gbc);
        registerPasswordField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(registerPasswordField, gbc);

        // 确认密码
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("确认密码:"), gbc);
        registerConfirmPasswordField = new JPasswordField(15);
        gbc.gridx = 1;
        panel.add(registerConfirmPasswordField, gbc);

        // 消息提示
        registerMessageLabel = new JLabel("");
        registerMessageLabel.setForeground(Color.RED);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(registerMessageLabel, gbc);

        // 按钮
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton registerButton = new JButton("注册");
        JButton toLoginButton = new JButton("返回登录");

        registerButton.addActionListener(this::handleRegister);
        toLoginButton.addActionListener(e -> {
            clearRegisterForm();
            cardLayout.show(mainPanel, "LOGIN");
        });

        buttonPanel.add(registerButton);
        buttonPanel.add(toLoginButton);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private void handleLogin(ActionEvent e) {
        String username = loginUsernameField.getText().trim();
        String password = new String(loginPasswordField.getPassword());
        String selectedRole = (String) roleComboBox.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            loginMessageLabel.setText("请输入账号和密码！");
            return;
        }

        try {
            AuthService.Role authRole = authService.authenticate(username, password);

            if (authRole == AuthService.Role.UNKNOWN) {
                loginMessageLabel.setText("账号或密码错误！");
            } else if ((selectedRole.equals("顾客") && authRole == AuthService.Role.CUSTOMER) ||
                    (selectedRole.equals("商家") && authRole == AuthService.Role.BUSINESS)) {
                // 登录成功
                JOptionPane.showMessageDialog(this, "登录成功！欢迎 " + username, "成功", JOptionPane.INFORMATION_MESSAGE);

                // TODO: 跳转到主界面
                if (authRole == AuthService.Role.CUSTOMER) {
                    new CustomerMainGUI(username).setVisible(true); // 示例：传入账号
                } else {
                    new BusinessMainGUI(username).setVisible(true);
                }
                this.dispose(); // 关闭登录窗口
            } else {
                loginMessageLabel.setText("角色选择与账号类型不匹配！");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "数据库错误：" + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleRegister(ActionEvent e) {
        String username = registerUsernameField.getText().trim();
        String password = new String(registerPasswordField.getPassword());
        String confirmPassword = new String(registerConfirmPasswordField.getPassword());

        // 验证输入
        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            registerMessageLabel.setText("所有字段不能为空！");
            return;
        }

        if (!password.equals(confirmPassword)) {
            registerMessageLabel.setText("两次密码不一致！");
            return;
        }

        if (username.length() < 3 || username.length() > 20) {
            registerMessageLabel.setText("账号长度需为 3-20 个字符！");
            return;
        }

        if (password.length() < 6) {
            registerMessageLabel.setText("密码至少 6 位！");
            return;
        }

        try {
            authService.registerCustomer(username, password);
            JOptionPane.showMessageDialog(this, "注册成功！请返回登录。", "成功", JOptionPane.INFORMATION_MESSAGE);
            clearRegisterForm();
            cardLayout.show(mainPanel, "LOGIN");
        } catch (SQLException ex) {
            if (ex.getMessage() != null && ex.getMessage().contains("用户名")) {
                registerMessageLabel.setText(ex.getMessage());
            } else {
                ex.printStackTrace();
                registerMessageLabel.setText("注册失败，请稍后重试。");
            }
        }
    }

    private void clearRegisterForm() {
        registerUsernameField.setText("");
        registerPasswordField.setText("");
        registerConfirmPasswordField.setText("");
        registerMessageLabel.setText("");
    }

    // 启动入口（可选）
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new LoginGUI().setVisible(true);
        });
    }
}