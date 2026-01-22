package EmployeeManagement.UI;

import EmployeeManagement.Functionality.Company;

import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Arrays;

public class LoginPanel extends JPanel {

    public LoginPanel(MainFrame frame, String title) {

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 34));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Employee ID (numbers only)
        NumberFormat intFormat = NumberFormat.getIntegerInstance();
        intFormat.setGroupingUsed(false);
        JFormattedTextField inputId = new JFormattedTextField(intFormat);
        inputId.setColumns(10);
        inputId.setMaximumSize(inputId.getPreferredSize());

        // Password field
        JPasswordField inputPassword = new JPasswordField(10);
        inputPassword.setMaximumSize(inputPassword.getPreferredSize());

        JButton loginButton = new JButton("Login");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginButton.addActionListener(e -> {

            String idText = inputId.getText().trim();
            char[] passwordChars = inputPassword.getPassword();

            // Required validation
            if (idText.isEmpty() || passwordChars.length == 0) {
                JOptionPane.showMessageDialog(this, "Please fill your info!");
                return;
            }

            try {
                int employeeId = Integer.parseInt(idText);
                String password = new String(passwordChars);

                boolean loginSucceeded =
                        Company.confirmLogin(employeeId, password);

                if (loginSucceeded) {
                    frame.showPage("ProjectManagement");
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Employee ID must be a number!");
            } finally {
                Arrays.fill(passwordChars, '\0'); // security
            }
        });

        JButton backButton = new JButton("Back to Welcome");
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.addActionListener(e -> frame.showPage("WELCOME"));

        // Layout
        add(label);
        add(Box.createVerticalStrut(20));
        add(new JLabel("Employee ID"));
        add(inputId);
        add(Box.createVerticalStrut(30));
        add(new JLabel("Password"));
        add(inputPassword);
        add(Box.createVerticalStrut(20));
        add(loginButton);
        add(Box.createVerticalStrut(30));
        add(backButton);
    }
}
