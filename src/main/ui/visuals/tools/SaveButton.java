package ui.visuals.tools;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import ui.visuals.HomePage;

// saves character info 
public class SaveButton extends Button {
    private JButton saveButton;

    // shares pages with button
    public SaveButton(HomePage home) {
        super(home);
    }

    // MODIFIES: home
    // EFFECTS: draws and creates button
    public JButton create() {
        saveButton = super.make(" SAVE ", Color.BLUE);

        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                home.saveHomeLib();
            }
        });

        return saveButton;
    }
}
