package Controller;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import Model.CSModel;
import View.CSFrame;
/**
 * CSModel
 */
public class CSController implements ActionListener {
    CSFrame view;
    CSModel model;

    public CSController() {
        this.model = new CSModel();
        this.view = new CSFrame(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "":
                
                break;
        
            default:
                break;
        }
    }

    public static void main(String[] args) {
        new CSController();
    }
}