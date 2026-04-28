package ui.visuals.tools;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import model.Character;
import ui.visuals.CharPage;
import ui.visuals.HomePage;

// button to create new character 
public class NewButton extends Button {
    private JButton newButton;
    private CharPage charPage;

    // shares homepage with button
    public NewButton(HomePage home) {
        super(home);
    }

    // MODIFIES: home
    // EFFECTS: draws and creates button
    public JButton create() {
        newButton = super.make(" NEW ", Color.GREEN);

        newButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                charPage = new CharPage(home);
                String newCharName = JOptionPane.showInputDialog(null, "Enter a name for the new character:");
                dtb.addCharacter(newCharName);
                Character character = null;
                for (Character c : dtb.getDatabase()) {
                    if (c.getName() == newCharName) {
                        character = c;
                    }
                }
                charPage.createCharPage(character, dtb);
            }
        });

        return newButton;
    }

}
