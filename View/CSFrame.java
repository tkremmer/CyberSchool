package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * CSView
 */
public class CSFrame extends JFrame{
    public AppPanel appPanel;
    public JPanel topPanel;

    public CSFrame(ActionListener listener) {
        setLayout(new BorderLayout());
        setTitle("CyberSchool");
        setSize(600, 500);
        setBackground(Color.WHITE);
        setResizable(false);
        
        JButton settings = new JButton("⚙️");
        settings.setPreferredSize(new Dimension(50, 50));
        settings.setBackground(Color.white);
        settings.setBorderPainted(false);
        settings.setForeground(Color.BLACK);
        settings.setFocusPainted(false);
        
        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(settings);
        
        appPanel= new AppPanel(listener);
        appPanel.setBorder(
            BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.white, 50), BorderFactory.createLineBorder(Color.gray, 50))
            
        );
        appPanel.setBackground(Color.gray);
        

        add(appPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);


        setVisible(true);
    }
}