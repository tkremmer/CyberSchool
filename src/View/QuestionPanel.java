package src.View;


import javax.swing.*;

import java.awt.event.ActionListener;

public class QuestionPanel extends JPanel {
    public JLabel qLabel = new JLabel();
    public JLabel tippLabel = new JLabel();
    public JTextField input =  new JTextField();

    public QuestionPanel(ActionListener listener) {
        JButton exitBtn = new JButton("X");
        exitBtn.setActionCommand("exitCourses");
        exitBtn.addActionListener(listener);
        exitBtn.setSize(50, 50);
        add(exitBtn);

        add(qLabel);
        add(tippLabel);
        add(input);

        input.addActionListener(listener);
        input.setActionCommand("submit");

        JButton tippBtn = new JButton("Tipp");
        tippBtn.setActionCommand("tipp");
        tippBtn.addActionListener(listener);
        add(tippBtn);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setActionCommand("submit");
        submitBtn.addActionListener(listener);
        add(submitBtn);
    }
}
