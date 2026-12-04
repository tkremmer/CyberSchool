package src.View;

import src.Model.CSModel;
import src.Model.Course;
import src.Model.Question;

import javax.swing.*;
import java.awt.event.ActionListener;


public class QuizPanel extends JPanel {
    JLabel text = new JLabel("KURSE");
    Course[] courses;

    public void loadCourses(Course[] courses)  {
        this.courses = courses;
    }

    public QuizPanel(ActionListener listener) {
        add(text);
        for (Course course : courses) {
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
