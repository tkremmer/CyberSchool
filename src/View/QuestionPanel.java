package src.View;


import javax.swing.*;

import java.awt.event.ActionListener;

public class QuestionPanel extends JPanel {
    public JLabel theoryLabel = new JLabel();
    public JLabel qLabel = new JLabel();
    public JLabel tippLabel = new JLabel();
    public JTextField input =  new JTextField();
    public JButton switchBtn =  new JButton("Teste mein Wissen!");
    public JButton submitBtn =  new JButton("Submit");
    public JButton tippBtn =  new JButton("Tipp");


    public void setQuestionVisible(Boolean state) {
        if (state) {
            qLabel.setVisible(true);
            tippLabel.setVisible(true);
            input.setVisible(true);
            submitBtn.setVisible(true);
            tippBtn.setVisible(true);
            theoryLabel.setVisible(false);
            switchBtn.setVisible(false);
        } else {
            submitBtn.setVisible(false);
            tippBtn.setVisible(false);
            qLabel.setVisible(false);
            tippLabel.setVisible(false);
            input.setVisible(false);
            theoryLabel.setVisible(true);
            switchBtn.setVisible(true);
        }

    }

    public QuestionPanel(ActionListener listener) {
        JButton exitBtn = new JButton("X");
        exitBtn.setActionCommand("exitCourses");
        exitBtn.addActionListener(listener);
        exitBtn.setSize(50, 50);
        add(exitBtn);

        add(theoryLabel);
        switchBtn.setActionCommand("switch");
        switchBtn.addActionListener(listener);

        add(switchBtn);
        add(qLabel);
        add(tippLabel);
        add(input);

        input.addActionListener(listener);
        input.setActionCommand("submit");

        tippBtn.setActionCommand("tipp");
        tippBtn.addActionListener(listener);
        add(tippBtn);

        submitBtn.setActionCommand("submit");
        submitBtn.addActionListener(listener);
        add(submitBtn);
    }
}
