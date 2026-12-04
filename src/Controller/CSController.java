package src.Controller;
import src.Model.CSModel;
import src.Model.Course;
import src.View.CSFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class CSController implements ActionListener {
    CSModel model;
    CSFrame frame;
    JFileChooser chooser= new JFileChooser();

    public CSController() {
        CSModel.loadCourses("root.txt");
        frame = new CSFrame(this);
        frame.quizPanel.loadCourses(CSModel.courses);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "export": {
                chooser.setDialogTitle("Save Question config");
                chooser.showOpenDialog(frame);
                File file = chooser.getSelectedFile();
            }
                break;
            case "import": {
                chooser.setDialogTitle("Select config");
                chooser.showOpenDialog(frame);
                File file = chooser.getSelectedFile();
                break;}
            case "toggle":
                frame.appPanel.toggleMode();
                break;
            case "start":
                if (frame.appPanel.toggleBtn.isSelected()) { // spiel modus
                    frame.settingsPanel.setVisible(false);
                    frame.topPanel.setVisible(false);
                    frame.appPanel.setVisible(false);
                    frame.quizPanel.setVisible(false);
                    frame.spielPanel.setVisible(true);
                } else {
                    frame.settingsPanel.setVisible(false);
                    frame.topPanel.setVisible(false);
                    frame.appPanel.setVisible(false);
                    frame.quizPanel.setVisible(true);
                    frame.spielPanel.setVisible(false);
                }
                break;

            case "settings":
                frame.topPanel.setVisible(false);
                frame.settingsPanel.setVisible(true);
                frame.appPanel.setVisible(false);
                frame.quizPanel.setVisible(false);
                frame.spielPanel.setVisible(false);
                break;
            case "exit":
                frame.topPanel.setVisible(true);
                frame.quizPanel.setVisible(false);
                frame.settingsPanel.setVisible(false);
                frame.appPanel.setVisible(true);
                frame.spielPanel.setVisible(false);
                break;
            default:
                Course loaded = CSModel.getByName(e.getActionCommand());
                break;
        }
    }
}