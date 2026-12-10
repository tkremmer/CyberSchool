package src.View;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.*;

public class MainPanel extends JPanel {
    public JButton startBtn;
    public JToggleButton toggleBtn;

    public void toggleMode() {
        toggleBtn.setText(toggleBtn.isSelected()? "GAME ON" : "GAME OFF");
        toggleBtn.setForeground(toggleBtn.isSelected()? Color.BLACK : Color.red);
    }

    public MainPanel(ActionListener listener) {
        setLayout(new GridLayout(3, 1, 10, 10));

        startBtn = new JButton("▶");
        startBtn.addActionListener(listener);
        startBtn.setActionCommand("start");
        startBtn.setSize(30, 30);
        startBtn.setForeground(Color.BLACK);
        startBtn.setBackground(Color.lightGray);
        startBtn.setBorderPainted(false);
        startBtn.setFocusPainted(false);


        toggleBtn = new JToggleButton("GAME OFF");
        toggleBtn.addActionListener(listener);
        toggleBtn.setActionCommand("toggle");
        toggleBtn.setSize(30, 30);
        toggleBtn.setForeground(Color.RED);
        toggleBtn.setBackground(Color.lightGray);
        toggleBtn.setBorderPainted(false);
        toggleBtn.setFocusPainted(false);
        

        JLabel title = new JLabel("CyberSchool");

        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(Color.black);
        title.setBackground(Color.gray);
        add(title);
        add(startBtn);
        add(toggleBtn);
    }
}
