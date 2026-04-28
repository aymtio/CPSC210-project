package ui.visuals;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.Character;
import model.Library;
import ui.visuals.tools.DeleteButton;
import ui.visuals.tools.SaveButton;

// info page for character 
public class CharPage extends JPanel {
    private Character character;
    private HomePage home;

    private String name;
    private String age;
    private String backstory;
    private String timeline;
    private String pronouns;
    private String height;
    private String abilites;
    private String notes;

    private JButton nameButton;
    private JButton ageButton;
    private JButton backstoryButton;
    private JButton timelineButton;
    private JButton pronounsButton;
    private JButton heightButton;
    private JButton abilitesButton;
    private JButton notesButton;

    // creates null character and grabs homepage
    public CharPage(HomePage home) {
        setLayout(new GridLayout(9, 2));
        this.character = null;
        this.home = home;

        name = "";
        age = "";
        backstory = "";
        timeline = "";
        pronouns = "";
        height = "";
        abilites = "";
        notes = "";
    }

    // REQUIRES: character name
    // MODIFIES: this
    // EFFECTS: creates new empty page with empty character
    public void createCharPage(Character originalCharacter, Library dtb) {
        this.character = originalCharacter;
        addButtons();
        buttonHandler(character);
        formatInfo();
        home.createTab(character.getName(), this);

    }

    // REQUIRES: original character
    // MODIFIES: this
    // EFFECTS: loads page for existing character
    public void loadCharPage(Character originalCharacter) {
        this.character = originalCharacter;

        name = character.getName();
        age = character.getAge();
        backstory = character.getBackstory();
        timeline = character.getTimeline();
        pronouns = character.getPronouns();
        height = character.getHeight();
        abilites = character.getAbilities();
        notes = character.getNotes();

        addButtons();
        buttonHandler(originalCharacter);
        formatInfo();
        home.createTab(character.getName(), this);
    }

    // REQUIRES: panel to edit
    // MODIFIES: this
    // EFFECTS: adds buttons to panel
    public void addButtons() {
        SaveButton sb = new SaveButton(home);
        JButton saverender = sb.create();
        add(saverender);
        DeleteButton db = new DeleteButton(home, this);
        JButton delrender = db.create();
        add(delrender);
    }

    // REQUIRES: original character
    // MODIFIES: this
    // EFFECTS: instantiates all buttons
    public void buttonHandler(Character og) {
        nameButton(og);
        ageButton(og);
        heightButton(og);
        pronounsButton(og);
        backstoryButton(og);
        timelineButton(og);
        abilitesButton(og);
        notesButton(og);
    }

    // MODIFIES: this
    // EFFECTS: adds editable field and labels
    public void formatInfo() {
        add(new JLabel("Name:"));
        add(nameButton);

        add(new JLabel("Age:"));
        add(ageButton);

        add(new JLabel("Height:"));
        add(heightButton);

        add(new JLabel("Pronouns:"));
        add(pronounsButton);

        add(new JLabel("Backstory:"));
        add(backstoryButton);

        add(new JLabel("Timeline:"));
        add(timelineButton);

        add(new JLabel("Abilites:"));
        add(abilitesButton);

        add(new JLabel("Notes:"));
        add(notesButton);
    }

    public String getName() {
        return this.name;
    }

    // REQUIRES: original character
    // MODIFIES: this
    // EFFECTS: editable name field
    public void nameButton(Character og) {
        nameButton = new JButton(this.name);

        nameButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String newinfo = JOptionPane.showInputDialog(null, "Enter new name:");
                name = newinfo;
                og.editName(newinfo);
                nameButton.setText(newinfo);
                home.changeTabName(newinfo);
            }
        });
    }

    // REQUIRES: original character
    // MODIFIES: this
    // EFFECTS: editable age field
    public void ageButton(Character og) {
        ageButton = new JButton(this.age);

        ageButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String newinfo = JOptionPane.showInputDialog(null, "Enter new age:");
                age = newinfo;
                og.editAge(newinfo);
                ageButton.setText(newinfo);
            }
        });
    }

    // REQUIRES: original character
    // MODIFIES: this
    // EFFECTS: editable height field
    public void heightButton(Character og) {
        heightButton = new JButton(this.height);

        heightButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String newinfo = JOptionPane.showInputDialog(null, "Enter new height:");
                height = newinfo;
                og.editHeight(newinfo);
                heightButton.setText(newinfo);
            }
        });
    }

    // REQUIRES: original character
    // MODIFIES: this
    // EFFECTS: editable prns field
    public void pronounsButton(Character og) {
        pronounsButton = new JButton(this.pronouns);

        pronounsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String newinfo = JOptionPane.showInputDialog(null, "Enter new pronouns (congrats):");
                pronouns = newinfo;
                og.editPronouns(newinfo);
                pronounsButton.setText(newinfo);
            }
        });
    }

    // REQUIRES: original character
    // MODIFIES: this
    // EFFECTS: editable backstory field
    public void backstoryButton(Character og) {
        backstoryButton = new JButton(this.backstory);

        backstoryButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String newinfo = JOptionPane.showInputDialog(null, "Enter new backstory:");
                backstory = newinfo;
                og.editBackstory(newinfo);
                backstoryButton.setText(newinfo);
            }
        });
    }

    // REQUIRES: original character
    // MODIFIES: this
    // EFFECTS: editable abilities field
    public void abilitesButton(Character og) {
        abilitesButton = new JButton(this.abilites);

        abilitesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String newinfo = JOptionPane.showInputDialog(null, "Enter new abilities:");
                abilites = newinfo;
                og.editAbilites(newinfo);
                abilitesButton.setText(newinfo);
            }
        });
    }

    // REQUIRES: original character
    // MODIFIES: this
    // EFFECTS: editable tl field
    public void timelineButton(Character og) {
        timelineButton = new JButton(this.timeline);

        timelineButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String newinfo = JOptionPane.showInputDialog(null, "Enter new timeline:");
                timeline = newinfo;
                og.editTimeline(newinfo);
                timelineButton.setText(newinfo);
            }
        });
    }

    // REQUIRES: original character
    // MODIFIES: this
    // EFFECTS: editable notes field
    public void notesButton(Character og) {
        notesButton = new JButton(this.notes);

        notesButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String newinfo = JOptionPane.showInputDialog(null, "Enter new notes:");
                notes = newinfo;
                og.editNotes(newinfo);
                notesButton.setText(newinfo);
            }
        });
    }

}
