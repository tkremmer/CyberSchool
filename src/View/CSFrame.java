package src.View;

import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * CSView
 */
public class CSFrame extends JFrame{
    public MainPanel appPanel;
    public SettingsPanel settingsPanel;
    public QuizPanel quizPanel;
    public SpielPanel spielPanel;
    public JPanel topPanel;
    public QuestionPanel questionPanel;
    int visible = 0;

    public CSFrame(ActionListener listener) {
        setLayout(new BorderLayout());
        setTitle("CyberSchool");
        setSize(600, 500);
        setBackground(Color.WHITE);
        setResizable(false);
        
        JButton settings = new JButton("⚙️");
        settings.addActionListener(listener);
        settings.setActionCommand("settings");
        settings.setPreferredSize(new Dimension(50, 50));
        settings.setBackground(Color.white);
        settings.setBorderPainted(false);
        settings.setForeground(Color.BLACK);
        settings.setFocusPainted(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(settings);
        
        appPanel= new MainPanel(listener);
        appPanel.setBorder(
            BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.white, 50), BorderFactory.createLineBorder(Color.gray, 50))
            
        );
        appPanel.setBackground(Color.gray);
        
        
        questionPanel= new QuestionPanel(listener);
        questionPanel.setBackground(Color.gray);
        questionPanel.setVisible(false);

        settingsPanel = new SettingsPanel(listener);
        settingsPanel.setBorder(
                BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.white, 50), BorderFactory.createLineBorder(Color.gray, 50))

        );
        settingsPanel.setBackground(Color.gray);
        settingsPanel.setVisible(false);

        spielPanel = new SpielPanel(listener);
        spielPanel.setBackground(Color.gray);
        spielPanel.setVisible(false);

        quizPanel = new QuizPanel(listener);
        quizPanel.setBackground(Color.gray);
        quizPanel.setVisible(false);

        JPanel content = new JPanel(new CardLayout());
        content.add(appPanel);
        content.add(quizPanel);
        content.add(spielPanel);
        content.add(questionPanel);
        content.add(settingsPanel);
        add(content, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);


        setVisible(true);
    }
}