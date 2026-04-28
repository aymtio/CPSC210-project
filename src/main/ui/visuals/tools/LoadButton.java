package ui.visuals.tools;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import model.Character;
import ui.visuals.CharPage;
import ui.visuals.HomePage;

// button to load characters from library 
public class LoadButton extends Button {
    private JButton loadButton;
    private CharPage charPage;

    // shares homepage with button
    public LoadButton(HomePage home) {
        super(home);
    }

    // MODIFIES: home
    // EFFECTS: draws and creates button
    public JButton create() {
        loadButton = super.make(" LOAD ", Color.BLACK);

        loadButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                home.loadHomeLib();
                home.clearTabs();
                for (Character c : dtb.getCharacters()) {
                    charPage = new CharPage(home);
                    charPage.loadCharPage(c);
                }

            }
        });

        return loadButton;
    }
}
