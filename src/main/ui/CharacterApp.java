package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import model.Character;
import model.Library;
import persistence.JsonReader;
import persistence.JsonWriter;

// creates and runs character app 
public class CharacterApp {
    private static final String JSON_STORE = "./data/library.json";
    private Scanner input; // scanner 
    private Library database; 
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;


    // runs character database
    public CharacterApp() throws FileNotFoundException {
        database = new Library("My Library");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runDatabase();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    public void runDatabase() {
        String command = null;
        boolean keepGoing = true;

        input = new Scanner(System.in);
        welcome();

        while (keepGoing) {
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                showMenu(database);
            }

        }
        System.out.println("\nGoodbye!");
    }

    // EFFECTS: runs welcome script (to keep methods shorter...)
    public void welcome() {
        String command = null;
        welcomeMenu();
        command = input.next();
        processWelcome(command);
    }

    // EFFECTS: shows welcome menu to user 
    public void welcomeMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\tv -> view library");
        System.out.println("\ts -> save library to file");
        System.out.println("\tl -> load library from file");
    }

    // EFFECTS: processes welcome command 
    public void processWelcome(String command) {
        if (command.equals("s")) {
            saveLibrary();
        } else if (command.equals("l")) {
            loadLibrary();
        } else if (command.equals("v")) {
            showMenu(database);
        } else {
            System.out.println("That's not an option.");
        }
    }

    // EFFECTS: saves library to file 
    private void saveLibrary() {
        try {
            jsonWriter.open();
            jsonWriter.write(database);
            jsonWriter.close();
            System.out.println("Saved " + database.getName() + " to " + JSON_STORE);
            welcome();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads library from file
    private void loadLibrary() {
        try {
            database = jsonReader.read();
            System.out.println("Loaded " + database.getName() + " from " + JSON_STORE);
            showMenu(database);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: proccesses user commands for library view
    private void processLibCommand(String command) {
        Character input = null;

        for (Character c : database.getDatabase()) {
            if (c.getName().equalsIgnoreCase(command)) {
                input = c;
                break;
            }
        }

        if (input != null) {
            view(input);
        } else {
            System.out.println("\nThat character doesn't exist.");
            showMenu(database);
        }
    }

    // REQUIRES: library of characters 
    // MODIFIES: this
    // EFFECTS: displays menu of options to user, adds new character if empty
    private void showMenu(Library database) {
        String command = null;

        if (database.checkEmpty()) {
            System.out.println("\nYou have no characters! Enter a new name: ");
            String newguy = input.next();
            database.addCharacter(newguy);
            showMenu(database);
            
        } else {
            System.out.println("\nCHARACTERS: ");
            for (Character c : database.getDatabase()) {
                System.out.println(c.getName());
            }
            System.out.println("\nEnter name of character or type 'new' to add one:"
                                + "\n(type 'b' to go back)");
            command = input.next();
            command = command.toLowerCase();

            if (command.equalsIgnoreCase("new")) {
                addCharacter();
            } else if (command.equalsIgnoreCase("b")) {
                welcome();
            } else {
                processLibCommand(command);
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: adds character to database 
    public void addCharacter() {
        System.out.println("\nEnter name of new character:");
        String name = input.next();
        database.addCharacter(name);
        showMenu(database);
    }

    // REQUIRES: selected character
    // EFFECTS: either prints character details or chooses to edit character
    public void view(Character selection) {
        System.out.println("\nWould you like to view, edit or delete " + selection.getName() + "?");
        String task = input.next();
        if (task.equalsIgnoreCase("view")) {
            System.out.println(selection.characterDetails(selection.getName()));
            showMenu(database);
        } else if (task.equalsIgnoreCase("edit")) {
            processEditCommand(selection);
        } else if (task.equalsIgnoreCase("delete")) {
            database.removeCharacter(selection.getName());
            System.out.println("\nCharacter deleted.");
            showMenu(database);
        } else {
            System.out.println("\nThat's not an option.");
            view(selection);
        }

    }

    // REQUIRES: character to edit
    // MODIFIES: this
    // EFFECTS: edits character according to selection
    public void processEditCommand(Character editing) {
        System.out.println("\nSelect aspect you would like to edit: "
                + "\nNAME/AGE/PRONOUNS/HEIGHT/BACKSTORY/TIMELINE/ABILITIES/NOTES");
        String command = input.next();
        if (command.equalsIgnoreCase("name")) {
            System.out.println("\nEnter new name: ");
            editing.editName(input.next());
        } else if (command.equalsIgnoreCase("age")) {
            System.out.println("\nEnter new age: ");
            editing.editAge(input.next());
        } else if (command.equalsIgnoreCase("pronouns")) {
            System.out.println("\nEnter new pronouns: ");
            editing.editPronouns(input.next());
        } else if (command.equalsIgnoreCase("height")) {
            System.out.println("\nEnter new height: ");
            editing.editHeight(input.next());
        } else {
            processEditCommandRest(command, editing);
        }
        view(editing);
    }

    // REQUIRES: user input, character to edit 
    // MODIFIES: this 
    // EFFECTS: edits character according to selection 
    private void processEditCommandRest(String command, Character editing) {
        if (command.equalsIgnoreCase("backstory")) {
            System.out.println("\nEnter new backstory: ");
            editing.editBackstory(input.next());
        } else if (command.equalsIgnoreCase("timeline")) {
            System.out.println("\nEnter new timeline: ");
            editing.editTimeline(input.next());
        } else if (command.equalsIgnoreCase("abilities")) {
            System.out.println("\nEnter new abilities: ");
            editing.editAbilites(input.next());
        } else if (command.equalsIgnoreCase("notes")) {
            System.out.println("\nEnter new notes: ");
            editing.editNotes(input.next());
        } else {
            System.out.println("That's not an option.");
            processEditCommand(editing);
            return;
        }
        view(editing);
    }
}
