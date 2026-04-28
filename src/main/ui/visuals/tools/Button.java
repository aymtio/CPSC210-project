package ui.visuals.tools;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JButton;

import model.Library;
import ui.visuals.HomePage;

// general class for button
public class Button {
    private JButton button;
    protected HomePage home;
    protected Library dtb;

    // creates new button and shares information
    public Button(HomePage home) {
        this.home = home;
        this.dtb = home.getLibrary();
    }

    // EFFECTS: creates visuals for button
    public JButton make(String text, Color color) {
        button = new JButton(text);

        button.setForeground(color);
        button.setBorder(BorderFactory.createLineBorder(color, 2, true));

        return button;
    }

}
