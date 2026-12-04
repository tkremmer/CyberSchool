package src.View;

import javax.swing.*;
import java.awt.event.ActionListener;

public class SettingsPanel extends JPanel {


    public SettingsPanel(ActionListener listener) {
        JLabel title = new JLabel("Setting menu");

        JButton exportJson = new JButton("Export");
        JButton importJson = new JButton("Import");
        JButton exitBtn = new JButton("X");


        exitBtn.setSize(50, 50);
        importJson.setSize(100, 50);
        exportJson.setSize(100, 50);

        importJson.setActionCommand("import");
        exportJson.setActionCommand("export");
        exitBtn.setActionCommand("exit");

        exportJson.addActionListener(listener);
        importJson.addActionListener(listener);
        exitBtn.addActionListener(listener);

        add(title);
        add(exitBtn);
        add(importJson);
        add(exportJson);
    }
}
