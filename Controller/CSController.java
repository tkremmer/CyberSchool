package Controller;
import Model.CSModel;
import View.CSFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 * CSModel
 */
public class CSController implements ActionListener {
    CSModel model;
    CSFrame frame;

    public CSController() {
        model = new CSModel();
        frame = new CSFrame(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "toggle":
                frame.appPanel.toggleMode();
                break;
            default:
                break;
        }
    }

    public static void main(String[] args) {
        new CSController();
    }

}