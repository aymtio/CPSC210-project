package ui.visuals;

import persistence.JsonReader;
import persistence.JsonWriter;
import model.Character;
import model.Event;
import model.EventLog;
import model.Library;
import ui.visuals.tools.*;

import javax.swing.JTabbedPane;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JComponent;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

// represents page present when loading the app 
public class HomePage extends JPanel {
    private static final String JSON_STORE = "./data/library.json";
    private static final int WIDTH = 600;
    private static final int HEIGHT = 500;
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;
    private JPanel buttonPanel;
    private JPanel homePanel;
    private JPanel imgPanel;
    private JTabbedPane tabbedPane;
    private Library dtb;
    private int currentIndex;

    // constructor for home page
    public HomePage() {
        super(new BorderLayout());
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        dtb = new Library("my library");

        formatWindow();

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
    }

    // EFFECTS: formats window
    public void formatWindow() {
        tabbedPane = new JTabbedPane();
        currentIndex = 0;
        homePanel = new JPanel(new BorderLayout()); // container for home
        imgPanel = new JPanel(new BorderLayout()); // container for image
        buttonPanel = new JPanel(new FlowLayout()); // container for buttons
        JComponent textpanel = makeTextPanel("Welcome! "
                + "Select option above to create or load characters."); // container for home text

        JLabel bgLabel = new JLabel();
        BackgroundButton bgb = new BackgroundButton(this, bgLabel);
        JButton bgrender = bgb.create();
        imgPanel.add(bgLabel);

        addButtons(buttonPanel);
        tabbedPane.addTab("Home", null, homePanel);
        homePanel.add(buttonPanel, BorderLayout.NORTH);
        homePanel.add(textpanel);
        homePanel.add(imgPanel);
        homePanel.add(bgrender, BorderLayout.SOUTH);
        add(tabbedPane);
    }

    // REQUIRES: panel to edit
    // MODIFIES: this
    // EFFECTS: adds buttons to panel
    public void addButtons(JPanel panel) {
        NewButton nb = new NewButton(this);
        JButton newrender = nb.create();
        panel.add(newrender);
        LoadButton lb = new LoadButton(this);
        JButton loadrender = lb.create();
        panel.add(loadrender);
        SaveButton sb = new SaveButton(this);
        JButton saverender = sb.create();
        panel.add(saverender);
    }

    public JPanel getHomePanel() {
        return homePanel;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public Library getLibrary() {
        return dtb;
    }

    // MODIFIES: this
    // EFFECTS: sets database to saved one
    public void saveHomeLib() {
        try {
            jsonWriter.open();
            jsonWriter.write(dtb);
            jsonWriter.close();
        } catch (FileNotFoundException ex) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: sets database to loaded one
    public void loadHomeLib() {
        try {
            Library loaded = jsonReader.read();
            dtb.clear();
            for (Character c : loaded.getDatabase()) {
                dtb.addCharWithData(c.getName(), c.getAge(),
                        c.getHeight(), c.getPronouns(),
                        c.getBackstory(), c.getTimeline(),
                        c.getAbilities(), c.getNotes());
            }
        } catch (IOException ex) {
            System.out.println("Home unable to read from file: " + JSON_STORE);
        }
    }

    // REQUIRES: new name
    // MODIFIES: this
    // EFFECTS: changes name of tab when character name changes
    public void changeTabName(String text) {
        int i = tabbedPane.getSelectedIndex();
        tabbedPane.setTitleAt(i, text);
    }

    // REQUIRES: character name
    // MODIFIES: this
    // EFFECTS: creates new tab with character name as title
    public void createTab(String charname, CharPage charpage) {
        JPanel content = charpage;
        tabbedPane.addTab(charname, null, content);
        tabbedPane.setSelectedComponent(content);
    }

    // MODIFIES: this
    // EFFECTS: removes tab
    public void removeTab() {
        int i = tabbedPane.getSelectedIndex();
        tabbedPane.removeTabAt(i);
    }

    // MODIFIES: this
    // EFFECTS: clears tabs
    public void clearTabs() {
        while (tabbedPane.getTabCount() > 1) {
            tabbedPane.remove(1);
        }
    }

    // REQUIRES: text for home
    // MODIFIES: this
    // EFFECTS: makes panel for home text
    protected JComponent makeTextPanel(String text) {
        JPanel panel = new JPanel();
        JLabel filler = new JLabel(text);
        filler.setHorizontalAlignment(JLabel.CENTER);
        panel.add(filler);
        return panel;
    }

    // EFFECTS: displays window and prints eventlog on close
    private static void displayHome() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                for (Event event: EventLog.getInstance()) {
                    System.out.println(event);
                }
                frame.dispose();
            }
        });

        frame.add(new HomePage(), BorderLayout.CENTER);

        frame.pack();
        frame.setVisible(true);
    }

    // EFFECTS: starts the application
    public static void main(String[] args) {
        displayHome();
    }

}
