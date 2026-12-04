package src.View;

import javax.swing.*;
import java.awt.event.ActionListener;

public class SpielPanel extends JPanel {
    public JLabel text = new JLabel("SPIELBERSCHREIBUNG");
    public SpielPanel(ActionListener listener) {
        JButton exitBtn = new JButton("X");
        exitBtn.setActionCommand("exit");
        exitBtn.addActionListener(listener);
        exitBtn.setSize(50, 50);
        add(exitBtn);
        add(text);
    }
}
