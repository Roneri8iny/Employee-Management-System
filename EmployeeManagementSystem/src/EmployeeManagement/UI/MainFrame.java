package EmployeeManagement.UI;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    CardLayout cardLayout;
    JPanel mainPanel;
    JPanel loginPanel;
    public MainFrame() {
        setTitle("Application");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Pages
        mainPanel.add(new WelcomePanel(this), "WELCOME");
        mainPanel.add(new PagePanel(this, "Company Information"), "PAGE1");
        mainPanel.add(new LoginPanel(this, "Login"), "PAGE2");
        mainPanel.add(new ManageProjectPanel(this, "Manage Projects"), "ProjectManagement");


        add(mainPanel);
        setVisible(true);
    }

    public void showPage(String pageName) {
        cardLayout.show(mainPanel, pageName);
    }
}
