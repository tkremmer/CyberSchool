package src.View;

import src.Controller.CSController;
import src.Model.CSModel;
import src.Model.Course;
import src.Model.Question;

import javax.swing.*;
import java.awt.event.ActionListener;


public class QuizPanel extends JPanel {
    JLabel text = new JLabel("KURSE");

    public QuizPanel(ActionListener listener) {
        add(text);
        for (Course course : CSModel.courses) {
            JButton courseBtn = new JButton(course.name);
            JLabel courseDesc = new JLabel(course.desc);

            courseBtn.addActionListener(listener);
            courseBtn.setActionCommand(course.name);

            add(courseBtn);
            add(courseDesc);
        }
        JButton exitBtn = new JButton("X");
        exitBtn.addActionListener(listener);
        exitBtn.setActionCommand("exit");



        add(exitBtn);
    }
}
