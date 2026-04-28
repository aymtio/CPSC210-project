package ui.visuals.tools;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import ui.visuals.CharPage;
import ui.visuals.HomePage;

// button to delete character
public class DeleteButton extends Button {
    private JButton delButton;
    private CharPage charPage;

    // shares pages with button
    public DeleteButton(HomePage home, CharPage charPage) {
        super(home);
        this.charPage = charPage;
    }

    // MODIFIES: home
    // EFFECTS: draws and creates button
    public JButton create() {
        delButton = super.make(" DELETE ", Color.RED);

        delButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dtb.removeCharacter(charPage.getName());
                home.removeTab();
            }
        });

        return delButton;
    }
}
