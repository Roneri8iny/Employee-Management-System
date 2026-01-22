package EmployeeManagement.UI;

import javax.swing.*;
import java.awt.*;

public class WelcomePanel extends JPanel {

    public WelcomePanel(MainFrame frame) {
        setLayout(new GridLayout(3, 1, 10, 10));

        JLabel label = new JLabel("Welcome!", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 28));

        JButton b1 = new JButton("Company Information");
        JButton b2 = new JButton("Login");
//        JButton b3 = new JButton("Log in as Developer");
//        JButton b4 = new JButton("Log in as HR");

        b1.setFont(new Font("Arial", Font.BOLD, 28));
        b2.setFont(new Font("Arial", Font.BOLD, 28));
//        b3.setFont(new Font("Arial", Font.BOLD, 28));
//        b4.setFont(new Font("Arial", Font.BOLD, 28));

        b1.addActionListener(e -> frame.showPage("PAGE1"));
        b2.addActionListener(e -> frame.showPage("PAGE2"));
//        b3.addActionListener(e -> frame.showPage("PAGE3"));
//        b4.addActionListener(e -> frame.showPage("PAGE4"));

        add(label);
        add(b1);
        add(b2);
//        add(b3);
//        add(b4);
    }
}
