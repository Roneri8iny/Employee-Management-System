package EmployeeManagement.UI;

import javax.swing.*;
import java.awt.*;

public class PagePanel extends JPanel {

    public PagePanel(MainFrame frame, String title) {
        setLayout(new BorderLayout());

        JLabel label = new JLabel(title, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 34));

        JButton backButton = new JButton("Back to Welcome");
        backButton.addActionListener(e -> frame.showPage("WELCOME"));

        add(label, BorderLayout.NORTH);
        add(backButton, BorderLayout.SOUTH);
    }
}
