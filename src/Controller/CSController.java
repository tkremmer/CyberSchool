package src.Controller;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Random;

import javax.swing.*;
import src.Model.CSModel;
import src.View.CSFrame;

public class CSController implements ActionListener {
    CSModel model;
    CSFrame frame;
    JFileChooser chooser = new JFileChooser();
    
    public CSController() {
        CSModel.loadCourses("courses.json");
        CSModel.loadGames("games.json");
        frame = new CSFrame(this);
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
                break;
            }
            case "toggle":
                frame.appPanel.toggleMode();
                break;
            case "start":
                if (frame.appPanel.toggleBtn.isSelected()) { // spiel modus
                    CSModel.loadedGame = new Random().nextInt(0, CSModel.games.length);
                    frame.spielPanel.loadGame();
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
                frame.questionPanel.setVisible(false);
                break;
            case "gamefinish":
                break;
            case "exitCourses":
                frame.topPanel.setVisible(false);
                frame.quizPanel.setVisible(true);
                frame.settingsPanel.setVisible(false);
                frame.appPanel.setVisible(false);
                frame.spielPanel.setVisible(false);
                 frame.questionPanel.setVisible(false);
                break;
            case "tipp":
                frame.questionPanel.tippLabel.setText(CSModel.loadedQuestion.tip);
                break;
            case "switch":
                frame.questionPanel.setQuestionVisible(true);
                break;

             case "submit":

                if (CSModel.loadedQuestion.answer.equals(frame.questionPanel.input.getText())) {
                    CSModel.loadedQuestion.answered = true;
                    frame.questionPanel.input.setText("");
                    frame.questionPanel.tippLabel.setText("");
                    CSModel.points++;
                    frame.questionPanel.setQuestionVisible(false);
                    frame.pointLabel.setText(Integer.toString(CSModel.points));
                }
                 
                CSModel.loadedQuestion = CSModel.loaded.getQuestion();

                if ( CSModel.loadedQuestion == null) {
                    frame.questionPanel.switchBtn.setVisible(false);
                    frame.questionPanel.theoryLabel.setText("Course finished");

                } else {
                    frame.questionPanel.theoryLabel.setText(CSModel.loadedQuestion.theory);
                    frame.questionPanel.qLabel.setText(CSModel.loadedQuestion.text);
                }

                break;
            default:
                CSModel.loadByName(e.getActionCommand());
                frame.topPanel.setVisible(false);
                frame.quizPanel.setVisible(false);
                frame.settingsPanel.setVisible(false);
                frame.appPanel.setVisible(false);
                frame.spielPanel.setVisible(false);
                frame.questionPanel.setVisible(true);

                frame.questionPanel.setQuestionVisible(false);

                CSModel.loadedQuestion =CSModel.loaded.getQuestion();
                if (CSModel.loadedQuestion == null) {
                    frame.questionPanel.switchBtn.setVisible(false);
                    frame.questionPanel.theoryLabel.setText("Course Finished");
                }
                else {
                    frame.questionPanel.theoryLabel.setText(CSModel.loadedQuestion.theory);
                    frame.questionPanel.qLabel.setText(CSModel.loadedQuestion.text);
                }
                break;
        }
    }
}