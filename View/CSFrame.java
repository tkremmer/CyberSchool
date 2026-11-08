package View;

import java.awt.event.ActionListener;

import javax.swing.JFrame;

/**
 * CSView
 */
public class CSFrame extends JFrame{
    AppPanel appPanel;

    public CSFrame(ActionListener listener) {
        setTitle("CyberSchool");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 400);
        setResizable(false);

        appPanel = new AppPanel();
        add(appPanel);

        setVisible(true);
    }
}