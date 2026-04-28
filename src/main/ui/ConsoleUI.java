package ui;

import java.io.FileNotFoundException;

// makes new instance of character app
public class ConsoleUI {
    public static void main(String[] args) {
        try {
            new CharacterApp();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application: file not found");
        }
    }
}
