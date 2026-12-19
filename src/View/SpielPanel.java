package src.View;

import src.Model.CSModel;
import src.Model.Input;

import javax.swing.*;
import java.awt.event.ActionListener;

public class SpielPanel extends JPanel {
    public JLabel desc = new JLabel();
    public JLabel task = new JLabel();
    
    public void loadGame() {
        desc.setText(CSModel.games[CSModel.loadedGame].desc);
        task.setText(CSModel.games[CSModel.loadedGame].task);
        
        for (Input in : CSModel.games[CSModel.loadedGame].inputs) {
            System.out.println(in.text);
        }
    }
    
    
    public SpielPanel(ActionListener listener) {
        JButton exitBtn = new JButton("X");
        exitBtn.setActionCommand("exit");
        exitBtn.addActionListener(listener);
        exitBtn.setSize(50, 50);
        add(exitBtn);
        
        add(desc);
        add(task);
        
        
        JButton submitBtn = new JButton("Submit");
        submitBtn.setActionCommand("gamefinish");
        submitBtn.addActionListener(listener);
        add(submitBtn);
    }
}
